package com.wanderleyfa.contextoptimizer

import com.intellij.testFramework.fixtures.BasePlatformTestCase
import com.wanderleyfa.contextoptimizer.model.CostLevel
import com.wanderleyfa.contextoptimizer.scanner.FileClassifier

class FileClassifierTest : BasePlatformTestCase() {

    fun testCopilotInstructionsIsHigh() {
        val result = FileClassifier.classify(".github/copilot-instructions.md")
        assertNotNull(result)
        assertEquals(CostLevel.HIGH, result?.cost)
        assertEquals("Copilot", result?.tool)
    }

    fun testClaudeMdIsHigh() {
        val result = FileClassifier.classify("CLAUDE.md")
        assertNotNull(result)
        assertEquals(CostLevel.HIGH, result?.cost)
        assertEquals("Claude Code", result?.tool)
    }

    fun testAgentMdIsFree() {
        val result = FileClassifier.classify(".github/agents/reviewer.agent.md")
        assertNotNull(result)
        assertEquals(CostLevel.FREE, result?.cost)
    }

    fun testScopedInstructionsIsLow() {
        val result = FileClassifier.classify(".github/instructions/api.instructions.md")
        assertNotNull(result)
        assertEquals(CostLevel.LOW, result?.cost)
    }

    fun testWindsurfrulesIsHigh() {
        val result = FileClassifier.classify(".windsurfrules")
        assertNotNull(result)
        assertEquals(CostLevel.HIGH, result?.cost)
        assertEquals("Windsurf", result?.tool)
    }

    fun testUnknownFileIsNull() {
        val result = FileClassifier.classify("random/file.txt")
        assertNull(result)
    }

    fun testConfigJsonFalsePositive() {
        // config.json should be null if not in a known AI directory
        assertNull(FileClassifier.classify("config.json"))
        assertNull(FileClassifier.classify("src/config.json"))
        
        // but not null if in .continue/
        assertNotNull(FileClassifier.classify(".continue/config.json"))
    }
}
