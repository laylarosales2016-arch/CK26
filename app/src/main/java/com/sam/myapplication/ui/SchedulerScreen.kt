package com.sam.myapplication.ui

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sam.myapplication.data.Employee
import com.sam.myapplication.data.EmployeeSchedule
import com.sam.myapplication.data.ShiftTemplate
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.text.TextRecognition
import com.google.mlkit.vision.text.latin.TextRecognizerOptions
import kotlinx.coroutines.launch
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.temporal.TemporalAdjusters

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SchedulerScreen(
    viewModel: AttendanceViewModel,
    onBack: () -> Unit
) {
    val allEmployees by viewModel.allEmployees.collectAsState()
    val allSchedules by viewModel.allSchedules.collectAsState()
    val allShiftTemplates by viewModel.allShiftTemplates.collectAsState()
    val context = LocalContext.current
    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == android.content.res.Configuration.ORIENTATION_LANDSCAPE

    var selectedDate by remember { mutableStateOf(LocalDate.now()) }
    val startOfWeek = selectedDate.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY))
    val weekDates = (0..6).map { startOfWeek.plusDays(it.toLong()) }

    var showShiftTemplateManager by remember { mutableStateOf(false) }
    var showAddEmployeeDialog by remember { mutableStateOf(false) }
    var exportTargetEmployee by remember { mutableStateOf<Employee?>(null) }
    var showExportDatePicker by remember { mutableStateOf(false) }
    var exportStartDate by remember { mutableStateOf(LocalDate.now()) }
    var exportEndDate by remember { mutableStateOf(LocalDate.now().plusDays(7)) }
    var showReadoutDialog by remember { mutableStateOf(false) }
    var readoutSchedules by remember { mutableStateOf<List<EmployeeSchedule>>(emptyList()) }
    var showHiddenEmployeesDialog by remember { mutableStateOf(false) }
    var showDeleteIcons by remember { mutableStateOf(false) }
    var showPrintButtons by remember { mutableStateOf(false) }
    var showOrderNumbers by remember { mutableStateOf(false) }
    var editingCell by remember { mutableStateOf<Pair<Employee, LocalDate>?>(null) }
    var editingOrderEmployee by remember { mutableStateOf<Employee?>(null) }
    var employeeToDelete by remember { mutableStateOf<Employee?>(null) }
    var positionToColor by remember { mutableStateOf<String?>(null) }
    var hiddenDayIndices by remember { mutableStateOf(setOf<Int>()) }
    var showMenu by remember { mutableStateOf(false) }

    val syncStatus by viewModel.syncStatus.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    var scannedRowsState by remember { mutableStateOf<List<ScannedEmployeeRow>>(emptyList()) }
    var showScanPreviewDialog by remember { mutableStateOf(false) }
    var isScanningPhoto by remember { mutableStateOf(false) }

    val scanSchedPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetMultipleContents()
    ) { uris ->
        if (uris.isNotEmpty()) {
            isScanningPhoto = true
            scope.launch(Dispatchers.IO) {
                try {
                    val accumulatedRows = mutableListOf<ScannedEmployeeRow>()
                    val recognizer = TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS)

                    uris.forEach { uri ->
                        val inputImage = InputImage.fromFilePath(context, uri)
                        val visionText = kotlinx.coroutines.suspendCancellableCoroutine { cont ->
                            recognizer.process(inputImage)
                                .addOnSuccessListener { vt -> cont.resume(vt) }
                                .addOnFailureListener { e -> cont.resumeWithException(e) }
                        }
                        val extractedRows = parseScannedScheduleImageVisionTextRows(visionText, allEmployees, context)
                        accumulatedRows.addAll(extractedRows)
                    }

                    scannedRowsState = accumulatedRows
                    isScanningPhoto = false

                    withContext(Dispatchers.Main) {
                        if (accumulatedRows.isNotEmpty()) {
                            showScanPreviewDialog = true
                        } else {
                            scope.launch { snackbarHostState.showSnackbar("No employee shifts detected in photo(s).") }
                        }
                    }
                } catch (e: Exception) {
                    isScanningPhoto = false
                    withContext(Dispatchers.Main) {
                        scope.launch { snackbarHostState.showSnackbar("Failed to process image: ${e.message}") }
                    }
                }
            }
        }
    }

    val excelLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("application/vnd.ms-excel"),
        onResult = { uri ->
            uri?.let {
                context.contentResolver.openOutputStream(it)?.let { outputStream ->
                    val excluded = listOf("excrew")
                    val positions = listOf("Dine In", "SS", "CIC", "DJ", "Dispatch", "Cashier", "SO", "Regular", "Assembler", "Fryman", "Noodles", "Backup", "SC")
                    
                    val orderedEmps = mutableListOf<Employee>()
                    
                    positions.forEach { pos ->
                        val posEmps = allEmployees.filter { emp ->
                            val mondayDate = weekDates[0].toString()
                            val weeklyOverride = allSchedules.find { it.employeeId == emp.id && it.date == mondayDate }?.position
                            val effectivePos = weeklyOverride ?: emp.schedulerPosition ?: emp.position
                            
                            (effectivePos == pos || emp.department == pos) &&
                            !emp.isHiddenFromScheduler &&
                            allSchedules.none { s -> s.employeeId == emp.id && s.date == weekDates[0].toString() && s.tag == "HIDDEN" } &&
                            effectivePos?.lowercase() !in excluded
                        }.sortedWith(compareBy({ it.schedulerOrder }, { it.firstName }))
                        orderedEmps.addAll(posEmps)
                    }
                    
                    val otherEmps = allEmployees.filter { emp ->
                        val mondayDate = weekDates[0].toString()
                        val weeklyOverride = allSchedules.find { it.employeeId == emp.id && it.date == mondayDate }?.position
                        val effectivePos = weeklyOverride ?: emp.schedulerPosition ?: emp.position

                        effectivePos !in positions && 
                        emp.department !in positions &&
                        !emp.isHiddenFromScheduler &&
                        allSchedules.none { s -> s.employeeId == emp.id && s.date == weekDates[0].toString() && s.tag == "HIDDEN" } &&
                        effectivePos?.lowercase() !in excluded
                    }.filter { it !in orderedEmps }.sortedWith(compareBy({ it.schedulerOrder }, { it.firstName }))
                    
                    orderedEmps.addAll(otherEmps)

                    viewModel.exportSchedulerToExcel(outputStream, orderedEmps, allSchedules, weekDates) { success -> }
                }
            }
        }
    )

    LaunchedEffect(syncStatus) {
        syncStatus?.let {
            snackbarHostState.showSnackbar(it)
            viewModel.clearSyncStatus()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Employee Scheduler") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { showPrintButtons = !showPrintButtons }) {
                        Icon(if (showPrintButtons) Icons.Default.Print else Icons.Default.PrintDisabled, contentDescription = null, tint = if (showPrintButtons) Color(0xFF00ACC1) else LocalContentColor.current)
                    }
                    IconButton(onClick = { showDeleteIcons = !showDeleteIcons }) {
                        Icon(if (showDeleteIcons) Icons.Default.DeleteForever else Icons.Default.DeleteOutline, contentDescription = null, tint = if (showDeleteIcons) Color.Red else LocalContentColor.current)
                    }
                    IconButton(onClick = { showAddEmployeeDialog = true }) {
                        Icon(Icons.Default.PersonAdd, contentDescription = "Add Employee")
                    }
                    Box {
                        IconButton(onClick = { showMenu = true }) {
                            Icon(Icons.Default.MoreVert, contentDescription = "More Options")
                        }
                        DropdownMenu(expanded = showMenu, onDismissRequest = { showMenu = false }) {
                            DropdownMenuItem(text = { Text("Upload to Supabase") }, onClick = { viewModel.uploadSchedulerData(); showMenu = false }, leadingIcon = { Icon(Icons.Default.Upload, null) })
                            DropdownMenuItem(text = { Text("Download from Supabase") }, onClick = { viewModel.downloadSchedulerData(); showMenu = false }, leadingIcon = { Icon(Icons.Default.Download, null) })
                            DropdownMenuItem(text = { Text("Save to Excel") }, onClick = { excelLauncher.launch("Chowking_Schedule_${startOfWeek.toString()}.xls"); showMenu = false }, leadingIcon = { Icon(Icons.Default.TableChart, null) })
                            DropdownMenuItem(text = { Text("Scan Schedule Photo", fontWeight = FontWeight.Bold) }, onClick = { scanSchedPickerLauncher.launch("image/*"); showMenu = false }, leadingIcon = { Icon(Icons.Default.CameraAlt, null, tint = MaterialTheme.colorScheme.primary) })
                            HorizontalDivider()
                            DropdownMenuItem(text = { Text("Manage Shifts") }, onClick = { showShiftTemplateManager = true; showMenu = false }, leadingIcon = { Icon(Icons.Default.Settings, null) })
                            DropdownMenuItem(text = { Text("Manage Hidden") }, onClick = { showHiddenEmployeesDialog = true; showMenu = false }, leadingIcon = { Icon(Icons.Default.Visibility, null) })
                            DropdownMenuItem(text = { Text(if (showOrderNumbers) "Hide Rank" else "Show Rank") }, onClick = { showOrderNumbers = !showOrderNumbers; showMenu = false }, leadingIcon = { Icon(if (showOrderNumbers) Icons.Default.Filter1 else Icons.Default.FormatListNumbered, null) })
                        }
                    }
                }
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).fillMaxSize()) {
            // Week Selector
            Row(
                modifier = Modifier.fillMaxWidth().padding(8.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = { selectedDate = selectedDate.minusWeeks(1) }) { Icon(Icons.Default.ChevronLeft, null) }
                TextButton(onClick = { selectedDate = LocalDate.now() }) {
                    Text(text = "Week of ${startOfWeek.format(DateTimeFormatter.ofPattern("MMM d, yyyy"))}", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)
                }
                IconButton(onClick = { selectedDate = selectedDate.plusWeeks(1) }) { Icon(Icons.Default.ChevronRight, null) }
            }

            Box(modifier = Modifier.fillMaxSize()) {
                Column(modifier = Modifier.fillMaxSize()) {
                    // Table Header
                    Row(modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min).background(Color(0xFF455A64)).padding(vertical = 4.dp)) {
                        Text("Employee", modifier = Modifier.weight(1.5f).fillMaxHeight().padding(start = 4.dp), fontWeight = FontWeight.Bold, fontSize = 12.sp, color = Color.White)
                        weekDates.forEachIndexed { index, date ->
                            if (!hiddenDayIndices.contains(index)) {
                                Column(modifier = Modifier.weight(1f).fillMaxHeight(), horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text(date.dayOfWeek.name.take(3), fontSize = 10.sp, fontWeight = FontWeight.Bold, color = Color.White)
                                    Text(date.format(DateTimeFormatter.ofPattern("MMM d")), fontSize = 9.sp, color = Color.White.copy(alpha = 0.9f))
                                }
                            }
                        }
                    }

                    val diningPositions = listOf("Dine In", "CIC", "DJ", "Dispatch", "Cashier", "SC")
                    val kitchenPositions = listOf("SO", "Regular", "Assembler", "Fryman", "Noodles", "Backup")
                    val combinedOther = diningPositions + kitchenPositions

                    val currentMonday = LocalDate.now().with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY))
                    val isPastWeek = weekDates[0].isBefore(currentMonday)

                    LazyColumn(modifier = Modifier.fillMaxSize().background(Color.White)) {
                        item {
                            Surface(color = Color(0xFFE0F7FA), modifier = Modifier.fillMaxWidth().border(0.5.dp, Color.Black)) {
                                Text("DINING UNIT", modifier = Modifier.padding(8.dp), fontWeight = FontWeight.ExtraBold, color = Color(0xFF006064), fontSize = 15.sp, textAlign = TextAlign.Center)
                            }
                        }
                        
                        diningPositions.forEach { pos ->
                            val posEmployees = allEmployees.filter { emp ->
                                val mondayDate = weekDates[0].toString()
                                val weeklyOverride = allSchedules.find { it.employeeId == emp.id && it.date == mondayDate }?.position
                                val effectivePos = weeklyOverride ?: emp.schedulerPosition ?: emp.position
                                
                                val isPosMatch = effectivePos?.equals(pos, ignoreCase = true) == true || 
                                               emp.department?.equals(pos, ignoreCase = true) == true

                                val isExcrew = (emp.position ?: "").contains("excrew", ignoreCase = true) ||
                                               (effectivePos ?: "").contains("excrew", ignoreCase = true)

                                val isExcrewAllowed = if (isExcrew) {
                                    isPastWeek && allSchedules.any { s -> (s.employeeId == emp.id || s.employeeId == emp.employeeNo) && weekDates.any { d -> d.toString() == s.date } && !s.scheduleText.isNullOrBlank() }
                                } else {
                                    true
                                }
                                
                                isPosMatch && 
                                isExcrewAllowed &&
                                !emp.isHiddenFromScheduler &&
                                !allSchedules.any { s -> s.employeeId == emp.id && s.date == mondayDate && s.tag == "HIDDEN" }
                            }.sortedWith(compareBy({ val mDate = weekDates[0].toString(); allSchedules.find { s -> s.employeeId == it.id && s.date == mDate }?.schedulerOrder ?: it.schedulerOrder }, { it.firstName }))

                            if (posEmployees.isNotEmpty()) {
                                item {
                                    val bgColor = Color(viewModel.getPositionColor(pos).let { if (it != 0) it else 0xFFF1F8E9.toInt() })
                                    val fontColor = Color(viewModel.getPositionFontColor(pos).let { if (it != 0) it else 0xFF000000.toInt() })
                                    Surface(color = bgColor, modifier = Modifier.fillMaxWidth().border(0.5.dp, Color.Black).clickable { positionToColor = pos }) {
                                        Text(text = pos, modifier = Modifier.padding(4.dp), fontWeight = FontWeight.Black, fontSize = 12.sp, color = fontColor)
                                    }
                                }
                                items(posEmployees) { employee ->
                                    EmployeeScheduleRow(employee, weekDates, hiddenDayIndices, allSchedules.filter { it.employeeId == employee.id }, { date -> editingCell = Pair(employee, date) }, { employeeToDelete = it }, { exportTargetEmployee = it; showExportDatePicker = true }, { editingOrderEmployee = it }, showDeleteIcons, showPrintButtons, showOrderNumbers)
                                    HorizontalDivider(color = Color.Black, thickness = 0.5.dp)
                                }
                            }
                        }

                        item {
                            Spacer(Modifier.height(16.dp))
                            Surface(color = Color(0xFFFFF3E0), modifier = Modifier.fillMaxWidth().border(0.5.dp, Color.Black)) {
                                Text("KITCHEN UNIT", modifier = Modifier.padding(8.dp), fontWeight = FontWeight.ExtraBold, color = Color(0xFFE65100), fontSize = 15.sp, textAlign = TextAlign.Center)
                            }
                        }
                        
                        kitchenPositions.forEach { pos ->
                            val posEmployees = allEmployees.filter { emp ->
                                val mondayDate = weekDates[0].toString()
                                val weeklyOverride = allSchedules.find { it.employeeId == emp.id && it.date == mondayDate }?.position
                                val effectivePos = weeklyOverride ?: emp.schedulerPosition ?: emp.position
                                
                                val isPosMatch = effectivePos?.equals(pos, ignoreCase = true) == true || 
                                               emp.department?.equals(pos, ignoreCase = true) == true

                                val isExcrew = (emp.position ?: "").contains("excrew", ignoreCase = true) ||
                                               (effectivePos ?: "").contains("excrew", ignoreCase = true)

                                val isExcrewAllowed = if (isExcrew) {
                                    isPastWeek && allSchedules.any { s -> (s.employeeId == emp.id || s.employeeId == emp.employeeNo) && weekDates.any { d -> d.toString() == s.date } && !s.scheduleText.isNullOrBlank() }
                                } else {
                                    true
                                }
                                
                                isPosMatch && 
                                isExcrewAllowed &&
                                !emp.isHiddenFromScheduler &&
                                !allSchedules.any { s -> s.employeeId == emp.id && s.date == mondayDate && s.tag == "HIDDEN" }
                            }.sortedWith(compareBy({ val mDate = weekDates[0].toString(); allSchedules.find { s -> s.employeeId == it.id && s.date == mDate }?.schedulerOrder ?: it.schedulerOrder }, { it.firstName }))

                            if (posEmployees.isNotEmpty()) {
                                item {
                                    val bgColor = Color(viewModel.getPositionColor(pos).let { if (it != 0) it else 0xFFFFFDE7.toInt() })
                                    val fontColor = Color(viewModel.getPositionFontColor(pos).let { if (it != 0) it else 0xFF000000.toInt() })
                                    Surface(color = bgColor, modifier = Modifier.fillMaxWidth().border(0.5.dp, Color.Black).clickable { positionToColor = pos }) {
                                        Text(text = pos, modifier = Modifier.padding(4.dp), fontWeight = FontWeight.Black, fontSize = 12.sp, color = fontColor)
                                    }
                                }
                                items(posEmployees) { employee ->
                                    EmployeeScheduleRow(employee, weekDates, hiddenDayIndices, allSchedules.filter { it.employeeId == employee.id }, { date -> editingCell = Pair(employee, date) }, { employeeToDelete = it }, { exportTargetEmployee = it; showExportDatePicker = true }, { editingOrderEmployee = it }, showDeleteIcons, showPrintButtons, showOrderNumbers)
                                    HorizontalDivider(color = Color.Black, thickness = 0.5.dp)
                                }
                            }
                        }
                        
                    }
                }
            }
        }
    }

    if (showAddEmployeeDialog) {
        AddEmployeeDialog(allEmployees, { emp, pos ->
            viewModel.saveSchedule(EmployeeSchedule(emp.id, weekDates[0].toString(), position = pos))
            showAddEmployeeDialog = false
        }, { showAddEmployeeDialog = false })
    }

    if (showShiftTemplateManager) {
        ShiftTemplateManagerDialog(allShiftTemplates, { viewModel.saveShiftTemplate(it) }, { viewModel.deleteShiftTemplate(it) }, { showShiftTemplateManager = false })
    }

    editingCell?.let { (emp, date) ->
        ScheduleEditDialog(
            employee = emp,
            date = date,
            currentSchedule = allSchedules.find { it.employeeId == emp.id && it.date == date.toString() },
            templates = allShiftTemplates,
            onSave = { viewModel.saveSchedule(it) },
            onDelete = { viewModel.deleteSchedule(it) },
            onPostToDTR = { sched ->
                if (sched.tag == "READOUT") {
                    exportTargetEmployee = allEmployees.find { it.id == sched.employeeId }
                    showExportDatePicker = true
                } else {
                    allEmployees.find { it.id == sched.employeeId }?.let { viewModel.batchSyncSchedulesToDTR(it, listOf(sched)) }
                }
            },
            onDismiss = { editingCell = null }
        )
    }

    if (showHiddenEmployeesDialog) {
        HiddenEmployeesDialog(allEmployees, allSchedules, weekDates, { emp ->
            val hiddenSchedules = allSchedules.filter { s ->
                (s.employeeId == emp.id || s.employeeId == emp.employeeNo) && s.tag == "HIDDEN"
            }
            if (hiddenSchedules.isNotEmpty()) {
                hiddenSchedules.forEach { s ->
                    viewModel.deleteSchedule(s)
                }
            } else {
                weekDates.forEach { date ->
                    viewModel.deleteSchedule(EmployeeSchedule(emp.id, date.toString(), tag = "HIDDEN"))
                    if (!emp.employeeNo.isNullOrBlank() && emp.employeeNo != emp.id) {
                        viewModel.deleteSchedule(EmployeeSchedule(emp.employeeNo!!, date.toString(), tag = "HIDDEN"))
                    }
                }
            }
            if (emp.isHiddenFromScheduler) {
                viewModel.updateEmployee(context, emp.copy(isHiddenFromScheduler = false))
            }
        }, { showHiddenEmployeesDialog = false })
    }

    if (employeeToDelete != null) {
        AlertDialog(
            onDismissRequest = { employeeToDelete = null },
            title = { Text("Hide Employee") },
            text = { Text("Hide ${employeeToDelete?.firstName ?: ""} from this week's scheduler?") },
            confirmButton = {
                TextButton(onClick = {
                    val targetEmp = employeeToDelete!!
                    val mondayDate = weekDates[0].toString()
                    viewModel.saveSchedule(EmployeeSchedule(targetEmp.id, mondayDate, tag = "HIDDEN"))
                    if (!targetEmp.employeeNo.isNullOrBlank() && targetEmp.employeeNo != targetEmp.id) {
                        viewModel.saveSchedule(EmployeeSchedule(targetEmp.employeeNo!!, mondayDate, tag = "HIDDEN"))
                    }
                    employeeToDelete = null
                }) { Text("Hide", color = MaterialTheme.colorScheme.error) }
            },
            dismissButton = { TextButton(onClick = { employeeToDelete = null }) { Text("Cancel") } }
        )
    }

    if (editingOrderEmployee != null) {
        val targetEmp = editingOrderEmployee!!
        val mondayDate = weekDates[0].toString()
        val mondaySched = allSchedules.find { it.employeeId == targetEmp.id && it.date == mondayDate }
        val currentSchedulerPos = mondaySched?.position ?: targetEmp.schedulerPosition ?: targetEmp.position ?: "Crew"
        val currentOrder = mondaySched?.schedulerOrder ?: targetEmp.schedulerOrder ?: 0

        var selectedStation by remember { mutableStateOf(currentSchedulerPos) }
        var orderText by remember { mutableStateOf(currentOrder.toString()) }
        var showStationDropdown by remember { mutableStateOf(false) }

        val availableStations = listOf(
            "Dine In", "CIC", "DJ", "Dispatch", "Cashier", "SS", "SC",
            "SO", "Regular", "Assembler", "Fryman", "Noodles", "Backup"
        )

        AlertDialog(
            onDismissRequest = { editingOrderEmployee = null },
            title = {
                Column {
                    Text("Edit Scheduler Station & Rank", fontWeight = FontWeight.Bold)
                    Text(
                        text = "${targetEmp.firstName ?: ""} ${targetEmp.lastName ?: ""}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Surface(
                        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.5f),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(10.dp)) {
                            Text(
                                text = "🔒 Masterlist Station: ${targetEmp.position ?: "Crew"}",
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSecondaryContainer
                            )
                            Text(
                                text = "(Masterlist station stays untouched on the front page)",
                                style = MaterialTheme.typography.bodySmall,
                                fontSize = 10.sp,
                                color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.7f)
                            )
                        }
                    }

                    Box(modifier = Modifier.fillMaxWidth()) {
                        OutlinedTextField(
                            value = selectedStation,
                            onValueChange = { selectedStation = it },
                            label = { Text("Scheduler Station") },
                            trailingIcon = {
                                IconButton(onClick = { showStationDropdown = true }) {
                                    Icon(Icons.Default.ArrowDropDown, contentDescription = "Select Station")
                                }
                            },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true
                        )
                        DropdownMenu(
                            expanded = showStationDropdown,
                            onDismissRequest = { showStationDropdown = false },
                            modifier = Modifier.fillMaxWidth(0.7f)
                        ) {
                            availableStations.forEach { station ->
                                DropdownMenuItem(
                                    text = { Text(station, fontWeight = if (station.equals(selectedStation, ignoreCase = true)) FontWeight.Bold else FontWeight.Normal) },
                                    onClick = {
                                        selectedStation = station
                                        showStationDropdown = false
                                    }
                                )
                            }
                        }
                    }

                    OutlinedTextField(
                        value = orderText,
                        onValueChange = { orderText = it },
                        label = { Text("Rank / Display Order") },
                        modifier = Modifier.fillMaxWidth(),
                        keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(
                            keyboardType = androidx.compose.ui.text.input.KeyboardType.Number
                        ),
                        singleLine = true
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        val order = orderText.toIntOrNull() ?: 0

                        val existingMonday = allSchedules.find { it.employeeId == targetEmp.id && it.date == mondayDate }
                        val updatedMonday = (existingMonday ?: EmployeeSchedule(targetEmp.id, mondayDate)).copy(
                            position = selectedStation.trim(),
                            schedulerOrder = order
                        )
                        viewModel.saveSchedule(updatedMonday)

                        val updatedEmp = targetEmp.copy(
                            schedulerPosition = selectedStation.trim(),
                            schedulerOrder = order
                        )
                        viewModel.updateEmployee(context, updatedEmp)

                        editingOrderEmployee = null
                    }
                ) {
                    Text("Save Changes")
                }
            },
            dismissButton = {
                TextButton(onClick = { editingOrderEmployee = null }) {
                    Text("Cancel")
                }
            }
        )
    }

    if (showExportDatePicker) {
        AlertDialog(onDismissRequest = { showExportDatePicker = false }, title = { Text("Generate Readout") }, text = { Text("Generate schedule readout for the selected range?") }, confirmButton = { TextButton(onClick = {
            exportTargetEmployee?.let { emp ->
                val scheds = allSchedules.filter { it.employeeId == emp.id && it.date >= exportStartDate.toString() && it.date <= exportEndDate.toString() }
                readoutSchedules = scheds
                showReadoutDialog = true
            }
            showExportDatePicker = false
        }) { Text("Generate") } }, dismissButton = { TextButton(onClick = { showExportDatePicker = false }) { Text("Cancel") } })
    }

    if (showReadoutDialog) {
        AlertDialog(
            onDismissRequest = { showReadoutDialog = false },
            title = { Text("Schedule Readout") },
            text = {
                val text = remember(readoutSchedules) { readoutSchedules.joinToString("\n") { "${it.date}: ${it.scheduleText ?: it.tag ?: ""}" } }
                Box(modifier = Modifier.heightIn(max = 300.dp).verticalScroll(rememberScrollState())) { Text(text) }
            },
            confirmButton = { TextButton(onClick = {
                val clipboard = context.getSystemService(android.content.Context.CLIPBOARD_SERVICE) as android.content.ClipboardManager
                clipboard.setPrimaryClip(android.content.ClipData.newPlainText("Schedule", readoutSchedules.joinToString("\n") { "${it.date}: ${it.scheduleText ?: it.tag ?: ""}" }))
                showReadoutDialog = false
                scope.launch { snackbarHostState.showSnackbar("Readout copied to clipboard") }
            }) { Text("Copy") } },
            dismissButton = { TextButton(onClick = { showReadoutDialog = false }) { Text("Close") } }
        )
    }

    if (positionToColor != null) {
        AlertDialog(onDismissRequest = { positionToColor = null }, title = { Text("Color Settings") }, text = { Text("Modify colors for ${positionToColor}") }, confirmButton = { TextButton(onClick = { positionToColor = null }) { Text("Close") } })
    }

    if (showScanPreviewDialog) {
        ScanScheduleDialog(
            scannedRows = scannedRowsState,
            allEmployees = allEmployees,
            weekDates = weekDates,
            onConfirm = { schedulesToSave ->
                schedulesToSave.forEach { sched ->
                    viewModel.saveSchedule(sched)
                }
                showScanPreviewDialog = false
                scope.launch { snackbarHostState.showSnackbar("✅ Successfully imported ${schedulesToSave.size} scanned shift(s)!") }
            },
            onDismiss = { showScanPreviewDialog = false }
        )
    }
}

