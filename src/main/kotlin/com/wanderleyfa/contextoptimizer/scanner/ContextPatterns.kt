package com.wanderleyfa.contextoptimizer.scanner

/**
 * File and folder names to search for in the project.
 * Equivalent to VS Code's AI_CONTEXT_PATTERNS.
 *
 * In JetBrains, we don't have native glob support in FilenameIndex,
 * so we use filenames + relative path verification.
 */
val CONTEXT_FILE_NAMES = setOf(
    // Copilot
    "copilot-instructions.md",
    ".instructions.md",
    // Claude Code
    "CLAUDE.md",
    "AGENTS.md",
    "MEMORY.md",
    "hooks.json",
    // Gemini
    "GEMINI.md",
    // Cursor
    ".cursorrules",
    // Windsurf
    ".windsurfrules",
    // Aider
    ".aider.conf.yml",
    ".aiderignore",
    // Continue
    ".continuerules",
    "config.json",       // filter by .continue/ path
    // Cline
    ".clinerules",
    // Tabnine
    ".tabnine.json",
    // Sourcery
    ".sourcery.yaml",
    // Devin
    "guidelines.md",     // filter by .devin/ path
    // SpecKit
    "constitution.md",   // filter by .specify/ path
    // Agents
    "settings.json",     // filter by .claude/, .gemini/, or .cline/ path
)

// Extensions for file type search in specific directories
val CONTEXT_DIR_SCANS = listOf(
    DirScan(".github/agents", "agent.md"),
    DirScan(".github/prompts", "prompt.md"),
    DirScan(".github/instructions", "instructions.md"),
    DirScan(".cursor/rules", "mdc"),
    DirScan(".continue/rules", "md"),
    DirScan(".cline/rules", "md"),
    DirScan(".q/rules", "md"),
    DirScan(".cody/rules", "md"),
    DirScan(".augment/rules", "md"),
    DirScan(".devin/rules", "md"),
    DirScan(".github/skills", "SKILL.md"),
)

data class DirScan(val directory: String, val extension: String)
