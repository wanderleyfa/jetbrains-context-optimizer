package com.wanderleyfa.contextoptimizer.report

import com.wanderleyfa.contextoptimizer.model.ContextFile
import com.wanderleyfa.contextoptimizer.model.CostLevel

data class DuplicatePair(val fileA: String, val fileB: String, val percent: Int)

object SimilarityUtils {

    /** Compute bigram set for a string (lowercased, whitespace-normalized). */
    private fun bigrams(text: String): Set<String> {
        val normalized = text.lowercase().replace(Regex("\\s+"), " ").trim()
        val set = mutableSetOf<String>()
        for (i in 0 until normalized.length - 1) {
            set.add(normalized.substring(i, i + 2))
        }
        return set
    }

    /** Dice coefficient: 2 * |A ∩ B| / (|A| + |B|). Returns 0.0–1.0. */
    fun similarity(a: String, b: String): Double {
        val setA = bigrams(a)
        val setB = bigrams(b)
        if (setA.isEmpty() && setB.isEmpty()) return 1.0
        if (setA.isEmpty() || setB.isEmpty()) return 0.0
        val intersection = setA.count { it in setB }
        return (2.0 * intersection) / (setA.size + setB.size)
    }

    /** Find pairs of HIGH-cost files with >40% content similarity. */
    fun findDuplicates(files: List<ContextFile>): List<DuplicatePair> {
        val highFiles = files.filter { it.cost == CostLevel.HIGH && it.content.isNotEmpty() }
        val pairs = mutableListOf<DuplicatePair>()
        for (i in highFiles.indices) {
            for (j in i + 1 until highFiles.size) {
                val score = similarity(highFiles[i].content, highFiles[j].content)
                if (score > 0.4) {
                    pairs.add(DuplicatePair(highFiles[i].path, highFiles[j].path, (score * 100).toInt()))
                }
            }
        }
        return pairs.sortedByDescending { it.percent }
    }
}
