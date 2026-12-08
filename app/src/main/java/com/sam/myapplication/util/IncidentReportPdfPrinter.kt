package com.sam.myapplication.util

import android.content.Context
import android.print.PrintAttributes
import android.print.PrintManager
import android.webkit.WebView
import android.webkit.WebViewClient
import com.example.cod.model.IncidentReport
import com.sam.myapplication.data.Employee

object IncidentReportPdfPrinter {

    fun printOfficialIRForm(
        context: Context,
        employee: Employee,
        report: IncidentReport,
        witnessName: String = "",
        witnessPosition: String = "Team Leader / Superior"
    ) {
        val webView = WebView(context)
        webView.webViewClient = object : WebViewClient() {
            override fun onPageFinished(view: WebView?, url: String?) {
                val printManager = context.getSystemService(Context.PRINT_SERVICE) as PrintManager
                val jobName = "FUSION_IR_${employee.firstName}_${employee.lastName}".replace(" ", "_")
                val printAdapter = webView.createPrintDocumentAdapter(jobName)
                printManager.print(jobName, printAdapter, PrintAttributes.Builder().build())
            }
        }

        val htmlContent = generateIRHtml(employee, report, witnessName, witnessPosition)
        webView.loadDataWithBaseURL(null, htmlContent, "text/html", "UTF-8", null)
    }