@Composable
fun EmployeeScheduleRow(
    employee: Employee,
    dates: List<LocalDate>,
    hiddenDayIndices: Set<Int>,
    schedules: List<EmployeeSchedule>,
    onClick: (LocalDate) -> Unit,
    onDeleteEmployee: (Employee) -> Unit,
    onExportClick: (Employee) -> Unit,
    onEditOrder: (Employee) -> Unit,
    showDeleteIcon: Boolean,
    showPrintIcon: Boolean,
    showOrderNumber: Boolean
) {
    val configuration = LocalConfiguration.current
    val isLandscape = configuration.orientation == android.content.res.Configuration.ORIENTATION_LANDSCAPE
    val mondayDate = dates[0].toString()
    val weeklySchedule = schedules.find { it.date == mondayDate }
    val effectiveOrder = weeklySchedule?.schedulerOrder ?: employee.schedulerOrder ?: 0
    val effectivePos = weeklySchedule?.position ?: employee.schedulerPosition ?: employee.position

    Row(modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min), verticalAlignment = Alignment.CenterVertically) {
        Box(modifier = Modifier.weight(1.5f).fillMaxHeight().border(0.5.dp, Color.Black).padding(start = 4.dp), contentAlignment = Alignment.CenterStart) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                if (showDeleteIcon) {
                    IconButton(onClick = { onDeleteEmployee(employee) }, modifier = Modifier.size(24.dp)) { Icon(Icons.Default.Close, null, tint = Color.Red, modifier = Modifier.size(16.dp)) }
                }
                Column(modifier = Modifier.weight(1f).clickable { onEditOrder(employee) }) {
                    Text(
                        text = employee.firstName ?: "",
                        fontSize = if (isLandscape) 9.sp else 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black,
                        maxLines = 1
                    )
                    if (showOrderNumber) {
                        Text(
                            text = "[$effectiveOrder]",
                            fontSize = if (isLandscape) 7.sp else 8.sp,
                            color = Color.DarkGray,
                            maxLines = 1
                        )
                    }
                }
                if (showPrintIcon) {
                    IconButton(onClick = { onExportClick(employee) }, modifier = Modifier.size(24.dp)) { Icon(Icons.Default.Print, null, tint = Color(0xFF00ACC1).copy(alpha = 0.7f), modifier = Modifier.size(if (isLandscape) 10.dp else 14.dp)) }
                }
            }
        }
        dates.forEachIndexed { index, date ->
            if (!hiddenDayIndices.contains(index)) {
                val schedule = schedules.find { it.date == date.toString() }
                val shiftText = (schedule?.scheduleText ?: schedule?.tag ?: "").trim()
                val textLower = shiftText.lowercase()

                val isAbsent = schedule?.superscript?.equals("absent", ignoreCase = true) == true ||
                               schedule?.tag?.equals("absent", ignoreCase = true) == true ||
                               shiftText.equals("absent", ignoreCase = true)

                val boxColor = schedule?.color?.let { Color(it) } ?: when {
                    isAbsent -> Color(0xFFE57373)
                    schedule?.tag in listOf("RD", "RRD", "VL") -> Color(0xFF64B5F6)
                    schedule?.tag in listOf("SICK", "SL") -> Color(0xFFE57373)
                    schedule?.tag == "NS" -> Color(0xFFFFB74D)
                    else -> Color.White
                }
                val boxFontColor = schedule?.fontColor?.let { Color(it) } ?: if (isAbsent || (schedule?.tag != null && schedule.tag != "HIDDEN")) Color.White else Color.Black

                Box(modifier = Modifier.weight(1f).fillMaxHeight().background(boxColor).border(0.5.dp, Color.Black).clickable { onClick(date) }.padding(if (isLandscape) 1.dp else 2.dp), contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
                        if (!schedule?.superscript.isNullOrBlank()) {
                            Text(text = schedule!!.superscript!!, fontSize = if (isLandscape) 6.sp else 7.sp, fontWeight = FontWeight.ExtraBold, color = boxFontColor.copy(alpha = 0.7f), lineHeight = if (isLandscape) 6.sp else 7.sp)
                        }
                        Text(text = if (shiftText != "HIDDEN") shiftText else "", fontSize = if (isLandscape) 8.sp else 10.sp, textAlign = TextAlign.Center, fontWeight = FontWeight.Bold, color = boxFontColor)
                    }
                }
            }
        }
    }
}

