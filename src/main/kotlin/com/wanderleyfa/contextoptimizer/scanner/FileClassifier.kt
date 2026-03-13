package com.wanderleyfa.contextoptimizer.scanner

import com.wanderleyfa.contextoptimizer.model.CostLevel

data class Classification(val cost: CostLevel, val tool: String, val loading: String)

object FileClassifier {

    fun classify(relativePath: String): Classification {
        val p = relativePath.lowercase()

        // HIGH — auto-loaded every interaction
        if (p == ".github/copilot-instructions.md")
            return Classification(CostLevel.HIGH, "Copilot", "Every interaction")
        if (p == ".gemini/gemini.md")
            return Classification(CostLevel.HIGH, "Gemini", "Every interaction")
        if (p == "claude.md" || p == ".claude/claude.md")
            return Classification(CostLevel.HIGH, "Claude Code", "Every session")
        if (p == "memory.md")
            return Classification(CostLevel.HIGH, "Claude Code", "Every session")
        if (p == "agents.md")
            return Classification(CostLevel.HIGH, "Claude Code", "Expanded inline if referenced")
        if (p == ".cursorrules" || p.startsWith(".cursor/rules"))
            return Classification(CostLevel.HIGH, "Cursor", "Every interaction")
        if (p == ".windsurfrules")
            return Classification(CostLevel.HIGH, "Windsurf", "Every interaction")
        if (p == ".aider.conf.yml")
            return Classification(CostLevel.HIGH, "Aider", "Every session")
        if (p == ".continuerules" || p == ".continue/config.json" || p.startsWith(".continue/rules"))
            return Classification(CostLevel.HIGH, "Continue", "Every interaction")
        if (p == ".clinerules" || p == ".cline/settings.json" || p.startsWith(".cline/rules"))
            return Classification(CostLevel.HIGH, "Cline", "Every interaction")
        if (p.startsWith(".q/rules"))
            return Classification(CostLevel.HIGH, "Amazon Q", "Every interaction")
        if (p == ".tabnine.json")
            return Classification(CostLevel.HIGH, "Tabnine", "Every interaction")
        if (p == ".cody/cody.json" || p.startsWith(".cody/rules"))
            return Classification(CostLevel.HIGH, "Cody", "Every interaction")
        if (p == ".augment/config.json" || p.startsWith(".augment/rules"))
            return Classification(CostLevel.HIGH, "Augment", "Every session")
        if (p == ".sourcery.yaml")
            return Classification(CostLevel.HIGH, "Sourcery", "Every interaction")
        if (p.startsWith(".devin/"))
            return Classification(CostLevel.HIGH, "Devin", "Every session")

        // MEDIUM
        if (p == ".github/agents/copilot-instructions.md")
            return Classification(CostLevel.MEDIUM, "Copilot", "Agent mode only")
        if (p == ".claude/hooks.json")
            return Classification(CostLevel.MEDIUM, "Claude Code", "Every matching event")
        if (p == ".gemini/settings.json")
            return Classification(CostLevel.MEDIUM, "Gemini", "Settings only")
        if (p == ".claude/settings.json")
            return Classification(CostLevel.MEDIUM, "Claude Code", "Settings only")
        if (p == ".aiderignore")
            return Classification(CostLevel.LOW, "Aider", "File filtering only")

        // LOW — scoped
        if (p.endsWith(".instructions.md"))
            return Classification(CostLevel.LOW, "Copilot", "Only matching files (applyTo)")
        if (p.startsWith(".specify/"))
            return Classification(CostLevel.LOW, "SpecKit", "Only via SpecKit agents")

        // FREE — lazy loaded
        if (p.endsWith(".agent.md"))
            return Classification(CostLevel.FREE, "Copilot", "Only when invoked")
        if (p.endsWith(".prompt.md"))
            return Classification(CostLevel.FREE, "Copilot", "Only when invoked")
        if (p.endsWith("skill.md"))
            return Classification(CostLevel.FREE, "Various", "Only when invoked")

        return Classification(CostLevel.LOW, "Unknown", "Unknown")
    }
}