    private fun generateIRHtml(
        employee: Employee,
        report: IncidentReport,
        witnessName: String,
        witnessPosition: String
    ): String {
        val empName = "${employee.firstName ?: ""} ${employee.lastName ?: ""}".trim().ifBlank { report.offenderName }
        val empPos = employee.position ?: "Crew Member"
        val storeName = "Chowking SM Clark"
        val incDate = report.incidentDate.ifBlank { report.date }
        val incTime = report.incidentTime.ifBlank { "08:00 AM - 05:00 PM" }
        val incPlace = "Chowking SM Clark"
        val witness = witnessName.ifBlank { report.witnessedBy.ifBlank { "_________________" } }
        val witnessTitle = witnessPosition.ifBlank { "Team Leader / MOD" }
        val offense = report.ruleDescription.ifBlank { report.title }
        val explanation = report.explanation.ifBlank { "No statement submitted." }

        val sb = StringBuilder()
        sb.append("<!DOCTYPE html><html><head><meta charset='UTF-8'>")
        sb.append("<style>")
        sb.append("  @media print { body { margin: 15mm; } }")
        sb.append("  body { font-family: Arial, sans-serif; color: #000; font-size: 11pt; line-height: 1.4; margin: 20px; }")
        sb.append("  .border-box { border: 2px solid #000; padding: 20px; max-width: 800px; margin: 0 auto; }")
        sb.append("  .header-title { text-align: center; margin-bottom: 20px; border-bottom: 2px solid #000; padding-bottom: 10px; }")
        sb.append("  .header-title h1 { margin: 0; font-size: 16pt; font-weight: 900; letter-spacing: 1px; }")
        sb.append("  .header-title h2 { margin: 2px 0 0 0; font-size: 11pt; font-weight: bold; }")
        sb.append("  .header-title h3 { margin: 8px 0 0 0; font-size: 13pt; font-weight: 900; background-color: #eee; padding: 4px; border: 1px solid #000; text-transform: uppercase; }")
        sb.append("  .grid-table { width: 100%; border-collapse: collapse; margin-bottom: 15px; }")
        sb.append("  .grid-table td { border: 1px solid #000; padding: 6px 8px; font-size: 10pt; }")
        sb.append("  .label { font-weight: bold; background-color: #f5f5f5; width: 22%; }")
        sb.append("  .value { font-weight: bold; width: 28%; }")
        sb.append("  .notice-box { border: 1px solid #000; padding: 10px; background-color: #fafafa; margin-bottom: 15px; font-size: 10pt; }")
        sb.append("  .section-title { font-weight: 900; font-size: 11pt; text-transform: uppercase; margin-bottom: 6px; border-bottom: 1px solid #000; padding-bottom: 2px; }")
        sb.append("  .details-box { border: 1px solid #000; padding: 10px; margin-bottom: 15px; font-size: 10pt; }")
        sb.append("  .explanation-box { border: 1.5px solid #000; min-height: 180px; padding: 12px; margin-bottom: 20px; font-size: 10.5pt; white-space: pre-wrap; font-family: 'Courier New', monospace; background-color: #fff; }")
        sb.append("  .sig-table { width: 100%; border-collapse: collapse; margin-top: 30px; }")
        sb.append("  .sig-table td { width: 50%; text-align: center; vertical-align: bottom; height: 60px; font-size: 10pt; }")
        sb.append("  .sig-line { border-top: 1px solid #000; width: 80%; margin: 0 auto; padding-top: 4px; font-weight: bold; }")
        sb.append("</style></head><body>")

        sb.append("<div class='border-box'>")
        sb.append("  <div class='header-title'>")
        sb.append("    <h1>FUSION</h1>")
        sb.append("    <h2>Integrated Service Cooperative</h2>")
        sb.append("    <h3>MEMBER'S REPORT / INCIDENT REPORT (IR)</h3>")
        sb.append("  </div>")

        sb.append("  <table class='grid-table'>")
        sb.append("    <tr>")
        sb.append("      <td class='label'>MEMBER EMPLOYEE:</td><td class='value'>").append(empName).append("</td>")
        sb.append("      <td class='label'>STORE/UNIT:</td><td class='value'>").append(storeName).append("</td>")
        sb.append("    </tr>")
        sb.append("    <tr>")
        sb.append("      <td class='label'>POSITION:</td><td class='value'>").append(empPos).append("</td>")
        sb.append("      <td class='label'>DATE:</td><td class='value'>").append(incDate).append("</td>")
        sb.append("    </tr>")
        sb.append("  </table>")

        sb.append("  <div class='notice-box'>")
        sb.append("    <strong>TO THE SERVICE PROVIDER:</strong><br>")
        sb.append("    In aid of Investigation, please explain your participation and/or what you know about the incident.")
        sb.append("  </div>")

        sb.append("  <div class='details-box'>")
        sb.append("    <div class='section-title'>DETAILS OF INCIDENT / SITUATION</div>")
        sb.append("    <table style='width: 100%; margin-top: 5px; font-size: 10pt;'>")
        sb.append("      <tr>")
        sb.append("        <td><strong>Date:</strong> ").append(incDate).append("</td>")
        sb.append("        <td><strong>Time:</strong> ").append(incTime).append("</td>")
        sb.append("        <td><strong>Place:</strong> ").append(incPlace).append("</td>")
        sb.append("      </tr>")
        sb.append("      <tr>")
        sb.append("        <td colspan='3'><strong>Witnessed By:</strong> ").append(witness).append(" (").append(witnessTitle).append(")</td>")
        sb.append("      </tr>")
        sb.append("    </table>")
        sb.append("    <p style='margin-top: 8px; margin-bottom: 0;'><strong>Offense / Violation:</strong> ").append(offense).append("</p>")
        if (report.details.isNotBlank()) {
            sb.append("    <p style='margin-top: 4px; font-style: italic; color: #444;'>\"").append(report.details).append("\"</p>")
        }
        sb.append("  </div>")

        sb.append("  <div class='section-title'>WHAT HAPPENED? / EMPLOYEE STATEMENT & EXPLANATION</div>")
        sb.append("  <div class='explanation-box'>").append(explanation).append("</div>")

        sb.append("  <table class='sig-table'>")
        sb.append("    <tr>")
        sb.append("      <td><div class='sig-line'>Submitted By: ").append(empName).append("<br><span style='font-weight: normal; font-size: 9pt;'>Date: ").append(incDate).append("</span></div></td>")
        sb.append("      <td><div class='sig-line'>Witnessed / Received By: ").append(witness).append("<br><span style='font-weight: normal; font-size: 9pt;'>").append(witnessTitle).append("</span></div></td>")
        sb.append("    </tr>")
        sb.append("  </table>")

        sb.append("</div></body></html>")
        return sb.toString()
    }
}