@Composable
fun AddEmployeeDialog(
    allEmployees: List<Employee>,
    onSave: (Employee, String) -> Unit,
    onDismiss: () -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedEmployee by remember { mutableStateOf<Employee?>(null) }
    var position by remember { mutableStateOf("") }
    var expandedPos by remember { mutableStateOf(false) }
    
    val positions = listOf("Dine In", "CIC", "DJ", "Dispatch", "Cashier", "SC", "SO", "Regular", "Assembler", "Fryman", "Noodles", "Backup", "SS")
    val excluded = listOf("excrew", "manager", "assistant manager", "coordinator")

    val filteredEmployees = remember(allEmployees, searchQuery) {
        allEmployees.filter { emp ->
            val fullName = "${emp.firstName ?: ""} ${emp.lastName ?: ""}".lowercase()
            val pos = (emp.position ?: "").lowercase()
            val isExcrew = pos.contains("excrew") || emp.position?.contains("excrew", ignoreCase = true) == true
            
            !isExcrew &&
            !excluded.any { ex -> pos.contains(ex) } &&
            (searchQuery.isEmpty() || fullName.contains(searchQuery.lowercase()))
        }.sortedBy { it.firstName }
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Add Personnel to Schedule") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedTextField(value = searchQuery, onValueChange = { searchQuery = it }, label = { Text("Search Name") }, modifier = Modifier.fillMaxWidth(), leadingIcon = { Icon(Icons.Default.Search, null) }, singleLine = true)
                LazyColumn(modifier = Modifier.fillMaxWidth().heightIn(max = 200.dp).border(1.dp, Color.LightGray, MaterialTheme.shapes.medium)) {
                    items(filteredEmployees) { emp ->
                        val isSelected = selectedEmployee?.id == emp.id
                        Row(modifier = Modifier.fillMaxWidth().clickable { selectedEmployee = emp; if (position.isEmpty()) position = emp.position ?: "" }.background(if (isSelected) MaterialTheme.colorScheme.primaryContainer else Color.Transparent).padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(imageVector = if (isSelected) Icons.Default.CheckCircle else Icons.Default.Person, contentDescription = null, tint = if (isSelected) MaterialTheme.colorScheme.primary else Color.Gray, modifier = Modifier.size(20.dp))
                            Spacer(Modifier.width(12.dp))
                            Text(text = emp.firstName ?: "", fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal)
                        }
                        HorizontalDivider(modifier = Modifier.padding(horizontal = 8.dp), thickness = 0.5.dp)
                    }
                }
                Box {
                    OutlinedTextField(value = position, onValueChange = { position = it }, label = { Text("Station / Position") }, trailingIcon = { IconButton(onClick = { expandedPos = true }) { Icon(Icons.Default.ArrowDropDown, null) } }, modifier = Modifier.fillMaxWidth(), singleLine = true)
                    DropdownMenu(expanded = expandedPos, onDismissRequest = { expandedPos = false }, modifier = Modifier.fillMaxWidth(0.7f)) {
                        positions.forEach { pos -> DropdownMenuItem(text = { Text(pos) }, onClick = { position = pos; expandedPos = false }) }
                    }
                }
            }
        },
        confirmButton = { Button(onClick = { selectedEmployee?.let { onSave(it, position) } }, enabled = selectedEmployee != null && position.isNotBlank(), modifier = Modifier.fillMaxWidth()) { Text("Add to Schedule") } },
        dismissButton = { TextButton(onClick = onDismiss, modifier = Modifier.fillMaxWidth()) { Text("Cancel") } }
    )
}

