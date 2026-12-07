package com.sam.myapplication.util

import android.content.Context
import android.print.PrintAttributes
import android.print.PrintManager
import android.webkit.WebView
import android.webkit.WebViewClient
import com.sam.myapplication.data.CashierTrainingData
import com.sam.myapplication.data.TrainingRecord

object TrainingPdfPrinter {

    fun printTrainingRecord(context: Context, record: TrainingRecord) {
        val webView = WebView(context)
        val htmlContent = generateHtmlReport(record)

        webView.webViewClient = object : WebViewClient() {
            override fun onPageFinished(view: WebView?, url: String?) {
                val printManager = context.getSystemService(Context.PRINT_SERVICE) as PrintManager
                val jobName = "TKS_Training_${record.employeeName?.replace(" ", "_") ?: record.employeeId}"
                val printAdapter = webView.createPrintDocumentAdapter(jobName)
                printManager.print(jobName, printAdapter, PrintAttributes.Builder().build())
            }
        }

        webView.loadDataWithBaseURL(null, htmlContent, "text/html", "UTF-8", null)
    }

    fun generateHtmlReport(record: TrainingRecord): String {
        val moduleDef = CashierTrainingData.modules.find { it.title == record.moduleName }
            ?: CashierTrainingData.modules.first()

        val take1Indices = record.checkedItemsTake1.split(",").mapNotNull { it.trim().toIntOrNull() }.toSet()
        val take2Indices = record.checkedItemsTake2.split(",").mapNotNull { it.trim().toIntOrNull() }.toSet()

        val isPassed = record.isCertified || record.percentageTake1 >= moduleDef.passingThresholdPercent || record.percentageTake2 >= moduleDef.passingThresholdPercent

        val sb = StringBuilder()
        sb.append("<!DOCTYPE html><html><head><meta charset='UTF-8'>")
        sb.append("<style>")
        sb.append("  body { font-family: Arial, sans-serif; margin: 20px; color: #111; font-size: 11pt; }")
        sb.append("  .header { text-align: center; border-bottom: 2px solid #CC0000; padding-bottom: 8px; margin-bottom: 16px; }")
        sb.append("  .header h1 { margin: 0; color: #CC0000; font-size: 16pt; font-weight: 900; text-transform: uppercase; }")
        sb.append("  .header h2 { margin: 4px 0 0 0; font-size: 12pt; color: #444; font-weight: bold; }")
        sb.append("  .info-box { width: 100%; border-collapse: collapse; margin-bottom: 16px; }")
        sb.append("  .info-box td { border: 1px solid #ccc; padding: 6px 10px; font-size: 10pt; }")
        sb.append("  .info-label { font-weight: bold; background-color: #f5f5f5; width: 20%; color: #333; }")
        sb.append("  .info-val { width: 30%; font-weight: 600; color: #000; }")
        sb.append("  .summary-table { width: 100%; border-collapse: collapse; margin-bottom: 20px; }")
        sb.append("  .summary-table th, .summary-table td { border: 1px solid #000; padding: 6px; text-align: center; font-size: 9.5pt; }")
        sb.append("  .summary-table th { background-color: #F7D674; font-weight: 900; }")
        sb.append("  .status-badge { display: inline-block; padding: 4px 12px; border-radius: 4px; font-weight: 900; font-size: 11pt; }")
        sb.append("  .status-passed { background-color: #DCFCE7; color: #15803D; border: 1px solid #86EFAC; }")
        sb.append("  .status-failed { background-color: #FEE2E2; color: #B91C1C; border: 1px solid #FCA5A5; }")
        sb.append("  .checklist-table { width: 100%; border-collapse: collapse; margin-top: 10px; }")
        sb.append("  .checklist-table th, .checklist-table td { border: 1px solid #666; padding: 5px 8px; font-size: 9pt; }")
        sb.append("  .checklist-table th { background-color: #e2e8f0; font-weight: bold; text-align: left; }")
        sb.append("  .chk-center { text-align: center; font-weight: bold; font-size: 11pt; }")
        sb.append("  .chk-pass { color: #16A34A; }")
        sb.append("  .chk-fail { color: #DC2626; }")
        sb.append("  .sig-section { margin-top: 30px; width: 100%; display: flex; justify-content: space-between; }")
        sb.append("  .sig-box { width: 45%; text-align: center; border-top: 1px solid #000; padding-top: 4px; font-size: 9pt; font-weight: bold; }")
        sb.append("</style></head><body>")

        // Title Header
        sb.append("<div class='header'>")
        sb.append("<h1>Crew Development Program (TKS)</h1>")
        sb.append("2026 Trainee's Performance & Certification Outcome")
        sb.append("</div>")

        // Info Table
        sb.append("<table class='info-box'>")
        sb.append("<tr>")
        sb.append("<td class='info-label'>Trainee Name:</td><td class='info-val'>").append(record.employeeName ?: "N/A").append("</td>")
        sb.append("<td class='info-label'>Employee ID:</td><td class='info-val'>").append(record.employeeId).append("</td>")
        sb.append("</tr><tr>")
        sb.append("<td class='info-label'>Position:</td><td class='info-val'>").append(record.position ?: "Cashier").append("</td>")
        sb.append("<td class='info-label'>Agency:</td><td class='info-val'>").append(record.agency ?: "Direct").append("</td>")
        sb.append("</tr><tr>")
        sb.append("<td class='info-label'>Date Hired:</td><td class='info-val'>").append(record.dateHired ?: "N/A").append("</td>")
        sb.append("<td class='info-label'>Training Period:</td><td class='info-val'>").append(record.trainingStartDate ?: "N/A").append(" to ").append(record.trainingEndDate ?: "N/A").append("</td>")
        sb.append("</tr><tr>")
        sb.append("<td class='info-label'>Trainer in Charge:</td><td class='info-val'>").append(record.trainerName ?: "N/A").append("</td>")
        sb.append("<td class='info-label'>Trainer Position:</td><td class='info-val'>").append(record.trainerPosition ?: "MOD / Trainer").append("</td>")
        sb.append("</tr>")
        sb.append("</table>")

        // Summary Result Box
        sb.append("<h3 style='margin: 10px 0 6px 0; color: #CC0000;'>Certification Summary Result</h3>")
        sb.append("<table class='summary-table'>")
        sb.append("<tr>")
        sb.append("<th>Module / Station</th>")
        sb.append("<th>1st Take Date</th><th>1st Take Score</th><th>1st Take Remarks</th>")
        sb.append("<th>2nd Take Date</th><th>2nd Take Score</th><th>2nd Take Remarks</th>")
        sb.append("<th>Final Status</th>")
        sb.append("</tr><tr>")
        sb.append("<td style='font-weight: bold;'>").append(record.moduleName).append("</td>")
        sb.append("<td>").append(record.dateTake1 ?: "-").append("</td>")
        sb.append("<td style='font-weight: bold;'>").append(record.scoreTake1).append(" / ").append(record.totalItems).append(" (").append(record.percentageTake1).append("%)</td>")
        sb.append("<td>").append(record.remarksTake1 ?: (if (record.percentageTake1 >= moduleDef.passingThresholdPercent) "PASSED" else "FAILED")).append("</td>")

        sb.append("<td>").append(record.dateTake2 ?: "-").append("</td>")
        val score2Text = if (record.scoreTake2 > 0 || !record.dateTake2.isNullOrBlank()) "${record.scoreTake2} / ${record.totalItems} (${record.percentageTake2}%)" else "-"
        sb.append("<td>").append(score2Text).append("</td>")
        sb.append("<td>").append(record.remarksTake2 ?: "-").append("</td>")

        val statusClass = if (isPassed) "status-passed" else "status-failed"
        val statusText = if (isPassed) "PASSED / CERTIFIED" else "NEEDS RE-EVALUATION"
        sb.append("<td><span class='status-badge ").append(statusClass).append("'>").append(statusText).append("</span></td>")
        sb.append("</tr></table>")

        // Checklist Table
        sb.append("<h3 style='margin: 14px 0 6px 0;'>Detailed Module Evaluation Checklist</h3>")
        sb.append("<table class='checklist-table'>")
        sb.append("<tr><th style='width: 30px;'>#</th><th>Section / Task Description</th><th style='width: 70px; text-align: center;'>1st Take</th><th style='width: 70px; text-align: center;'>2nd Take</th></tr>")

        moduleDef.items.forEachIndexed { index, item ->
            val isChecked1 = take1Indices.contains(index)
            val isChecked2 = take2Indices.contains(index)

            val checkMark1 = if (isChecked1) "<span class='chk-pass'>✔</span>" else "<span class='chk-fail'>✘</span>"
            val checkMark2 = if (record.dateTake2.isNullOrBlank() && record.checkedItemsTake2.isBlank()) "-" else if (isChecked2) "<span class='chk-pass'>✔</span>" else "<span class='chk-fail'>✘</span>"

            sb.append("<tr>")
            sb.append("<td style='text-align: center;'>").append(index + 1).append("</td>")
            sb.append("<td><b>[").append(item.category).append("]</b> ").append(item.description).append("</td>")
            sb.append("<td class='chk-center'>").append(checkMark1).append("</td>")
            sb.append("<td class='chk-center'>").append(checkMark2).append("</td>")
            sb.append("</tr>")
        }
        sb.append("</table>")

        // Signatures
        sb.append("<div class='sig-section'>")
        sb.append("<div class='sig-box'>Trainee Signature over Printed Name<br><b>").append(record.employeeName ?: "").append("</b></div>")
        sb.append("<div class='sig-box'>Trainer / Validator Signature over Printed Name<br><b>").append(record.trainerName ?: "Validator").append("</b></div>")
        sb.append("</div>")

        sb.append("</body></html>")
        return sb.toString()
    }
}
