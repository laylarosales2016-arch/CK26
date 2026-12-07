package com.sam.myapplication.util

import android.content.Context
import android.print.PrintAttributes
import android.print.PrintManager
import android.webkit.WebView
import android.webkit.WebViewClient
import com.sam.myapplication.data.CashierTrainingData
import com.sam.myapplication.data.Employee
import com.sam.myapplication.data.TrainingRecord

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
        // Merge saved records with current in-progress record if any
        val recordMap = allSavedRecords.associateBy { it.moduleName }.toMutableMap()
        if (currentRecord != null) {
            recordMap[currentRecord.moduleName] = currentRecord
        }

        val primaryRecord = currentRecord ?: allSavedRecords.firstOrNull() ?: TrainingRecord(
            employeeId = employee.employeeNo ?: employee.id,
            employeeName = "${employee.firstName ?: ""} ${employee.lastName ?: ""}".trim(),
            position = employee.position ?: "Cashier",
            agency = employee.department,
            dateHired = employee.dateHired,
            moduleName = CashierTrainingData.getModulesForStation(employee.position).first().title
        )

        val stationModules = CashierTrainingData.getModulesForStation(primaryRecord.position ?: employee.position)
        val totalModules = stationModules.size
        val sb = StringBuilder()
        sb.append("<!DOCTYPE html><html><head><meta charset='UTF-8'>")
        sb.append("<style>")
        sb.append("  @media print { .page { page-break-after: always; break-after: page; } }")
        sb.append("  body { font-family: Arial, sans-serif; margin: 15px; color: #111; font-size: 10pt; }")
        sb.append("  .page { page-break-after: always; break-after: page; margin-bottom: 25px; }")
        sb.append("  .header { text-align: center; border-bottom: 2px solid #CC0000; padding-bottom: 6px; margin-bottom: 12px; }")
        sb.append("  .header h1 { margin: 0; color: #CC0000; font-size: 16pt; font-weight: 900; text-transform: uppercase; }")
        sb.append("  .header h2 { margin: 3px 0 0 0; font-size: 11pt; color: #444; font-weight: bold; }")
        sb.append("  .info-box { width: 100%; border-collapse: collapse; margin-bottom: 14px; }")
        sb.append("  .info-box td { border: 1px solid #ccc; padding: 5px 8px; font-size: 9.5pt; }")
        sb.append("  .info-label { font-weight: bold; background-color: #f5f5f5; width: 22%; color: #333; }")
        sb.append("  .info-val { width: 28%; font-weight: 600; color: #000; }")
        sb.append("  .summary-table { width: 100%; border-collapse: collapse; margin-bottom: 16px; }")
        sb.append("  .summary-table th, .summary-table td { border: 1px solid #000; padding: 5px; text-align: center; font-size: 9pt; }")
        sb.append("  .summary-table th { background-color: #F7D674; font-weight: 900; }")
        sb.append("  .status-badge { display: inline-block; padding: 3px 8px; border-radius: 3px; font-weight: 900; font-size: 9.5pt; }")
        sb.append("  .status-passed { background-color: #DCFCE7; color: #15803D; border: 1px solid #86EFAC; }")
        sb.append("  .status-failed { background-color: #FEE2E2; color: #B91C1C; border: 1px solid #FCA5A5; }")
        sb.append("  .status-pending { background-color: #FEF3C7; color: #D97706; border: 1px solid #FDE68A; }")
        sb.append("  .checklist-table { width: 100%; border-collapse: collapse; margin-top: 8px; }")
        sb.append("  .checklist-table th, .checklist-table td { border: 1px solid #666; padding: 4px 6px; font-size: 8.5pt; }")
        sb.append("  .checklist-table th { background-color: #e2e8f0; font-weight: bold; text-align: left; }")
        sb.append("  .chk-center { text-align: center; font-weight: bold; font-size: 10pt; }")
        sb.append("  .chk-pass { color: #16A34A; }")
        sb.append("  .chk-fail { color: #DC2626; }")
        sb.append("  .sig-section { margin-top: 24px; width: 100%; display: flex; justify-content: space-between; }")
        sb.append("  .sig-box { width: 45%; text-align: center; border-top: 1px solid #000; padding-top: 4px; font-size: 8.5pt; font-weight: bold; }")
        sb.append("</style></head><body>")

        // PAGE 1: COVER & CERTIFICATION SUMMARY RESULT
        sb.append("<div class='page'>")
        sb.append("<div class='header'>")
        sb.append("<h1>Crew Development Program (TKS)</h1>")
        sb.append("<h2>Complete Position Certification Manual Outcome</h2>")
        sb.append("</div>")

        // Info Table
        sb.append("<table class='info-box'>")
        sb.append("<tr>")
        sb.append("<td class='info-label'>Trainee Name:</td><td class='info-val'>").append(primaryRecord.employeeName ?: "${employee.firstName ?: ""} ${employee.lastName ?: ""}").append("</td>")
        sb.append("<td class='info-label'>Employee ID:</td><td class='info-val'>").append(employee.employeeNo ?: employee.id).append("</td>")
        sb.append("</tr><tr>")
        sb.append("<td class='info-label'>Position:</td><td class='info-val'>").append(employee.position ?: "Cashier").append("</td>")
        sb.append("<td class='info-label'>Department/Agency:</td><td class='info-val'>").append(employee.department ?: "Direct").append("</td>")
        sb.append("</tr><tr>")
        sb.append("<td class='info-label'>Date Hired:</td><td class='info-val'>").append(employee.dateHired ?: "N/A").append("</td>")
        sb.append("<td class='info-label'>Training Period:</td><td class='info-val'>").append(primaryRecord.trainingStartDate ?: "N/A").append(" to ").append(primaryRecord.trainingEndDate ?: "N/A").append("</td>")
        sb.append("</tr><tr>")
        sb.append("<td class='info-label'>Trainer in Charge:</td><td class='info-val'>").append(primaryRecord.trainerName ?: "N/A").append("</td>")
        sb.append("<td class='info-label'>Trainer Position:</td><td class='info-val'>").append(primaryRecord.trainerPosition ?: "MOD / Trainer").append("</td>")
        sb.append("</tr>")
        sb.append("</table>")

        // Overall Certification Matrix Table
        sb.append("<h3 style='margin: 10px 0 6px 0; color: #CC0000; text-transform: uppercase;'>CERTIFICATION SUMMARY MATRIX</h3>")
        sb.append("<table class='summary-table'>")
        sb.append("<tr>")
        sb.append("<th style='width: 28%;'>Module / Station</th>")
        sb.append("<th>1st Take Date</th><th>1st Take Score</th><th>1st Take Remarks</th>")
        sb.append("<th>2nd Take Date</th><th>2nd Take Score</th><th>2nd Take Remarks</th>")
        sb.append("<th>Final Status</th>")
        sb.append("</tr>")

        stationModules.forEach { mod ->
            val rec = recordMap[mod.title]
            val hasRecord = rec != null
            val isPass = rec != null && (rec.isCertified || rec.percentageTake1 >= mod.passingThresholdPercent || rec.percentageTake2 >= mod.passingThresholdPercent)

            val date1 = rec?.dateTake1 ?: "-"
            val score1Text = if (hasRecord) "${rec!!.scoreTake1} / ${rec.totalItems} (${rec.percentageTake1}%)" else "-"
            val rem1 = rec?.remarksTake1?.takeIf { it.isNotBlank() } ?: (if (hasRecord && rec!!.percentageTake1 >= mod.passingThresholdPercent) "PASSED" else if (hasRecord) "FAILED" else "-")

            val date2 = rec?.dateTake2 ?: "-"
            val score2Text = if (hasRecord && (rec!!.scoreTake2 > 0 || !rec.dateTake2.isNullOrBlank())) "${rec.scoreTake2} / ${rec.totalItems} (${rec.percentageTake2}%)" else "-"
            val rem2 = rec?.remarksTake2?.takeIf { it.isNotBlank() } ?: (if (hasRecord && rec!!.dateTake2 != null && rec.percentageTake2 >= mod.passingThresholdPercent) "PASSED" else if (hasRecord && rec!!.dateTake2 != null) "FAILED" else "-")

            val statusClass = if (isPass) "status-passed" else if (hasRecord) "status-failed" else "status-pending"
            val statusText = if (isPass) "PASSED" else if (hasRecord) "FAILED" else "PENDING"

            sb.append("<tr>")
            sb.append("<td style='font-weight: bold; text-align: left; padding-left: 6px;'>").append(mod.title).append("</td>")
            sb.append("<td>").append(date1).append("</td>")
            sb.append("<td style='font-weight: bold;'>").append(score1Text).append("</td>")
            sb.append("<td>").append(rem1).append("</td>")
            sb.append("<td>").append(date2).append("</td>")
            sb.append("<td>").append(score2Text).append("</td>")
            sb.append("<td>").append(rem2).append("</td>")
            sb.append("<td><span class='status-badge ").append(statusClass).append("'>").append(statusText).append("</span></td>")
            sb.append("</tr>")
        }
        sb.append("</table>")

        // Overall Certification Verdict
        val passedModules = stationModules.count { mod ->
            val rec = recordMap[mod.title]
            rec != null && (rec.isCertified || rec.percentageTake1 >= mod.passingThresholdPercent || rec.percentageTake2 >= mod.passingThresholdPercent)
        }
        val isFullyCertified = passedModules == totalModules

        sb.append("<div style='margin-top: 15px; padding: 10px; background-color: ").append(if (isFullyCertified) "#DCFCE7" else "#FFF3E0").append("; border: 1px solid ").append(if (isFullyCertified) "#86EFAC" else "#FDE68A").append("; text-align: center;'>")
        sb.append("<h2 style='margin: 0; font-size: 13pt; color: ").append(if (isFullyCertified) "#15803D" else "#D97706").append(";'>")
        sb.append(if (isFullyCertified) "🎉 FULLY CERTIFIED POSITION MASTERY ($passedModules / $totalModules MODULES PASSED)" else "PROGRESS: $passedModules / $totalModules MODULES COMPLETED")
        sb.append("</h2>")
        sb.append("</div>")

        // Cover Signatures
        sb.append("<div class='sig-section'>")
        sb.append("<div class='sig-box'>Trainee Signature over Printed Name<br><b>").append(primaryRecord.employeeName ?: "${employee.firstName ?: ""} ${employee.lastName ?: ""}").append("</b></div>")
        sb.append("<div class='sig-box'>Trainer / Manager Signature over Printed Name<br><b>").append(primaryRecord.trainerName ?: "Store Manager / MOD").append("</b></div>")
        sb.append("</div>")
        sb.append("</div>") // End Page 1

        // PAGES 2+: DETAILED CHECKLISTS FOR EACH MODULE
        stationModules.forEachIndexed { modIdx, mod ->
            val rec = recordMap[mod.title]
            val take1Indices = rec?.checkedItemsTake1?.split(",")?.mapNotNull { it.trim().toIntOrNull() }?.toSet() ?: emptySet()
            val take2Indices = rec?.checkedItemsTake2?.split(",")?.mapNotNull { it.trim().toIntOrNull() }?.toSet() ?: emptySet()

            sb.append("<div class='page'>")
            sb.append("<div class='header'>")
            sb.append("<h1>").append(mod.title).append(" - Evaluation Checklist</h1>")
            sb.append("<h2>Module ").append(modIdx + 1).append(" of ").append(totalModules).append(" • Station: ").append(mod.categoryName).append("</h2>")
            sb.append("</div>")

            sb.append("<table class='checklist-table'>")
            sb.append("<tr><th style='width: 30px;'>#</th><th>Task / Operating Procedure Description</th><th style='width: 65px; text-align: center;'>1st Take</th><th style='width: 65px; text-align: center;'>2nd Take</th></tr>")

            mod.items.forEachIndexed { index, item ->
                val isChecked1 = take1Indices.contains(index)
                val isChecked2 = take2Indices.contains(index)

                val checkMark1 = if (rec == null) "-" else if (isChecked1) "<span class='chk-pass'>✔</span>" else "<span class='chk-fail'>✘</span>"
                val checkMark2 = if (rec?.dateTake2.isNullOrBlank() && rec?.checkedItemsTake2.isNullOrBlank()) "-" else if (isChecked2) "<span class='chk-pass'>✔</span>" else "<span class='chk-fail'>✘</span>"

                sb.append("<tr>")
                sb.append("<td style='text-align: center;'>").append(index + 1).append("</td>")
                sb.append("<td><b>[").append(item.category).append("]</b> ").append(item.description).append("</td>")
                sb.append("<td class='chk-center'>").append(checkMark1).append("</td>")
                sb.append("<td class='chk-center'>").append(checkMark2).append("</td>")
                sb.append("</tr>")
            }
            sb.append("</table>")

            // Module Summary Footer
            val pct1 = rec?.percentageTake1 ?: 0
            val pct2 = rec?.percentageTake2 ?: 0
            val modPassed = rec != null && (rec.isCertified || pct1 >= mod.passingThresholdPercent || pct2 >= mod.passingThresholdPercent)

            sb.append("<div style='margin-top: 10px; font-size: 9pt;'>")
            sb.append("<b>1st Take Result:</b> ").append(if (rec != null) "${rec.scoreTake1} / ${mod.items.size} ($pct1%) - ${rec.remarksTake1 ?: (if (pct1 >= mod.passingThresholdPercent) "PASSED" else "FAILED")}" else "Not Evaluated Yet").append("<br>")
            if (rec?.dateTake2 != null || rec?.checkedItemsTake2?.isNotBlank() == true) {
                sb.append("<b>2nd Take Result:</b> ${rec.scoreTake2} / ${mod.items.size} ($pct2%) - ${rec.remarksTake2 ?: (if (pct2 >= mod.passingThresholdPercent) "PASSED" else "FAILED")}<br>")
            }
            sb.append("<b>Module Certification Status:</b> <b style='color: ").append(if (modPassed) "#15803D" else "#B91C1C").append(";'>").append(if (modPassed) "PASSED" else "PENDING").append("</b>")
            sb.append("</div>")

            sb.append("<div class='sig-section'>")
            sb.append("<div class='sig-box'>Trainee Signature<br><b>").append(primaryRecord.employeeName ?: "").append("</b></div>")
            sb.append("<div class='sig-box'>Evaluator / MOD Signature<br><b>").append(primaryRecord.trainerName ?: "Validator").append("</b></div>")
            sb.append("</div>")

            sb.append("</div>") // End Module Page
        }

        sb.append("</body></html>")
        return sb.toString()
    }
}