@Composable
fun HiddenEmployeesDialog(
    allEmployees: List<Employee>, 
    allSchedules: List<EmployeeSchedule>, 
    weekDates: List<LocalDate>, 
    onToggleVisibility: (Employee) -> Unit, 
    onDismiss: () -> Unit
) {
    val hiddenEmps = remember(allEmployees, allSchedules, weekDates) {
        allEmployees.filter { emp -> 
            emp.isHiddenFromScheduler || 
            allSchedules.any { s -> 
                (s.employeeId == emp.id || s.employeeId == emp.employeeNo) && s.tag == "HIDDEN" 
            } 
        }.distinctBy { it.id }
    }

    AlertDialog(
        onDismissRequest = onDismiss, 
        title = { Text("Hidden Employees (Scheduler)") }, 
        text = { 
            if (hiddenEmps.isEmpty()) {
                Text("No hidden employees in scheduler.", modifier = Modifier.padding(16.dp))
            } else {
                LazyColumn(modifier = Modifier.fillMaxWidth().heightIn(max = 300.dp)) { 
                    items(hiddenEmps) { emp -> 
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp), 
                            verticalAlignment = Alignment.CenterVertically
                        ) { 
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "${emp.firstName ?: ""} ${emp.lastName ?: ""}".trim().ifEmpty { emp.employeeNo ?: "Employee" },
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 13.sp
                                )
                                Text(
                                    text = "ID: ${emp.employeeNo ?: emp.id} • ${emp.position ?: "Crew"}",
                                    fontSize = 10.sp,
                                    color = Color.Gray
                                )
                            }
                            Button(
                                onClick = { onToggleVisibility(emp) },
                                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
                            ) { 
                                Text("Unhide") 
                            } 
                        }
                        HorizontalDivider(thickness = 0.5.dp)
                    } 
                } 
            }
        }, 
        confirmButton = { 
            TextButton(onClick = onDismiss) { 
                Text("Close") 
            } 
        }
    )
}

