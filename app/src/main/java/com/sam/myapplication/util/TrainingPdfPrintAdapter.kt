package com.sam.myapplication.util

import android.content.Context
import android.print.PrintAttributes
import android.print.PrintManager
import android.webkit.WebView
import android.webkit.WebViewClient
import com.sam.myapplication.data.CashierTrainingData
import com.sam.myapplication.data.Employee
import com.sam.myapplication.data.TrainingModuleDefinition
import com.sam.myapplication.data.TrainingRecord

/**
 * Template-driven PDF Print / Export system for Training Manuals.
 * Preserves each training manual's original layout, labels, columns, and styling,
 * auto-filling fields from app state and rendering tick marks (✓) or blank cells.
 */
data class ManualColumn(
    val key: String,              // "index", "description", "take1", "take2", "remarks"
    val headerText: String,
    val widthPercent: Int,
    val align: String = "center"  // "left", "center", "right"
)

data class ManualHeaderField(
    val label: String,
    val valueKey: String,         // "employeeName", "employeeId", "position", "store", "dateHired", "period", "trainerName", "trainerPos"
    val widthPercent: Int = 50
)

data class ManualTemplateDefinition(
    val moduleKey: String,
    val documentTitle: String,
    val documentSubtitle: String? = null,
    val instructionLine: String? = null,
    val headerRows: List<List<ManualHeaderField>>,
    val columns: List<ManualColumn>,
    val checkMarkSymbol: String = "✓",
    val uncheckedSymbol: String = "", // Blank cell when unchecked (never red X or status badges!)
    val showCategorySubheaders: Boolean = true,
    val showTotalsFooter: Boolean = true,
    val showSignatureBlock: Boolean = true
)

object TrainingManualTemplateRegistry {

    private val springOnionTemplate = ManualTemplateDefinition(
        moduleKey = "Spring Onion",
        documentTitle = "CHOWKING STORE OPERATIONS MANUAL",
        documentSubtitle = "VEGETABLE SANITATION & PREPARATION CHECKLIST - SPRING ONION",
        instructionLine = "INSTRUCTION: Place a check mark (✓) for each standard operating procedure step correctly executed. Leave blank if step was not performed.",
        headerRows = listOf(
            listOf(
                ManualHeaderField("Crew Name:", "employeeName"),
                ManualHeaderField("Store / Unit:", "store")
            ),
            listOf(
                ManualHeaderField("Position / Station:", "position"),
                ManualHeaderField("Training Period / Date:", "period")
            ),
            listOf(
                ManualHeaderField("Validated By:", "trainerName"),
                ManualHeaderField("Title:", "trainerPos")
            )
        ),
        columns = listOf(
            ManualColumn("index", "#", 5, "center"),
            ManualColumn("description", "Standard Operating Procedure / Task Description", 65, "left"),
            ManualColumn("take1", "1st Take", 15, "center"),
            ManualColumn("take2", "2nd Take", 15, "center")
        ),
        showCategorySubheaders = true,
        showTotalsFooter = true,
        showSignatureBlock = true
    )

    private val counterCnsTemplate = ManualTemplateDefinition(
        moduleKey = "Counter Cns",
        documentTitle = "CHOWKING COUNTER STATION MANUAL",
        documentSubtitle = "EQUIPMENT & COUNTER CLEANING, SANITIZING AND PREPARATION CHECKLIST",
        instructionLine = "INSTRUCTION: Check (✓) all cleaning, sanitizing, and setup steps completed according to standard.",
        headerRows = listOf(
            listOf(
                ManualHeaderField("Crew Member:", "employeeName"),
                ManualHeaderField("Store / Unit:", "store")
            ),
            listOf(
                ManualHeaderField("Position:", "position"),
                ManualHeaderField("Date:", "period")
            ),
            listOf(
                ManualHeaderField("Evaluator / Validator:", "trainerName"),
                ManualHeaderField("Title:", "trainerPos")
            )
        ),
        columns = listOf(
            ManualColumn("index", "#", 5, "center"),
            ManualColumn("description", "Operating Procedure Description", 60, "left"),
            ManualColumn("take1", "1st Take", 12, "center"),
            ManualColumn("take2", "2nd Take", 12, "center"),
            ManualColumn("remarks", "Remarks", 11, "left")
        ),
        showCategorySubheaders = true,
        showTotalsFooter = true,
        showSignatureBlock = true
    )

