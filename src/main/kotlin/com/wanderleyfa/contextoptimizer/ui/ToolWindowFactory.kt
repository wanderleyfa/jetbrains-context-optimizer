package com.wanderleyfa.contextoptimizer.ui

import com.intellij.openapi.project.Project
import com.intellij.openapi.wm.ToolWindow
import com.intellij.openapi.wm.ToolWindowFactory
import com.intellij.ui.content.ContentFactory

class ToolWindowFactory : ToolWindowFactory {

    override fun createToolWindowContent(project: Project, toolWindow: ToolWindow) {
        val panel = AuditPanel(project)
        val content = ContentFactory.getInstance().createContent(panel.component, "Audit", false)
        // Adicionar o objeto AuditPanel como um componente associado
        content.putUserData(AUDIT_PANEL_KEY, panel)
        toolWindow.contentManager.addContent(content)
    }

    companion object {
        val AUDIT_PANEL_KEY = com.intellij.openapi.util.Key.create<AuditPanel>("AuditPanel")
    }
}
