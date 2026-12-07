package com.sam.myapplication.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sam.myapplication.data.*
import com.sam.myapplication.util.TrainingPdfPrinter
import java.time.LocalDate
import java.time.Instant
import java.time.ZoneId
import java.time.ZoneOffset

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TrainingCertificationDialog(
    employee: Employee,
    viewModel: AttendanceViewModel,
    targetStation: String? = null,
    onDismiss: () -> Unit
) {
    val context = LocalContext.current
    val allEmployees by viewModel.allEmployees.collectAsState(initial = emptyList())
    val trainingRecords by viewModel.getTrainingRecordsForEmployee(employee.employeeNo ?: employee.id).collectAsState(initial = emptyList())

    val activeStation = targetStation ?: employee.position ?: "Cashier"
    val stationModules = remember(activeStation) { CashierTrainingData.getModulesForStation(activeStation) }

    var selectedModuleIndex by remember { mutableIntStateOf(0) }
    val currentModule = stationModules[selectedModuleIndex.coerceIn(0, stationModules.lastIndex)]

    var trainerName by remember { mutableStateOf("") }
    var trainerPos by remember { mutableStateOf("Trainer / MOD") }
    var trainerDropdownExpanded by remember { mutableStateOf(false) }

    val eligibleTrainers = remember(allEmployees) {
        val trainerKeywords = listOf("team leader", "tl", "so", "manager", "assistant manager", "supervisor", "mod", "administrator")
        val filtered = allEmployees.filter { emp ->
            val pos = (emp.position ?: "").lowercase()
            trainerKeywords.any { pos.contains(it) }
        }.sortedBy { it.firstName }

        if (filtered.isNotEmpty()) filtered else allEmployees.filter { (it.position ?: "").lowercase() != "excrew" }
    }
    var startDate by remember { mutableStateOf(LocalDate.now().toString()) }
    var endDate by remember { mutableStateOf(LocalDate.now().toString()) }
    var dateTake1 by remember { mutableStateOf(LocalDate.now().toString()) }
    var dateTake2 by remember { mutableStateOf(LocalDate.now().toString()) }
    var activeDatePickerTarget by remember { mutableStateOf<String?>(null) } // "start", "end", "take1", "take2"

    var checkedItems1stTake by remember { mutableStateOf(setOf<Int>()) }
    var remarks1stTake by remember { mutableStateOf("") }

    var checkedItems2ndTake by remember { mutableStateOf(setOf<Int>()) }
    var remarks2ndTake by remember { mutableStateOf("") }
    var showTake2 by remember { mutableStateOf(false) }

    val totalItems = currentModule.items.size
    val score1 = checkedItems1stTake.size
    val percentage1 = if (totalItems > 0) (score1 * 100) / totalItems else 0

    val score2 = checkedItems2ndTake.size
    val percentage2 = if (totalItems > 0) (score2 * 100) / totalItems else 0

    val isCertified = percentage1 >= currentModule.passingThresholdPercent || (showTake2 && percentage2 >= currentModule.passingThresholdPercent)

    // Load/Reset checklist when switching module tab or when records update
    LaunchedEffect(selectedModuleIndex, trainingRecords) {
        val existing = trainingRecords.firstOrNull { it.moduleName == currentModule.title }
        if (existing != null) {
            checkedItems1stTake = existing.checkedItemsTake1.split(",").mapNotNull { it.trim().toIntOrNull() }.toSet()
            remarks1stTake = existing.remarksTake1 ?: ""
            dateTake1 = existing.dateTake1 ?: LocalDate.now().toString()
            checkedItems2ndTake = existing.checkedItemsTake2.split(",").mapNotNull { it.trim().toIntOrNull() }.toSet()
            remarks2ndTake = existing.remarksTake2 ?: ""
            dateTake2 = existing.dateTake2 ?: LocalDate.now().toString()
            showTake2 = existing.dateTake2 != null || existing.checkedItemsTake2.isNotBlank()
            trainerName = existing.trainerName ?: ""
            trainerPos = existing.trainerPosition ?: "Trainer / MOD"
            if (!existing.trainingStartDate.isNullOrBlank()) startDate = existing.trainingStartDate
            if (!existing.trainingEndDate.isNullOrBlank()) endDate = existing.trainingEndDate
        } else {
            checkedItems1stTake = emptySet()
            remarks1stTake = ""
            dateTake1 = LocalDate.now().toString()
            checkedItems2ndTake = emptySet()
            remarks2ndTake = ""
            dateTake2 = LocalDate.now().toString()
            showTake2 = false
        }
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Column(modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.School, contentDescription = null, tint = Color(0xFFCC0000), modifier = Modifier.size(24.dp))
                        Spacer(Modifier.width(8.dp))
                        Text("Crew Training & Certification (TKS)", fontWeight = FontWeight.Black, fontSize = 16.sp, color = Color(0xFFCC0000))
                    }
                    IconButton(onClick = onDismiss) { Icon(Icons.Default.Close, null) }
                }
                Spacer(Modifier.height(4.dp))
                // Trainee Header Info Box
                Card(
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(8.dp)) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("Trainee: ${employee.firstName ?: ""} ${employee.lastName ?: ""}", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                            Text("ID: #${employee.employeeNo ?: employee.id}", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = MaterialTheme.colorScheme.primary)
                        }
                        Spacer(Modifier.height(2.dp))
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("Position: ${employee.position ?: "Cashier"}", fontSize = 10.5.sp)
                            Text("Hired: ${employee.dateHired ?: "N/A"}", fontSize = 10.5.sp)
                        }
                        Spacer(Modifier.height(4.dp))
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                            Text("Period:", fontSize = 10.sp, fontWeight = FontWeight.Bold)
                            AssistChip(
                                onClick = { activeDatePickerTarget = "start" },
                                label = { Text("Start: $startDate", fontSize = 9.5.sp, fontWeight = FontWeight.Bold) },
                                leadingIcon = { Icon(Icons.Default.CalendarToday, null, modifier = Modifier.size(12.dp)) },
                                modifier = Modifier.height(26.dp)
                            )
                            AssistChip(
                                onClick = { activeDatePickerTarget = "end" },
                                label = { Text("End: $endDate", fontSize = 9.5.sp, fontWeight = FontWeight.Bold) },
                                leadingIcon = { Icon(Icons.Default.CalendarToday, null, modifier = Modifier.size(12.dp)) },
                                modifier = Modifier.height(26.dp)
                            )
                        }
                    }
                }
            }
        },
        text = {
            Column(modifier = Modifier.fillMaxWidth().heightIn(max = 500.dp)) {
                // Module Tabs
                ScrollableTabRow(
                    selectedTabIndex = selectedModuleIndex,
                    edgePadding = 0.dp,
                    modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)
                ) {
                    stationModules.forEachIndexed { idx, mod ->
                        val isDone = trainingRecords.any { it.moduleName == mod.title && (it.percentageTake1 >= mod.passingThresholdPercent || it.percentageTake2 >= mod.passingThresholdPercent) }
                        Tab(
                            selected = selectedModuleIndex == idx,
                            onClick = { selectedModuleIndex = idx },
                            text = {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    if (isDone) {
                                        Icon(Icons.Default.CheckCircle, null, tint = Color(0xFF16A34A), modifier = Modifier.size(14.dp))
                                        Spacer(Modifier.width(4.dp))
                                    }
                                    Text(mod.title, fontSize = 11.sp, fontWeight = if (selectedModuleIndex == idx) FontWeight.Bold else FontWeight.Normal)
                                }
                            }
                        )
                    }
                }

                // Main Evaluation Sheet
                Column(modifier = Modifier.fillMaxWidth().weight(1f).verticalScroll(rememberScrollState())) {
                    // Trainer Details Selection Input
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Box(modifier = Modifier.weight(1.2f)) {
                            OutlinedTextField(
                                value = trainerName,
                                onValueChange = {
                                    trainerName = it
                                    trainerDropdownExpanded = true
                                },
                                label = { Text("Trainer (TL / SO / Manager)", fontSize = 10.sp) },
                                modifier = Modifier.fillMaxWidth().height(52.dp),
                                singleLine = true,
                                trailingIcon = {
                                    IconButton(onClick = { trainerDropdownExpanded = !trainerDropdownExpanded }) {
                                        Icon(Icons.Default.ArrowDropDown, contentDescription = "Select Trainer")
                                    }
                                },
                                textStyle = MaterialTheme.typography.bodySmall
                            )

                            DropdownMenu(
                                expanded = trainerDropdownExpanded,
                                onDismissRequest = { trainerDropdownExpanded = false },
                                modifier = Modifier.fillMaxWidth(0.9f)
                            ) {
                                if (eligibleTrainers.isEmpty()) {
                                    DropdownMenuItem(
                                        text = { Text("No Team Leader, SO, or Manager found", fontSize = 11.sp, color = Color.Gray) },
                                        onClick = { trainerDropdownExpanded = false }
                                    )
                                } else {
                                    eligibleTrainers.forEach { trainer ->
                                        val fullName = "${trainer.firstName ?: ""} ${trainer.lastName ?: ""}".trim()
                                        val pos = trainer.position ?: "Trainer"
                                        DropdownMenuItem(
                                            text = {
                                                Column {
                                                    Text(fullName, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                                                    Text(pos, fontSize = 10.sp, color = MaterialTheme.colorScheme.primary)
                                                }
                                            },
                                            onClick = {
                                                trainerName = fullName
                                                trainerPos = pos
                                                trainerDropdownExpanded = false
                                            }
                                        )
                                    }
                                }
                            }
                        }

                        OutlinedTextField(
                            value = trainerPos,
                            onValueChange = { trainerPos = it },
                            label = { Text("Trainer Position", fontSize = 10.sp) },
                            modifier = Modifier.weight(0.8f).height(52.dp),
                            singleLine = true,
                            textStyle = MaterialTheme.typography.bodySmall
                        )
                    }

                    Spacer(Modifier.height(8.dp))

                    // Live Score Bar & Section Date Selector
                    Card(
                        colors = CardDefaults.cardColors(containerColor = if (isCertified) Color(0xFFDCFCE7) else Color(0xFFFFF3E0)),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(10.dp).fillMaxWidth()) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column {
                                    Text("Module: ${currentModule.title}", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                                    Text("Passing Requirement: ${currentModule.passingThresholdPercent}%", fontSize = 10.sp, color = Color.Gray)
                                }
                                Column(horizontalAlignment = Alignment.End) {
                                    val currentPct = if (showTake2) percentage2 else percentage1
                                    val currentScore = if (showTake2) score2 else score1
                                    Text("Score: $currentScore / $totalItems ($currentPct%)", fontWeight = FontWeight.Black, fontSize = 13.sp, color = if (currentPct >= currentModule.passingThresholdPercent) Color(0xFF15803D) else Color(0xFFB91C1C))
                                    Surface(
                                        color = if (currentPct >= currentModule.passingThresholdPercent) Color(0xFF16A34A) else Color(0xFFDC2626),
                                        shape = RoundedCornerShape(4.dp)
                                    ) {
                                        Text(
                                            if (currentPct >= currentModule.passingThresholdPercent) "PASSED" else "NEEDS EVALUATION",
                                            color = Color.White,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 9.sp,
                                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                        )
                                    }
                                }
                            }

                            Spacer(Modifier.height(6.dp))

                            // Section Evaluation Date Pickers
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text("Section Date:", fontSize = 10.sp, fontWeight = FontWeight.Bold)
                                AssistChip(
                                    onClick = { activeDatePickerTarget = "take1" },
                                    label = { Text("1st Take Date: $dateTake1", fontSize = 9.5.sp, fontWeight = FontWeight.Bold) },
                                    leadingIcon = { Icon(Icons.Default.Event, null, modifier = Modifier.size(12.dp), tint = MaterialTheme.colorScheme.primary) },
                                    modifier = Modifier.height(26.dp)
                                )
                                if (showTake2) {
                                    AssistChip(
                                        onClick = { activeDatePickerTarget = "take2" },
                                        label = { Text("2nd Take Date: $dateTake2", fontSize = 9.5.sp, fontWeight = FontWeight.Bold) },
                                        leadingIcon = { Icon(Icons.Default.Event, null, modifier = Modifier.size(12.dp), tint = MaterialTheme.colorScheme.tertiary) },
                                        modifier = Modifier.height(26.dp)
                                    )
                                }
                            }
                        }
                    }

                    Spacer(Modifier.height(8.dp))

                    // Quick Selection Actions
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(bottom = 4.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            AssistChip(
                                onClick = { checkedItems1stTake = (0 until totalItems).toSet() },
                                label = { Text("Check All (100%)", fontSize = 9.5.sp, fontWeight = FontWeight.Bold) },
                                leadingIcon = { Icon(Icons.Default.DoneAll, null, modifier = Modifier.size(14.dp), tint = Color(0xFF16A34A)) },
                                modifier = Modifier.height(28.dp)
                            )
                            AssistChip(
                                onClick = { checkedItems1stTake = emptySet() },
                                label = { Text("Clear All", fontSize = 9.5.sp) },
                                modifier = Modifier.height(28.dp)
                            )
                        }
                        if (showTake2) {
                            AssistChip(
                                onClick = { checkedItems2ndTake = (0 until totalItems).toSet() },
                                label = { Text("Check All (2nd)", fontSize = 9.5.sp, fontWeight = FontWeight.Bold) },
                                modifier = Modifier.height(28.dp)
                            )
                        }
                    }

                    // Checklist Header
                    Row(
                        modifier = Modifier.fillMaxWidth().background(Color(0xFFE2E8F0)).padding(vertical = 6.dp, horizontal = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("#", modifier = Modifier.width(24.dp), fontWeight = FontWeight.Bold, fontSize = 10.sp)
                        Text("Task Description", modifier = Modifier.weight(1f), fontWeight = FontWeight.Bold, fontSize = 10.sp)
                        Text("1st Take", modifier = Modifier.width(60.dp), fontWeight = FontWeight.Bold, fontSize = 10.sp, textAlign = TextAlign.Center)
                        if (showTake2) {
                            Text("2nd Take", modifier = Modifier.width(60.dp), fontWeight = FontWeight.Bold, fontSize = 10.sp, textAlign = TextAlign.Center)
                        }
                    }

                    // Checklist Items
                    currentModule.items.forEachIndexed { idx, item ->
                        val isChecked1 = checkedItems1stTake.contains(idx)
                        val isChecked2 = checkedItems2ndTake.contains(idx)

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .border(0.5.dp, Color.LightGray)
                                .padding(vertical = 4.dp, horizontal = 8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text("${idx + 1}", modifier = Modifier.width(24.dp), fontSize = 10.sp, fontWeight = FontWeight.Bold)
                            Column(modifier = Modifier.weight(1f)) {
                                Text(item.category, fontWeight = FontWeight.Bold, fontSize = 9.5.sp, color = MaterialTheme.colorScheme.primary)
                                Text(item.description, fontSize = 10.sp, lineHeight = 12.sp)
                            }
                            Checkbox(
                                checked = isChecked1,
                                onCheckedChange = {
                                    checkedItems1stTake = if (it) checkedItems1stTake + idx else checkedItems1stTake - idx
                                },
                                modifier = Modifier.width(60.dp)
                            )
                            if (showTake2) {
                                Checkbox(
                                    checked = isChecked2,
                                    onCheckedChange = {
                                        checkedItems2ndTake = if (it) checkedItems2ndTake + idx else checkedItems2ndTake - idx
                                    },
                                    modifier = Modifier.width(60.dp)
                                )
                            }
                        }
                    }

                    Spacer(Modifier.height(8.dp))

                    if (!showTake2) {
                        TextButton(onClick = { showTake2 = true }) {
                            Icon(Icons.Default.Add, null, modifier = Modifier.size(16.dp))
                            Spacer(Modifier.width(4.dp))
                            Text("Enable 2nd Take / Re-evaluation Row", fontSize = 11.sp)
                        }
                    }
                }
            }
        },
        confirmButton = {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                // Print PDF Outcome Button
                OutlinedButton(
                    onClick = {
                        val recordToPrint = TrainingRecord(
                            employeeId = employee.employeeNo ?: employee.id,
                            employeeName = "${employee.firstName ?: ""} ${employee.lastName ?: ""}".trim(),
                            position = activeStation,
                            agency = employee.department,
                            dateHired = employee.dateHired,
                            trainingStartDate = startDate,
                            trainingEndDate = endDate,
                            trainerName = trainerName.ifBlank { "Validator / Trainer" },
                            trainerPosition = trainerPos,
                            moduleName = currentModule.title,
                            checkedItemsTake1 = checkedItems1stTake.joinToString(","),
                            scoreTake1 = score1,
                            totalItems = totalItems,
                            percentageTake1 = percentage1,
                            dateTake1 = dateTake1,
                            remarksTake1 = remarks1stTake.ifBlank { if (percentage1 >= currentModule.passingThresholdPercent) "PASSED" else "FAILED" },
                            checkedItemsTake2 = checkedItems2ndTake.joinToString(","),
                            scoreTake2 = score2,
                            percentageTake2 = percentage2,
                            dateTake2 = if (showTake2) dateTake2 else null,
                            remarksTake2 = if (showTake2) remarks2ndTake.ifBlank { if (percentage2 >= currentModule.passingThresholdPercent) "PASSED" else "FAILED" } else null,
                            isCertified = isCertified
                        )
                        TrainingPdfPrinter.printFullTrainingRecord(context, employee, trainingRecords, recordToPrint)
                    }
                ) {
                    Icon(Icons.Default.Print, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text("Print PDF Outcome", fontSize = 11.sp)
                }

                // Save Record Button
                Button(
                    onClick = {
                        val newRecord = TrainingRecord(
                            employeeId = employee.employeeNo ?: employee.id,
                            employeeName = "${employee.firstName ?: ""} ${employee.lastName ?: ""}".trim(),
                            position = activeStation,
                            agency = employee.department,
                            dateHired = employee.dateHired,
                            trainingStartDate = startDate,
                            trainingEndDate = endDate,
                            trainerName = trainerName.ifBlank { "Validator / Trainer" },
                            trainerPosition = trainerPos,
                            moduleName = currentModule.title,
                            checkedItemsTake1 = checkedItems1stTake.joinToString(","),
                            scoreTake1 = score1,
                            totalItems = totalItems,
                            percentageTake1 = percentage1,
                            dateTake1 = dateTake1,
                            remarksTake1 = remarks1stTake.ifBlank { if (percentage1 >= currentModule.passingThresholdPercent) "PASSED" else "FAILED" },
                            checkedItemsTake2 = checkedItems2ndTake.joinToString(","),
                            scoreTake2 = score2,
                            percentageTake2 = percentage2,
                            dateTake2 = if (showTake2) dateTake2 else null,
                            remarksTake2 = if (showTake2) remarks2ndTake.ifBlank { if (percentage2 >= currentModule.passingThresholdPercent) "PASSED" else "FAILED" } else null,
                            isCertified = isCertified
                        )
                        viewModel.saveTrainingRecord(newRecord)
                        onDismiss()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFCC0000))
                ) {
                    Icon(Icons.Default.Save, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text("Save Evaluation", fontSize = 11.sp)
                }
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Close") }
        }
    )

    // Interactive Date Picker Dialog
    if (activeDatePickerTarget != null) {
        val targetDateStr = when (activeDatePickerTarget) {
            "start" -> startDate
            "end" -> endDate
            "take1" -> dateTake1
            "take2" -> dateTake2
            else -> LocalDate.now().toString()
        }
        val initialMillis = try {
            LocalDate.parse(targetDateStr).atStartOfDay(ZoneOffset.UTC).toInstant().toEpochMilli()
        } catch (_: Exception) {
            System.currentTimeMillis()
        }

        val datePickerState = rememberDatePickerState(
            initialSelectedDateMillis = initialMillis
        )

        DatePickerDialog(
            onDismissRequest = { activeDatePickerTarget = null },
            confirmButton = {
                TextButton(
                    onClick = {
                        datePickerState.selectedDateMillis?.let { millis ->
                            val selected = Instant.ofEpochMilli(millis).atZone(ZoneId.of("UTC")).toLocalDate().toString()
                            when (activeDatePickerTarget) {
                                "start" -> startDate = selected
                                "end" -> endDate = selected
                                "take1" -> dateTake1 = selected
                                "take2" -> dateTake2 = selected
                            }
                        }
                        activeDatePickerTarget = null
                    }
                ) { Text("OK") }
            },
            dismissButton = {
                TextButton(onClick = { activeDatePickerTarget = null }) { Text("Cancel") }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }
}
