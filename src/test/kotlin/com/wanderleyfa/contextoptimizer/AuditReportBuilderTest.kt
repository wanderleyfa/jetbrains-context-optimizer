package com.wanderleyfa.contextoptimizer

import com.intellij.testFramework.fixtures.BasePlatformTestCase
import com.wanderleyfa.contextoptimizer.model.ContextFile
import com.wanderleyfa.contextoptimizer.model.CostLevel
import com.wanderleyfa.contextoptimizer.report.AuditReportBuilder

class AuditReportBuilderTest : BasePlatformTestCase() {

    fun testReportContainsTokenEstimates() {
        val files = listOf(
            ContextFile(".github/copilot-instructions.md", 50, "", CostLevel.HIGH, "Copilot", "Every interaction")
        )
        val report = AuditReportBuilder.build(files)
        assertTrue(report.contains("~Tokens"))
        // Check for 1,500 or 1.500 depending on locale
        assertTrue(report.contains("1,500") || report.contains("1.500"))
    }

    fun testReportShowsWellOptimizedWhenUnderThreshold() {
        val files = listOf(
            ContextFile(".github/copilot-instructions.md", 30, "", CostLevel.HIGH, "Copilot", "Every interaction")
        )
        val report = AuditReportBuilder.build(files)
        assertTrue(report.contains("well-optimized"))
    }
}
