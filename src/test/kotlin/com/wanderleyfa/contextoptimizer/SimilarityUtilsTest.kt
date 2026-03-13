package com.wanderleyfa.contextoptimizer

import com.intellij.testFramework.fixtures.BasePlatformTestCase
import com.wanderleyfa.contextoptimizer.model.ContextFile
import com.wanderleyfa.contextoptimizer.model.CostLevel
import com.wanderleyfa.contextoptimizer.report.SimilarityUtils

class SimilarityUtilsTest : BasePlatformTestCase() {

    fun testIdenticalTextsHave100PercentSimilarity() {
        val text = "always use typescript strict mode"
        val score = SimilarityUtils.similarity(text, text)
        assertEquals(1.0, score, 0.01)
    }

    fun testCompletelyDifferentTextsHaveLowSimilarity() {
        val score = SimilarityUtils.similarity("abc def", "xyz uvw")
        assertTrue(score < 0.2)
    }

    fun testFindDuplicatesReturnsPairsAbove40PercentThreshold() {
        val files = listOf(
            ContextFile(".github/copilot-instructions.md", 10, "always use typescript strict mode", CostLevel.HIGH, "Copilot", "Every interaction"),
            ContextFile("CLAUDE.md", 10, "always use typescript strict mode and more", CostLevel.HIGH, "Claude Code", "Every session"),
        )
        val dupes = SimilarityUtils.findDuplicates(files)
        assertTrue(dupes.isNotEmpty())
    }
}
