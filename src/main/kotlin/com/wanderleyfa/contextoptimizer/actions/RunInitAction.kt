package com.wanderleyfa.contextoptimizer.actions

import com.intellij.notification.NotificationGroupManager
import com.intellij.notification.NotificationType
import com.intellij.openapi.actionSystem.AnAction
import com.intellij.openapi.actionSystem.AnActionEvent
import com.intellij.openapi.application.WriteAction
import com.intellij.openapi.project.Project
import com.intellij.openapi.project.guessProjectDir
import com.intellij.openapi.vfs.VfsUtil
import com.intellij.openapi.vfs.VirtualFile
import java.io.IOException

class RunInitAction : AnAction() {

    override fun actionPerformed(e: AnActionEvent) {
        val project = e.project ?: return
        val baseDir = project.guessProjectDir() ?: return
        val githubDir = baseDir.findChild(".github") ?: WriteAction.compute<VirtualFile, IOException> {
            baseDir.createChildDirectory(this, ".github")
        }
        
        val instructionsFile = githubDir.findChild("copilot-instructions.md")
        if (instructionsFile != null) {
            NotificationGroupManager.getInstance()
                .getNotificationGroup("AI Context Optimizer")
                .createNotification("Init Skipped", "copilot-instructions.md already exists.", NotificationType.WARNING)
                .notify(project)
            return
        }

        val content = generateScaffoldContent()
        WriteAction.run<IOException> {
            val file = githubDir.createChildData(this, "copilot-instructions.md")
            VfsUtil.saveText(file, content)
        }

        NotificationGroupManager.getInstance()
            .getNotificationGroup("AI Context Optimizer")
            .createNotification("Init Complete", "Created .github/copilot-instructions.md", NotificationType.INFORMATION)
            .notify(project)
    }

    private fun generateScaffoldContent(): String {
        return buildString {
            appendLine("# Global Copilot Instructions")
            appendLine()
            appendLine("## Project Role & Context")
            appendLine("You are an expert software engineer specialized in this project's stack.")
            appendLine("Maintain consistent coding style and follow established patterns.")
            appendLine()
            appendLine("## General Principles")
            for (i in 1..70) {
                appendLine("$i. Principle: Ensure high quality, maintainable, and well-documented code.")
            }
            appendLine()
            appendLine("## Technical Standards")
            appendLine("- Language: Kotlin/Java")
            appendLine("- Build Tool: Gradle")
            appendLine("- Framework: IntelliJ Platform SDK")
        }
    }
}