    private val receivingFundsTemplate = ManualTemplateDefinition(
        moduleKey = "Receiving Of Cash Funds",
        documentTitle = "CASHIERING MANUAL - OPENING & CLOSING PROCEDURES",
        documentSubtitle = "FUNDS ENDORSEMENT & COUNTER AREA SANITATION CHECKLIST",
        instructionLine = "INSTRUCTION: Mark (✓) for each procedure step completed.",
        headerRows = listOf(
            listOf(
                ManualHeaderField("Cashier Name:", "employeeName"),
                ManualHeaderField("Store / Unit:", "store")
            ),
            listOf(
                ManualHeaderField("Position:", "position"),
                ManualHeaderField("Date:", "period")
            ),
            listOf(
                ManualHeaderField("Supervisor / MOD:", "trainerName"),
                ManualHeaderField("Title:", "trainerPos")
            )
        ),
        columns = listOf(
            ManualColumn("index", "#", 5, "center"),
            ManualColumn("description", "Procedure Description", 65, "left"),
            ManualColumn("take1", "1st Take", 15, "center"),
            ManualColumn("take2", "2nd Take", 15, "center")
        ),
        showCategorySubheaders = true,
        showTotalsFooter = true,
        showSignatureBlock = true
    )

    fun getTemplateForModule(moduleName: String): ManualTemplateDefinition {
        val clean = moduleName.trim()
        if (clean.equals("Spring Onion", ignoreCase = true)) return springOnionTemplate
        if (clean.equals("Counter Cns", ignoreCase = true)) return counterCnsTemplate
        if (clean.equals("Receiving Of Cash Funds", ignoreCase = true) || clean.contains("Cash Funds", ignoreCase = true)) return receivingFundsTemplate

        // Generic fallback preserving original manual structure without forced banners
        val uppercaseName = clean.uppercase()
        return ManualTemplateDefinition(
            moduleKey = clean,
            documentTitle = "$uppercaseName - TRAINING MANUAL CHECKLIST",
            documentSubtitle = "Position Evaluation Checklist • Chowking SM Clark",
            instructionLine = "Instruction: Place a check mark (✓) for each standard operating procedure step performed. Leave blank if not performed.",
            headerRows = listOf(
                listOf(
                    ManualHeaderField("Trainee / Crew Name:", "employeeName"),
                    ManualHeaderField("Store / Unit:", "store")
                ),
                listOf(
                    ManualHeaderField("Position / Station:", "position"),
                    ManualHeaderField("Training Period / Date:", "period")
                ),
                listOf(
                    ManualHeaderField("Evaluator / Validator:", "trainerName"),
                    ManualHeaderField("Title / Position:", "trainerPos")
                )
            ),
            columns = listOf(
                ManualColumn("index", "#", 5, "center"),
                ManualColumn("description", "Standard Operating Procedure / Task Description", 65, "left"),
                ManualColumn("take1", "1st Take", 15, "center"),
                ManualColumn("take2", "2nd Take", 15, "center")
            ),
            showCategorySubheaders = true,
            showTotalsFooter = true,
            showSignatureBlock = true
        )
    }
}

object TrainingPdfPrinter {

    fun printFullTrainingRecord(
        context: Context,
        employee: Employee,
        allSavedRecords: List<TrainingRecord>,
        currentRecord: TrainingRecord? = null
    ) {
        val webView = WebView(context)
        val htmlContent = generateFullHtmlReport(employee, allSavedRecords, currentRecord)

        webView.webViewClient = object : WebViewClient() {
            override fun onPageFinished(view: WebView?, url: String?) {
                val printManager = context.getSystemService(Context.PRINT_SERVICE) as PrintManager
                val jobName = "TKS_Certification_${employee.firstName}_${employee.lastName}".replace(" ", "_")
                val printAdapter = webView.createPrintDocumentAdapter(jobName)
                printManager.print(jobName, printAdapter, PrintAttributes.Builder().build())
            }
        }

        webView.loadDataWithBaseURL(null, htmlContent, "text/html", "UTF-8", null)
    }