@OptIn(ExperimentalLayoutApi::class, ExperimentalMaterial3Api::class)
@Composable
fun ScheduleEditDialog(employee: Employee, date: LocalDate, currentSchedule: EmployeeSchedule?, templates: List<ShiftTemplate>, onSave: (EmployeeSchedule) -> Unit, onDelete: (EmployeeSchedule) -> Unit, onPostToDTR: (EmployeeSchedule) -> Unit, onDismiss: () -> Unit) {
    var selectedColor by remember { mutableStateOf(currentSchedule?.color?.let { Color(it) } ?: Color.Transparent) }
    var expandedDropdown by remember { mutableStateOf(false) }
    val sortedTemplates = templates.sortedBy { it.timeRange }
    val colors = listOf(
        Color.Transparent, Color.White,
        Color(0xFFE0F2FE), Color(0xFFFEF3C7), Color(0xFFF3E8FF), Color(0xFFDCFCE7), Color(0xFFFFE4E6),
        Color(0xFF64B5F6), Color(0xFF2563EB), Color(0xFFE57373), Color(0xFFDC2626),
        Color(0xFFFFB74D), Color(0xFFF59E0B), Color(0xFF81C784), Color(0xFF16A34A),
        Color(0xFFBA68C8), Color(0xFF9333EA), Color(0xFFFF8A65), Color(0xFFEA580C),
        Color(0xFF4DD0E1), Color(0xFF06B6D4), Color(0xFFAED581), Color(0xFFFFD54F),
        Color(0xFFFF80AB), Color(0xFF90A4AE), Color(0xFF263238)
    )
    AlertDialog(onDismissRequest = onDismiss, title = { Text("Schedule for ${employee.firstName} on ${date.format(DateTimeFormatter.ofPattern("MMM d"))}") }, text = {
        Column(modifier = Modifier.fillMaxWidth()) {
            Text("Select Shift:", fontWeight = FontWeight.Bold, fontSize = 11.sp)
            Box(modifier = Modifier.fillMaxWidth().padding(vertical = 2.dp)) {
                OutlinedButton(onClick = { expandedDropdown = true }, modifier = Modifier.fillMaxWidth().height(36.dp), contentPadding = PaddingValues(4.dp)) { Text(currentSchedule?.scheduleText ?: "Select Shift", fontSize = 11.sp); Icon(Icons.Default.ArrowDropDown, null, modifier = Modifier.size(16.dp)) }
                DropdownMenu(expanded = expandedDropdown, onDismissRequest = { expandedDropdown = false }, modifier = Modifier.fillMaxWidth(0.8f)) {
                    sortedTemplates.forEach { template -> DropdownMenuItem(text = { Text(template.timeRange) }, onClick = { onSave(EmployeeSchedule(employeeId = employee.id, date = date.toString(), scheduleText = template.timeRange, color = template.color ?: selectedColor.toArgb().takeIf { it != Color.Transparent.toArgb() }, fontColor = template.fontColor)); expandedDropdown = false }) }
                }
            }
            Spacer(Modifier.height(4.dp))
            Text("Box Color:", fontWeight = FontWeight.Bold, fontSize = 11.sp)
            FlowRow(modifier = Modifier.padding(vertical = 2.dp), horizontalArrangement = Arrangement.spacedBy(4.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                colors.forEach { color -> Box(modifier = Modifier.size(24.dp).background(color, shape = androidx.compose.foundation.shape.CircleShape).border(if (selectedColor == color) 2.dp else 1.dp, if (selectedColor == color) MaterialTheme.colorScheme.primary else Color.LightGray, shape = androidx.compose.foundation.shape.CircleShape).clickable { selectedColor = color }) }
            }
            Spacer(Modifier.height(4.dp))
            Text("Mini Tag / Superscript:", fontWeight = FontWeight.Bold, fontSize = 11.sp)
            var superText by remember { mutableStateOf(currentSchedule?.superscript ?: "") }
            OutlinedTextField(value = superText, onValueChange = { superText = it; if (currentSchedule != null) onSave(currentSchedule.copy(superscript = it)) }, label = { Text("e.g. RTF, DP, CA, DJ, Kiosk, 2nd TC, Absent", fontSize = 9.sp) }, modifier = Modifier.fillMaxWidth().height(50.dp), singleLine = true)
            FlowRow(modifier = Modifier.padding(vertical = 2.dp), horizontalArrangement = Arrangement.spacedBy(4.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                listOf("RTF", "DP", "CA", "DJ", "Kiosk", "2nd TC", "Absent").forEach { tag ->
                    AssistChip(
                        onClick = {
                            superText = tag
                            if (currentSchedule != null) onSave(currentSchedule.copy(superscript = tag))
                            else onSave(EmployeeSchedule(employee.id, date.toString(), superscript = tag))
                        },
                        label = { Text(tag, fontSize = 9.5.sp, fontWeight = FontWeight.Bold) },
                        modifier = Modifier.height(28.dp)
                    )
                }
            }
            Spacer(Modifier.height(4.dp))
            Text("Quick Tags:", fontWeight = FontWeight.Bold, fontSize = 11.sp)
            FlowRow(modifier = Modifier.padding(vertical = 2.dp), horizontalArrangement = Arrangement.spacedBy(4.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                listOf("RD", "RRD", "VL", "SL", "SICK", "NS", "OFF", "VACANT", "ABSENT").forEach { tag ->
                    val btnBg = when(tag) {
                        "RD", "RRD" -> Color(0xFF1E88E5)
                        "VL", "SL" -> Color(0xFF2E7D32)
                        "SICK", "ABSENT" -> Color(0xFFC62828)
                        "NS" -> Color(0xFFE65100)
                        else -> Color(0xFF546E7A)
                    }
                    Button(
                        onClick = { onSave(EmployeeSchedule(employee.id, date.toString(), tag = tag)) },
                        colors = ButtonDefaults.buttonColors(containerColor = btnBg),
                        shape = RoundedCornerShape(12.dp),
                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp),
                        modifier = Modifier.height(28.dp)
                    ) {
                        Text(tag, fontSize = 10.sp, fontWeight = FontWeight.ExtraBold, color = Color.White)
                    }
                }
            }
            if (currentSchedule != null) {
                Spacer(Modifier.height(4.dp))
                Button(onClick = { onPostToDTR(currentSchedule) }, modifier = Modifier.fillMaxWidth().height(34.dp), colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E7D32)), shape = RoundedCornerShape(6.dp), contentPadding = PaddingValues(2.dp)) { Icon(Icons.Default.Send, null, modifier = Modifier.size(14.dp)); Spacer(Modifier.width(4.dp)); Text("Post to DTR", fontSize = 11.sp) }
            }
            Button(onClick = { onDismiss(); onPostToDTR(EmployeeSchedule(employee.id, date.toString(), tag = "READOUT")) }, modifier = Modifier.fillMaxWidth().padding(top = 4.dp).height(34.dp), colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF00ACC1)), shape = RoundedCornerShape(6.dp), contentPadding = PaddingValues(2.dp)) { Icon(Icons.Default.Print, null, modifier = Modifier.size(14.dp)); Spacer(Modifier.width(4.dp)); Text("Schedule Readout", fontSize = 11.sp) }
        }
    }, confirmButton = { TextButton(onClick = { if (currentSchedule != null && selectedColor.toArgb() != currentSchedule.color) onSave(currentSchedule.copy(color = selectedColor.toArgb().takeIf { it != Color.Transparent.toArgb() })); onDismiss() }) { Text("Apply Color") } }, dismissButton = { if (currentSchedule != null) TextButton(onClick = { onDelete(currentSchedule) }) { Text("Clear", color = MaterialTheme.colorScheme.error) } } )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ShiftTemplateManagerDialog(templates: List<ShiftTemplate>, onSave: (ShiftTemplate) -> Unit, onDelete: (ShiftTemplate) -> Unit, onDismiss: () -> Unit) {
    var newShift by remember { mutableStateOf("") }
    AlertDialog(onDismissRequest = onDismiss, title = { Text("Manage Shift Templates") }, text = {
        Column {
            Row(verticalAlignment = Alignment.CenterVertically) {
                TextField(value = newShift, onValueChange = { newShift = it }, placeholder = { Text("e.g. 11-10") }, modifier = Modifier.weight(1f))
                IconButton(onClick = { if (newShift.isNotBlank()) { onSave(ShiftTemplate(newShift)); newShift = "" } }) { Icon(Icons.Default.Add, null) }
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text("Existing Shifts:", fontWeight = FontWeight.Bold)
            val sortedTemplates = templates.sortedBy { it.timeRange }
            FlowRow(modifier = Modifier.padding(vertical = 8.dp), horizontalArrangement = Arrangement.spacedBy(4.dp)) { sortedTemplates.forEach { template -> InputChip(selected = false, onClick = { }, label = { Text(template.timeRange) }, trailingIcon = { IconButton(onClick = { onDelete(template) }, modifier = Modifier.size(18.dp)) { Icon(Icons.Default.Close, null) } }) } }
        }
    }, confirmButton = { TextButton(onClick = onDismiss) { Text("Done") } })
}

data class ScannedScheduleItem(
    val employeeId: String,
    val employeeName: String,
    val date: String,
    val dayName: String,
    val shiftText: String
)

fun parseScannedScheduleImageText(
    ocrText: String,
    allEmployees: List<Employee>,
    weekDates: List<LocalDate>
): List<ScannedScheduleItem> {
    val lines = ocrText.split("\n").map { it.trim() }.filter { it.isNotBlank() }
    val dayNames = listOf("MONDAY", "TUESDAY", "WEDNESDAY", "THURSDAY", "FRIDAY", "SATURDAY", "SUNDAY")
    val items = mutableListOf<ScannedScheduleItem>()

    allEmployees.filter { it.position != "Excrew" }.forEach { emp ->
        val firstName = (emp.firstName ?: "").lowercase()
        val lastName = (emp.lastName ?: "").lowercase()
        val fullName = "$firstName $lastName".trim()
        val empNo = emp.employeeNo ?: emp.id

        lines.forEach { line ->
            val lineLow = line.lowercase()
            val isNameMatched = (firstName.length >= 3 && lineLow.contains(firstName)) ||
                                  (lastName.length >= 3 && lineLow.contains(lastName)) ||
                                  (fullName.length >= 4 && lineLow.contains(fullName))

            if (isNameMatched) {
                val shiftMatches = Regex("(\\d{1,2}\\s*(?:AM|PM)?\\s*[-\\u2013\\u2014]\\s*\\d{1,2}\\s*(?:AM|PM)?)|(\\bRD\\b|\\bRRD\\b|\\bSICK\\b|\\bNS\\b)", RegexOption.IGNORE_CASE)
                    .findAll(line)
                    .map { it.value }
                    .toList()

                if (shiftMatches.isNotEmpty()) {
                    shiftMatches.forEachIndexed { dayIdx, rawShift ->
                        if (dayIdx < 7 && dayIdx < weekDates.size) {
                            val cleanShift = rawShift.trim().uppercase()
                                .replace(Regex("\\s*AM", RegexOption.IGNORE_CASE), "")
                                .replace(Regex("\\s*PM", RegexOption.IGNORE_CASE), "")
                                .replace(Regex("\\s*[-\\u2013\\u2014]\\s*"), "-")

                            items.add(
                                ScannedScheduleItem(
                                    employeeId = empNo,
                                    employeeName = "${emp.firstName ?: ""} ${emp.lastName ?: ""}".trim(),
                                    date = weekDates[dayIdx].toString(),
                                    dayName = dayNames[dayIdx],
                                    shiftText = cleanShift
                                )
                            )
                        }
                    }
                }
            }
        }
    }
    return items
}

data class OcrTextElement(
    val text: String,
    val x: Int,
    val y: Int
)

data class ScannedEmployeeRow(
    val scannedNameText: String,
    val selectedEmployee: Employee?,
    val shiftsByDay: Map<Int, String>
)

fun parseScannedScheduleImageVisionTextRows(
    visionText: com.google.mlkit.vision.text.Text,
    allEmployees: List<Employee>,
    context: android.content.Context
): List<ScannedEmployeeRow> {
    val prefs = context.getSharedPreferences("scan_alias_map", android.content.Context.MODE_PRIVATE)
    val rawElements = mutableListOf<OcrTextElement>()

    visionText.textBlocks.forEach { block ->
        block.lines.forEach { line ->
            line.elements.forEach { element ->
                val box = element.boundingBox
                if (box != null) {
                    rawElements.add(
                        OcrTextElement(
                            text = element.text,
                            x = box.left,
                            y = (box.top + box.bottom) / 2
                        )
                    )
                }
            }
        }
    }

    if (rawElements.isEmpty()) return emptyList()

    val rows = mutableListOf<MutableList<OcrTextElement>>()
    rawElements.sortBy { it.y }

    rawElements.forEach { element ->
        val matchingRow = rows.find { row ->
            row.isNotEmpty() && kotlin.math.abs(row.first().y - element.y) < 26
        }
        if (matchingRow != null) {
            matchingRow.add(element)
        } else {
            rows.add(mutableListOf(element))
        }
    }

    // Detect Day Headers (MONDAY, TUESDAY, WEDNESDAY, etc.)
    val dayNames = listOf("MONDAY", "TUESDAY", "WEDNESDAY", "THURSDAY", "FRIDAY", "SATURDAY", "SUNDAY")
    val detectedDayCols = mutableMapOf<Int, Int>() // dayIdx -> X coordinate

    rawElements.forEach { elem ->
        val textUpper = elem.text.uppercase().trim()
        dayNames.forEachIndexed { idx, dayName ->
            if (textUpper.contains(dayName)) {
                detectedDayCols[idx] = elem.x
            }
        }
    }

    val activeEmps = allEmployees.filter { it.position != "Excrew" }
    val resultRows = mutableListOf<ScannedEmployeeRow>()

    val allShiftElements = rawElements.filter { elem ->
        Regex("(\\d{1,2}\\s*(?:AM|PM)?\\s*[-\\u2013\\u2014]\\s*\\d{1,2}\\s*(?:AM|PM)?)|(\\bRD\\b|\\bRRD\\b|\\bSICK\\b|\\bVL\\b|\\bSL\\b|\\bNS\\b|\\bOFF\\b)", RegexOption.IGNORE_CASE)
            .containsMatchIn(elem.text)
    }

    if (allShiftElements.isEmpty()) return emptyList()

    val minShiftX = allShiftElements.minOf { it.x }
    val maxShiftX = allShiftElements.maxOf { it.x }
    val shiftAreaWidth = (maxShiftX - minShiftX).coerceAtLeast(1)

    rows.forEach { rowElements ->
        rowElements.sortBy { it.x }

        val rowShiftElements = rowElements.filter { elem ->
            Regex("(\\d{1,2}\\s*(?:AM|PM)?\\s*[-\\u2013\\u2014]\\s*\\d{1,2}\\s*(?:AM|PM)?)|(\\bRD\\b|\\bRRD\\b|\\bSICK\\b|\\bVL\\b|\\bSL\\b|\\bNS\\b|\\bOFF\\b)", RegexOption.IGNORE_CASE)
                .containsMatchIn(elem.text)
        }

        if (rowShiftElements.isNotEmpty()) {
            val nameElements = rowElements.filter { it.x < rowShiftElements.first().x }
            val rawScannedName = nameElements.joinToString(" ") { it.text }.ifBlank {
                rowElements.firstOrNull()?.text ?: "Unknown"
            }

            // Clean non-name position headers
            val cleanScannedName = rawScannedName
                .replace(Regex("(?i)\\b(SO|ASSEMBLER|DISPATCH|FRYMAN|NOODLES|BACKUP|REGULARS|CREW|SC|KITCHEN|UNIT)\\b"), "")
                .replace(Regex("[^a-zA-Z\\s]"), "")
                .replace("\\s+".toRegex(), " ")
                .trim()
                .ifBlank { rawScannedName }

            val aliasKey = cleanScannedName.lowercase().trim()
            val rememberedEmpId = prefs.getString(aliasKey, null)

            var matchedEmp: Employee? = null
            if (!rememberedEmpId.isNullOrBlank()) {
                matchedEmp = activeEmps.find { (it.employeeNo ?: it.id) == rememberedEmpId }
            }

            if (matchedEmp == null) {
                // Exact/Alias Match dictionary
                matchedEmp = activeEmps.find { emp ->
                    val firstName = (emp.firstName ?: "").lowercase().trim()
                    val lastName = (emp.lastName ?: "").lowercase().trim()
                    val fullName = "$firstName $lastName".trim()

                    (firstName.length >= 3 && aliasKey.contains(firstName)) ||
                    (lastName.length >= 3 && aliasKey.contains(lastName)) ||
                    (fullName.length >= 3 && aliasKey.contains(fullName)) ||
                    (aliasKey.contains("arwin") && firstName.contains("arwin")) ||
                    (aliasKey.contains("angie") && firstName.contains("angelica")) ||
                    (aliasKey.contains("jep") && (firstName.contains("mirwin") || firstName.contains("jep"))) ||
                    (aliasKey.contains("clarence") && (firstName.contains("john") || firstName.contains("clarence"))) ||
                    (aliasKey.contains("kevin") && (firstName.contains("mark") || firstName.contains("kevin")))
                }
            }

            val shiftsMap = mutableMapOf<Int, String>()
            rowShiftElements.forEach { elem ->
                var dayIdx = 0

                if (detectedDayCols.isNotEmpty()) {
                    // Match to closest detected day column X
                    dayIdx = detectedDayCols.minByOrNull { kotlin.math.abs(it.value - elem.x) }?.key ?: 0
                } else {
                    val numCols = if (detectedDayCols.isNotEmpty()) detectedDayCols.size else 6
                    val colWidth = shiftAreaWidth / numCols.toDouble()
                    dayIdx = kotlin.math.round((elem.x - minShiftX) / colWidth).toInt().coerceIn(0, 6)
                }

                var cleanShift = elem.text.trim().uppercase()
                    .replace(Regex("\\s*AM", RegexOption.IGNORE_CASE), "")
                    .replace(Regex("\\s*PM", RegexOption.IGNORE_CASE), "")
                    .replace(Regex("\\s*[-\\u2013\\u2014]\\s*"), "-")

                // Extract core shift pattern
                val shiftMatch = Regex("(\\d{1,2}-\\d{1,2})|(\\bRD\\b|\\bRRD\\b|\\bSICK\\b|\\bVL\\b|\\bSL\\b|\\bNS\\b|\\bOFF\\b)", RegexOption.IGNORE_CASE).find(cleanShift)
                if (shiftMatch != null) {
                    cleanShift = shiftMatch.value.uppercase()
                }

                shiftsMap[dayIdx] = cleanShift
            }

            resultRows.add(
                ScannedEmployeeRow(
                    scannedNameText = cleanScannedName,
                    selectedEmployee = matchedEmp,
                    shiftsByDay = shiftsMap
                )
            )
        }
    }

    return resultRows
}

@Composable
fun ScanScheduleDialog(
    scannedRows: List<ScannedEmployeeRow>,
    allEmployees: List<Employee>,
    weekDates: List<LocalDate>,
    onConfirm: (List<EmployeeSchedule>) -> Unit,
    onDismiss: () -> Unit
) {
    val context = LocalContext.current
    var rowsState by remember { mutableStateOf(scannedRows) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Column {
                Text("Scan & Import Schedule", fontWeight = FontWeight.Bold)
                Text("Extracted ${rowsState.size} personnel schedule(s)", fontSize = 11.sp, color = MaterialTheme.colorScheme.primary)
            }
        },
        text = {
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(max = 400.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                itemsIndexed(rowsState) { rowIndex, row ->
                    var expandedEmpDropdown by remember { mutableStateOf(false) }

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                    ) {
                        Column(modifier = Modifier.padding(10.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "Scanned: \"${row.scannedNameText}\"",
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }

                                Box {
                                    OutlinedButton(
                                        onClick = { expandedEmpDropdown = true },
                                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp)
                                    ) {
                                        Text(
                                            text = row.selectedEmployee?.firstName?.let { "${it} ${row.selectedEmployee.lastName ?: ""}".trim() } ?: "⚠️ Assign Person...",
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = if (row.selectedEmployee != null) MaterialTheme.colorScheme.primary else Color.Red
                                        )
                                        Icon(Icons.Default.ArrowDropDown, null, modifier = Modifier.size(16.dp))
                                    }

                                    DropdownMenu(
                                        expanded = expandedEmpDropdown,
                                        onDismissRequest = { expandedEmpDropdown = false },
                                        modifier = Modifier.heightIn(max = 250.dp)
                                    ) {
                                        DropdownMenuItem(
                                            text = { Text("-- Ignore Row --", color = Color.Gray) },
                                            onClick = {
                                                rowsState = rowsState.toMutableList().apply {
                                                    this[rowIndex] = row.copy(selectedEmployee = null)
                                                }
                                                expandedEmpDropdown = false
                                            }
                                        )
                                        allEmployees.filter { it.position != "Excrew" }.sortedBy { it.firstName }.forEach { emp ->
                                            DropdownMenuItem(
                                                text = { Text("${emp.firstName} ${emp.lastName ?: ""} (${emp.position ?: "Crew"})", fontSize = 12.sp) },
                                                onClick = {
                                                    val aliasKey = row.scannedNameText.lowercase().trim()
                                                    if (aliasKey.isNotBlank()) {
                                                        context.getSharedPreferences("scan_alias_map", android.content.Context.MODE_PRIVATE)
                                                            .edit()
                                                            .putString(aliasKey, emp.employeeNo ?: emp.id)
                                                            .apply()
                                                    }
                                                    rowsState = rowsState.toMutableList().apply {
                                                        this[rowIndex] = row.copy(selectedEmployee = emp)
                                                    }
                                                    expandedEmpDropdown = false
                                                }
                                            )
                                        }
                                    }
                                }
                            }

                            Spacer(Modifier.height(6.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                val dayNames = listOf("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun")
                                (0..6).forEach { dayIdx ->
                                    val shift = row.shiftsByDay[dayIdx] ?: ""
                                    Surface(
                                        modifier = Modifier.weight(1f),
                                        color = if (shift.isNotBlank()) MaterialTheme.colorScheme.primaryContainer else Color.LightGray.copy(alpha = 0.3f),
                                        shape = RoundedCornerShape(4.dp)
                                    ) {
                                        Column(
                                            modifier = Modifier.padding(vertical = 4.dp),
                                            horizontalAlignment = Alignment.CenterHorizontally
                                        ) {
                                            Text(dayNames[dayIdx], fontSize = 7.5.sp, fontWeight = FontWeight.Bold)
                                            Text(
                                                text = if (shift.isNotBlank()) shift else "—",
                                                fontSize = 8.5.sp,
                                                fontWeight = FontWeight.ExtraBold,
                                                color = if (shift.isNotBlank()) MaterialTheme.colorScheme.onPrimaryContainer else Color.Gray
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    val finalSchedules = mutableListOf<EmployeeSchedule>()
                    rowsState.forEach { row ->
                        val targetEmp = row.selectedEmployee
                        if (targetEmp != null) {
                            val empNo = targetEmp.employeeNo ?: targetEmp.id
                            row.shiftsByDay.forEach { (dayIdx, shiftText) ->
                                if (dayIdx in weekDates.indices && shiftText.isNotBlank()) {
                                    finalSchedules.add(
                                        EmployeeSchedule(
                                            employeeId = empNo,
                                            date = weekDates[dayIdx].toString(),
                                            scheduleText = shiftText,
                                            employeeName = targetEmp.firstName
                                        )
                                    )
                                }
                            }
                        }
                    }
                    onConfirm(finalSchedules)
                }
            ) {
                Text("Import & Apply Shifts")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}
