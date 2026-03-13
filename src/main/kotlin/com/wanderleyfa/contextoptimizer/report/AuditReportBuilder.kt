package com.wanderleyfa.contextoptimizer.report

import com.wanderleyfa.contextoptimizer.model.ContextFile
import com.wanderleyfa.contextoptimizer.model.CostLevel

object AuditReportBuilder {

    private const val TOKENS_PER_LINE = 30

    fun estimateTokens(lines: Int): Int = lines * TOKENS_PER_LINE

    fun build(files: List<ContextFile>, threshold: Int = 80): String {
        val totalHigh   = files.filter { it.cost == CostLevel.HIGH   }.sumOf { it.lines }
        val totalMedium = files.filter { it.cost == CostLevel.MEDIUM }.sumOf { it.lines }
        val totalLow    = files.filter { it.cost == CostLevel.LOW    }.sumOf { it.lines }
        val totalFree   = files.filter { it.cost == CostLevel.FREE   }.sumOf { it.lines }
        val totalAll    = files.sumOf { it.lines }

        return buildString {
            appendLine("## AI Context Audit Report")
            appendLine()
            appendLine("### Summary")
            appendLine("| Metric | Lines | ~Tokens |")
            appendLine("|---|---|---|")
            appendLine("| **AUTO-LOADED (every session)** | **$totalHigh** | **~${"%,d".format(estimateTokens(totalHigh))}** |")
            appendLine("| Medium (conditional) | $totalMedium | ~${"%,d".format(estimateTokens(totalMedium))} |")
            appendLine("| Scoped (applyTo) | $totalLow | ~${"%,d".format(estimateTokens(totalLow))} |")
            appendLine("| Lazy (on-demand) | $totalFree | ~${"%,d".format(estimateTokens(totalFree))} |")
            appendLine("| **Total** | **$totalAll** | **~${"%,d".format(estimateTokens(totalAll))}** |")
            appendLine()
            appendLine("### Inventory")
            appendLine("| File | Lines | ~Tokens | Cost | Tool | Loading |")
            appendLine("|------|-------|---------|------|------|---------|")
            for (f in files) {
                appendLine("| ${f.path} | ${f.lines} | ~${"%,d".format(estimateTokens(f.lines))} | ${f.cost.icon} ${f.cost.label} | ${f.tool} | ${f.loading} |")
            }

            if (totalHigh > threshold) {
                appendLine()
                appendLine("### ⚠️ Recommendations")
                appendLine()
                val highFiles = files.filter { it.cost == CostLevel.HIGH }
                appendLine("1. **Compact global file** — $totalHigh auto-loaded lines (~${"%,d".format(estimateTokens(totalHigh))} tokens) exceeds the ~$threshold-line target. Move details to scoped `.instructions.md` files.")
                if (highFiles.size > 1) {
                    appendLine("2. **Deduplicate** — ${highFiles.size} HIGH-cost files detected. Check for overlapping content between: ${highFiles.joinToString { it.path }}.")
                }

                val dupes = SimilarityUtils.findDuplicates(files)
                if (dupes.isNotEmpty()) {
                    appendLine()
                    appendLine("### 🔁 Content Similarity")
                    appendLine()
                    appendLine("| File A | File B | Similarity |")
                    appendLine("|--------|--------|------------|")
                    for (d in dupes) {
                        appendLine("| ${d.fileA} | ${d.fileB} | ${d.percent}% |")
                    }
                    appendLine()
                    appendLine("> Files with high similarity likely contain duplicated instructions. Consider creating a single source of truth.")
                }
            } else {
                appendLine()
                appendLine("### ✅ Context is well-optimized")
                appendLine()
                appendLine("Auto-loaded context ($totalHigh lines, ~${"%,d".format(estimateTokens(totalHigh))} tokens) is within the ~$threshold-line target.")
            }
        }
    }
}
