package com.wanderleyfa.contextoptimizer.actions

import com.intellij.openapi.actionSystem.AnAction
import com.intellij.openapi.actionSystem.AnActionEvent
import com.intellij.openapi.ui.Messages

class RunCompareAction : AnAction() {

    override fun actionPerformed(e: AnActionEvent) {
        Messages.showInfoMessage(
            e.project,
            "The Compare Before/After functionality requires the JetBrains AI Assistant plugin to be installed and active.",
            "AI Assistant Required"
        )
    }
}
