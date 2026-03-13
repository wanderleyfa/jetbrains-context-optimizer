package com.wanderleyfa.contextoptimizer.ui

import com.intellij.openapi.application.readAction
import com.intellij.openapi.project.Project
import com.intellij.ui.components.JBScrollPane
import com.intellij.ui.table.JBTable
import com.wanderleyfa.contextoptimizer.model.ContextFile
import com.wanderleyfa.contextoptimizer.model.CostLevel
import com.wanderleyfa.contextoptimizer.report.AuditReportBuilder
import com.wanderleyfa.contextoptimizer.scanner.ContextFileScanner
import com.wanderleyfa.contextoptimizer.settings.ContextOptimizerSettings
import kotlinx.coroutines.*
import java.awt.BorderLayout
import java.awt.FlowLayout
import javax.swing.*
import javax.swing.table.DefaultTableModel

class AuditPanel(private val project: Project) {

    val component: JPanel = JPanel(BorderLayout())

    private val columnNames = arrayOf("File", "Lines", "~Tokens", "Cost", "Tool", "Loading")
    private val tableModel = DefaultTableModel(columnNames, 0)
    private val table = JBTable(tableModel)
    private val summaryLabel = JLabel("Click 'Run Audit' to scan your workspace.")
    private val thresholdSpinner = JSpinner(
        SpinnerNumberModel(ContextOptimizerSettings.instance.lineThreshold, 10, 500, 10)
    )

    init {
        val toolbar = JPanel(FlowLayout(FlowLayout.LEFT))
        val runButton = JButton("Run Audit")
        val copyButton = JButton("Copy Report")
        copyButton.isEnabled = false

        runButton.addActionListener {
            ContextOptimizerSettings.instance.lineThreshold = thresholdSpinner.value as Int
            runAudit(copyButton)
        }

        copyButton.addActionListener {
            copyReportToClipboard()
        }

        toolbar.add(runButton)
        toolbar.add(copyButton)
        toolbar.add(JLabel("Threshold:"))
        toolbar.add(thresholdSpinner)
        toolbar.add(JLabel("lines"))
        toolbar.add(summaryLabel)

        component.add(toolbar, BorderLayout.NORTH)
        component.add(JBScrollPane(table), BorderLayout.CENTER)
    }

    private var lastScannedFiles: List<ContextFile> = emptyList()

    fun runAudit(copyButton: JButton? = null) {
        summaryLabel.text = "Scanning..."
        tableModel.rowCount = 0

        CoroutineScope(Dispatchers.Default).launch {
            val files = readAction {
                ContextFileScanner(project).discover()
            }
            lastScannedFiles = files
            SwingUtilities.invokeLater {
                populateTable(files)
                copyButton?.isEnabled = files.isNotEmpty()
            }
        }
    }

    private fun copyReportToClipboard() {
        val threshold = ContextOptimizerSettings.instance.lineThreshold
        val report = AuditReportBuilder.build(lastScannedFiles, threshold)
        val selection = java.awt.datatransfer.StringSelection(report)
        java.awt.Toolkit.getDefaultToolkit().systemClipboard.setContents(selection, selection)
        summaryLabel.text = "Report copied to clipboard! Paste it into your AI Chat."
    }

    private fun populateTable(files: List<ContextFile>) {
        tableModel.rowCount = 0
        for (f in files) {
            tableModel.addRow(arrayOf<Any>(
                f.path,
                f.lines,
                "~${AuditReportBuilder.estimateTokens(f.lines)}",
                "${f.cost.icon} ${f.cost.label}",
                f.tool,
                f.loading
            ))
        }
        val highLines  = files.filter { it.cost == CostLevel.HIGH }.sumOf { it.lines }
        val highTokens = AuditReportBuilder.estimateTokens(highLines)
        summaryLabel.text = "Found ${files.size} files | Auto-loaded: $highLines lines (~$highTokens tokens)"
    }
}
