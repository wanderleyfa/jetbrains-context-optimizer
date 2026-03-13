package com.wanderleyfa.contextoptimizer.actions

import com.intellij.notification.NotificationGroupManager
import com.intellij.notification.NotificationType
import com.intellij.openapi.actionSystem.AnAction
import com.intellij.openapi.actionSystem.AnActionEvent
import com.intellij.openapi.application.readAction
import com.wanderleyfa.contextoptimizer.report.AuditReportBuilder
import com.wanderleyfa.contextoptimizer.scanner.ContextFileScanner
import com.wanderleyfa.contextoptimizer.settings.ContextOptimizerSettings
import kotlinx.coroutines.*

import com.intellij.openapi.wm.ToolWindowManager
import com.wanderleyfa.contextoptimizer.ui.ToolWindowFactory
import com.wanderleyfa.contextoptimizer.ui.AuditPanel

class RunAuditAction : AnAction() {

    override fun actionPerformed(e: AnActionEvent) {
        val project = e.project ?: return
        val toolWindowManager = ToolWindowManager.getInstance(project)
        val toolWindow = toolWindowManager.getToolWindow("AI Context Optimizer") ?: return

        // Activate the window (open the bottom panel)
        toolWindow.show {
            // When the window is open, find the AuditPanel associated with the content
            val content = toolWindow.contentManager.getContent(0)
            val panel = content?.getUserData(ToolWindowFactory.AUDIT_PANEL_KEY)
            
            // Trigger the audit in the panel so the user sees the data in the table
            panel?.runAudit()
            
            // Simple balloon notification for immediate feedback
            NotificationGroupManager.getInstance()
                .getNotificationGroup("AI Context Optimizer")
                .createNotification("Audit Started", "Opening Tool Window...", NotificationType.INFORMATION)
                .notify(project)
        }
    }
}
