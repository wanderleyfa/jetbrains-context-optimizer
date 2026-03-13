package com.wanderleyfa.contextoptimizer

import com.intellij.testFramework.fixtures.BasePlatformTestCase
import com.wanderleyfa.contextoptimizer.model.CostLevel
import com.wanderleyfa.contextoptimizer.scanner.FileClassifier

class FileClassifierTest : BasePlatformTestCase() {

    fun testCopilotInstructionsIsHigh() {
        val result = FileClassifier.classify(".github/copilot-instructions.md")
        assertEquals(CostLevel.HIGH, result.cost)
        assertEquals("Copilot", result.tool)
    }

    fun testClaudeMdIsHigh() {
        val result = FileClassifier.classify("CLAUDE.md")
        assertEquals(CostLevel.HIGH, result.cost)
        assertEquals("Claude Code", result.tool)
    }

    fun testAgentMdIsFree() {
        val result = FileClassifier.classify(".github/agents/reviewer.agent.md")
        assertEquals(CostLevel.FREE, result.cost)
    }

    fun testScopedInstructionsIsLow() {
        val result = FileClassifier.classify(".github/instructions/api.instructions.md")
        assertEquals(CostLevel.LOW, result.cost)
    }

    fun testWindsurfrulesIsHigh() {
        val result = FileClassifier.classify(".windsurfrules")
        assertEquals(CostLevel.HIGH, result.cost)
        assertEquals("Windsurf", result.tool)
    }

    fun testUnknownFileIsLow() {
        val result = FileClassifier.classify("random/file.txt")
        assertEquals(CostLevel.LOW, result.cost)
        assertEquals("Unknown", result.tool)
    }
}
