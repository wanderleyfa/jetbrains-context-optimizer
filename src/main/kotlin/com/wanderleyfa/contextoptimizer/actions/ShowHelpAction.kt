package com.wanderleyfa.contextoptimizer.actions

import com.intellij.openapi.actionSystem.AnAction
import com.intellij.openapi.actionSystem.AnActionEvent
import com.intellij.openapi.ui.Messages
import com.wanderleyfa.contextoptimizer.settings.ContextOptimizerSettings

class ShowHelpAction : AnAction() {

    override fun actionPerformed(e: AnActionEvent) {
        val helpMessage = """
            AI Context Optimizer - Available Commands:
            
            /audit    - Run Audit: Scans workspace and generates a read-only report in the Tool Window.
            /optimize - Optimize (AI): (Requires AI Assistant) Generates optimization recommendations.
            /compare  - Compare: (Requires AI Assistant) Shows projected before/after scenarios.
            /init     - Init Context: Scaffolds a .github/copilot-instructions.md file if missing.
            /help     - Show Help: Displays this information.
            
            Current Threshold: ${ContextOptimizerSettings.instance.lineThreshold} lines.
            
            For more info, visit: https://github.com/wanderleyfa/jetbrains-context-optimizer
        """.trimIndent()

        Messages.showInfoMessage(e.project, helpMessage, "AI Context Optimizer Help")
    }
}