    fun generateFullHtmlReport(
        employee: Employee,
        allSavedRecords: List<TrainingRecord>,
        currentRecord: TrainingRecord? = null
    ): String {
        val recordMap = allSavedRecords.associateBy { it.moduleName }.toMutableMap()
        if (currentRecord != null) {
            recordMap[currentRecord.moduleName] = currentRecord
        }

        val modulesToPrint: List<TrainingModuleDefinition> = if (currentRecord != null) {
            val stationMods = CashierTrainingData.getModulesForStation(currentRecord.position ?: employee.position)
            val match = stationMods.find { it.title == currentRecord.moduleName }
            if (match != null) listOf(match) else listOf(
                TrainingModuleDefinition(
                    title = currentRecord.moduleName,
                    categoryName = currentRecord.moduleName,
                    items = emptyList()
                )
            )
        } else {
            CashierTrainingData.getModulesForStation(employee.position)
        }

        val primaryRecord = currentRecord ?: allSavedRecords.firstOrNull() ?: TrainingRecord(
            employeeId = employee.employeeNo ?: employee.id,
            employeeName = "${employee.firstName ?: ""} ${employee.lastName ?: ""}".trim(),
            position = employee.position ?: "Cashier",
            agency = employee.department,
            dateHired = employee.dateHired,
            moduleName = modulesToPrint.firstOrNull()?.title ?: "Training"
        )

        val sb = StringBuilder()
        sb.append("<!DOCTYPE html><html><head><meta charset='UTF-8'>")
        sb.append("<style>")
        sb.append("  @media print {")
        sb.append("    @page { margin: 12mm 15mm 12mm 15mm; size: portrait; }")
        sb.append("    body { margin: 0; padding: 0; }")
        sb.append("    .manual-page { page-break-after: always; break-after: page; page-break-inside: avoid; }")
        sb.append("  }")
        sb.append("  body { font-family: Arial, Helvetica, sans-serif; color: #000; font-size: 10pt; line-height: 1.35; margin: 15px; }")
        sb.append("  .manual-page { page-break-after: always; break-after: page; margin-bottom: 25px; }")
        sb.append("  .doc-header { text-align: center; border-bottom: 2px solid #000; padding-bottom: 8px; margin-bottom: 12px; }")
        sb.append("  .doc-header h1 { margin: 0; font-size: 15pt; font-weight: 900; text-transform: uppercase; letter-spacing: 0.5px; }")
        sb.append("  .doc-header h2 { margin: 3px 0 0 0; font-size: 10.5pt; font-weight: bold; color: #333; }")
        sb.append("  .instruction-box { font-size: 9pt; font-style: italic; border: 1px solid #000; padding: 6px 10px; background-color: #fafafa; margin-bottom: 12px; }")
        sb.append("  .header-table { width: 100%; border-collapse: collapse; margin-bottom: 14px; }")
        sb.append("  .header-table td { border: 1px solid #000; padding: 5px 8px; font-size: 9.5pt; vertical-align: middle; }")
        sb.append("  .header-label { font-weight: bold; background-color: #f2f2f2; width: 22%; }")
        sb.append("  .header-val { font-weight: normal; width: 28%; }")
        sb.append("  .checklist-table { width: 100%; border-collapse: collapse; margin-top: 6px; margin-bottom: 14px; table-layout: fixed; }")
        sb.append("  .checklist-table th { border: 1px solid #000; padding: 6px 6px; font-size: 9pt; font-weight: bold; background-color: #f2f2f2; text-align: center; }")
        sb.append("  .checklist-table td { border: 1px solid #000; padding: 5px 6px; font-size: 9pt; word-wrap: break-word; overflow-wrap: break-word; vertical-align: top; }")
        sb.append("  .cat-row { background-color: #f8f8f8; font-weight: bold; font-size: 9.5pt; padding: 6px; text-transform: uppercase; border: 1px solid #000; }")
        sb.append("  .chk-cell { text-align: center; font-size: 11pt; font-weight: bold; }")
        sb.append("  .totals-row { font-weight: bold; background-color: #fafafa; font-size: 9pt; }")
        sb.append("  .sig-table { width: 100%; border-collapse: collapse; margin-top: 25px; page-break-inside: avoid; }")
        sb.append("  .sig-table td { width: 50%; text-align: center; vertical-align: bottom; height: 50px; font-size: 9pt; }")
        sb.append("  .sig-line { border-top: 1px solid #000; width: 85%; margin: 0 auto; padding-top: 4px; font-weight: bold; }")
        sb.append("</style></head><body>")

        modulesToPrint.forEach { mod ->
            val template = TrainingManualTemplateRegistry.getTemplateForModule(mod.title)
            val rec = recordMap[mod.title]

            val take1Set = rec?.checkedItemsTake1?.split(",")?.mapNotNull { it.trim().toIntOrNull() }?.toSet() ?: emptySet()
            val take2Set = rec?.checkedItemsTake2?.split(",")?.mapNotNull { it.trim().toIntOrNull() }?.toSet() ?: emptySet()

            sb.append("<div class='manual-page'>")

            // 1. Document Title & Subtitle Header
            sb.append("<div class='doc-header'>")
            sb.append("<h1>").append(template.documentTitle).append("</h1>")
            if (!template.documentSubtitle.isNullOrBlank()) {
                sb.append("<h2>").append(template.documentSubtitle).append("</h2>")
            }
            sb.append("</div>")

            // 2. Header Info Table (auto-filled from app state)
            sb.append("<table class='header-table'>")
            template.headerRows.forEach { rowFields ->
                sb.append("<tr>")
                rowFields.forEach { field ->
                    val value = resolveHeaderValue(field.valueKey, employee, primaryRecord, rec)
                    sb.append("<td class='header-label'>").append(field.label).append("</td>")
                    sb.append("<td class='header-val'>").append(value).append("</td>")
                }
                sb.append("</tr>")
            }
            sb.append("</table>")

            // 3. Instruction Line (if present)
            if (!template.instructionLine.isNullOrBlank()) {
                sb.append("<div class='instruction-box'>").append(template.instructionLine).append("</div>")
            }

            // 4. Checklist Table (exact columns, widths, and ticks)
            sb.append("<table class='checklist-table'>")
            sb.append("<thead><tr>")
            template.columns.forEach { col ->
                sb.append("<th style='width: ").append(col.widthPercent).append("%; text-align: ").append(col.align).append(";'>")
                    .append(col.headerText).append("</th>")
            }
            sb.append("</tr></thead><tbody>")

            var lastCategory = ""
            mod.items.forEachIndexed { itemIdx, item ->
                if (template.showCategorySubheaders && item.category.isNotBlank() && item.category != lastCategory) {
                    lastCategory = item.category
                    sb.append("<tr>")
                    sb.append("<td colspan='").append(template.columns.size).append("' class='cat-row'>")
                        .append(lastCategory).append("</td>")
                    sb.append("</tr>")
                }

                val isChecked1 = take1Set.contains(itemIdx)
                val isChecked2 = take2Set.contains(itemIdx)

                val tick1 = if (rec != null && isChecked1) template.checkMarkSymbol else template.uncheckedSymbol
                val tick2 = if (rec != null && rec.dateTake2 != null && isChecked2) template.checkMarkSymbol else template.uncheckedSymbol

                sb.append("<tr>")
                template.columns.forEach { col ->
                    val style = "text-align: ${col.align};"
                    when (col.key) {
                        "index" -> sb.append("<td style='").append(style).append("'>").append(itemIdx + 1).append("</td>")
                        "description" -> sb.append("<td style='").append(style).append("'>").append(item.description).append("</td>")
                        "take1" -> sb.append("<td class='chk-cell' style='").append(style).append("'>").append(tick1).append("</td>")
                        "take2" -> sb.append("<td class='chk-cell' style='").append(style).append("'>").append(tick2).append("</td>")
                        "remarks" -> {
                            val rem = if (take1Set.contains(itemIdx)) (rec?.remarksTake1 ?: "") else ""
                            sb.append("<td style='").append(style).append("'>").append(rem).append("</td>")
                        }
                        else -> sb.append("<td style='").append(style).append("'></td>")
                    }
                }
                sb.append("</tr>")
            }

            // Totals / Footer row
            if (template.showTotalsFooter && mod.items.isNotEmpty()) {
                val score1 = rec?.scoreTake1 ?: 0
                val total = mod.items.size
                sb.append("<tr class='totals-row'>")
                sb.append("<td colspan='2' style='text-align: right; padding-right: 10px;'>TOTAL SCORE:</td>")
                sb.append("<td style='text-align: center;'>").append(if (rec != null) "$score1 / $total" else "").append("</td>")
                if (template.columns.any { it.key == "take2" }) {
                    val score2 = rec?.scoreTake2 ?: 0
                    val hasTake2 = rec?.dateTake2 != null || rec?.checkedItemsTake2?.isNotBlank() == true
                    sb.append("<td style='text-align: center;'>").append(if (hasTake2) "$score2 / $total" else "").append("</td>")
                }
                if (template.columns.any { it.key == "remarks" }) {
                    sb.append("<td></td>")
                }
                sb.append("</tr>")
            }

            sb.append("</tbody></table>")

            // 5. Signature Section (if present)
            if (template.showSignatureBlock) {
                val trainee = primaryRecord.employeeName ?: "${employee.firstName ?: ""} ${employee.lastName ?: ""}".trim()
                val validator = primaryRecord.trainerName ?: "Validator / Trainer"
                val dateStr = rec?.dateTake1 ?: primaryRecord.trainingStartDate ?: ""

                sb.append("<table class='sig-table'>")
                sb.append("<tr>")
                sb.append("<td><div class='sig-line'>Trainee Signature over Printed Name<br><span style='font-weight: normal;'>").append(trainee).append("<br>Date: ").append(dateStr).append("</span></div></td>")
                sb.append("<td><div class='sig-line'>Validator / Evaluator Signature over Printed Name<br><span style='font-weight: normal;'>").append(validator).append("<br>Title: ").append(primaryRecord.trainerPosition ?: "Team Leader").append("</span></div></td>")
                sb.append("</tr>")
                sb.append("</table>")
            }

            sb.append("</div>") // End manual page
        }

        sb.append("</body></html>")
        return sb.toString()
    }

    private fun resolveHeaderValue(
        key: String,
        employee: Employee,
        primaryRecord: TrainingRecord,
        rec: TrainingRecord?
    ): String {
        return when (key) {
            "employeeName" -> rec?.employeeName ?: primaryRecord.employeeName ?: "${employee.firstName ?: ""} ${employee.lastName ?: ""}".trim()
            "employeeId" -> employee.employeeNo ?: employee.id
            "position" -> primaryRecord.position ?: employee.position ?: "Cashier"
            "store" -> "Chowking SM Clark"
            "dateHired" -> employee.dateHired ?: "N/A"
            "period" -> {
                val start = primaryRecord.trainingStartDate
                val end = primaryRecord.trainingEndDate
                if (!start.isNullOrBlank() && !end.isNullOrBlank()) "$start to $end"
                else rec?.dateTake1 ?: start ?: "N/A"
            }
            "trainerName" -> rec?.trainerName ?: primaryRecord.trainerName ?: "Validator / Trainer"
            "trainerPos" -> rec?.trainerPosition ?: primaryRecord.trainerPosition ?: "Team Leader"
            else -> ""
        }
    }
}
