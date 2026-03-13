package com.wanderleyfa.contextoptimizer.scanner

import com.wanderleyfa.contextoptimizer.model.CostLevel

data class Classification(val cost: CostLevel, val tool: String, val loading: String)

object FileClassifier {

    /**
     * Classifies a file by its relative path. Returns null if the file is not a context file.
     */
    fun classify(relativePath: String): Classification? {
        val p = relativePath.lowercase()

        // 1. Filter out false positives (logic moved from ContextFileScanner)
        if (isFalsePositive(p)) return null

        // 2. High-cost files (auto-loaded every interaction/session)
        return when {
            p == ".github/copilot-instructions.md" ->
                Classification(CostLevel.HIGH, "Copilot", "Every interaction")
            p == ".gemini/gemini.md" || p == "gemini.md" ->
                Classification(CostLevel.HIGH, "Gemini", "Every interaction")
            p == "claude.md" || p == ".claude/claude.md" || p == "memory.md" ->
                Classification(CostLevel.HIGH, "Claude Code", "Every session")
            p == "agents.md" ->
                Classification(CostLevel.HIGH, "Claude Code", "Expanded inline if referenced")
            p == ".cursorrules" || p.startsWith(".cursor/rules") ->
                Classification(CostLevel.HIGH, "Cursor", "Every interaction")
            p == ".windsurfrules" ->
                Classification(CostLevel.HIGH, "Windsurf", "Every interaction")
            p == ".aider.conf.yml" ->
                Classification(CostLevel.HIGH, "Aider", "Every session")
            p == ".continuerules" || p == ".continue/config.json" || p.startsWith(".continue/rules") ->
                Classification(CostLevel.HIGH, "Continue", "Every interaction")
            p == ".clinerules" || p == ".cline/settings.json" || p.startsWith(".cline/rules") ->
                Classification(CostLevel.HIGH, "Cline", "Every interaction")
            p.startsWith(".q/rules") ->
                Classification(CostLevel.HIGH, "Amazon Q", "Every interaction")
            p == ".tabnine.json" ->
                Classification(CostLevel.HIGH, "Tabnine", "Every interaction")
            p == ".cody/cody.json" || p.startsWith(".cody/rules") ->
                Classification(CostLevel.HIGH, "Cody", "Every interaction")
            p == ".augment/config.json" || p.startsWith(".augment/rules") ->
                Classification(CostLevel.HIGH, "Augment", "Every session")
            p == ".sourcery.yaml" ->
                Classification(CostLevel.HIGH, "Sourcery", "Every interaction")
            p.startsWith(".devin/") ->
                Classification(CostLevel.HIGH, "Devin", "Every session")

            // 3. Medium-cost
            p == ".github/agents/copilot-instructions.md" ->
                Classification(CostLevel.MEDIUM, "Copilot", "Agent mode only")
            p == ".claude/hooks.json" ->
                Classification(CostLevel.MEDIUM, "Claude Code", "Every matching event")
            p == ".gemini/settings.json" || p == ".claude/settings.json" ->
                Classification(CostLevel.MEDIUM, "Settings", "Settings only")
            p == ".aiderignore" ->
                Classification(CostLevel.LOW, "Aider", "File filtering only")

            // 4. Low-cost (scoped)
            p.endsWith(".instructions.md") ->
                Classification(CostLevel.LOW, "Copilot", "Only matching files (applyTo)")
            p.startsWith(".specify/") ->
                Classification(CostLevel.LOW, "SpecKit", "Only via SpecKit agents")

            // 5. Free (lazy loaded)
            p.endsWith(".agent.md") ->
                Classification(CostLevel.FREE, "Copilot", "Only when invoked")
            p.endsWith(".prompt.md") ->
                Classification(CostLevel.FREE, "Copilot", "Only when invoked")
            p.endsWith("skill.md") ->
                Classification(CostLevel.FREE, "Various", "Only when invoked")

            else -> null
        }
    }

    private fun isFalsePositive(p: String): Boolean {
        // config.json is only relevant inside .continue/ or .augment/ or .cody/
        if (p.endsWith("config.json") &&
            !p.startsWith(".continue/") &&
            !p.startsWith(".augment/") &&
            !p.startsWith(".cody/")) return true
        // settings.json is only relevant inside .claude/, .gemini/, .cline/
        if (p.endsWith("settings.json") &&
            !p.startsWith(".claude/") &&
            !p.startsWith(".gemini/") &&
            !p.startsWith(".cline/")) return true
        // guidelines.md only inside .devin/
        if (p.endsWith("guidelines.md") && !p.startsWith(".devin/")) return true
        // constitution.md only inside .specify/
        if (p.endsWith("constitution.md") && !p.startsWith(".specify/")) return true
        // hooks.json only inside .claude/
        if (p.endsWith("hooks.json") && !p.startsWith(".claude/")) return true
        return false
    }
}
