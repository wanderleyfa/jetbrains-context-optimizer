package com.wanderleyfa.contextoptimizer.report

import com.wanderleyfa.contextoptimizer.model.ContextFile
import com.wanderleyfa.contextoptimizer.model.CostLevel

data class DuplicatePair(val fileA: String, val fileB: String, val percent: Int)

object SimilarityUtils {

    private const val SIMILARITY_THRESHOLD = 0.4
    private const val MIN_CONTENT_LENGTH = 20

    /** Compute bigram set for a string (lowercased, whitespace-normalized). */
    private fun bigrams(text: String): Set<String> {
        if (text.length < 2) return emptySet()
        val normalized = text.lowercase().replace(Regex("\\s+"), " ").trim()
        if (normalized.length < 2) return emptySet()

        val set = HashSet<String>(normalized.length)
        for (i in 0 until normalized.length - 1) {
            set.add(normalized.substring(i, i + 2))
        }
        return set
    }

    /** Dice coefficient: 2 * |A ∩ B| / (|A| + |B|). Returns 0.0–1.0. */
    fun similarity(a: String, b: String): Double {
        if (a == b) return 1.0
        val setA = bigrams(a)
        val setB = bigrams(b)

        if (setA.isEmpty() || setB.isEmpty()) {
            return if (setA.isEmpty() && setB.isEmpty()) 1.0 else 0.0
        }

        val intersection = if (setA.size < setB.size) {
            setA.count { it in setB }
        } else {
            setB.count { it in setA }
        }

        return (2.0 * intersection) / (setA.size + setB.size)
    }

    /** Find pairs of HIGH-cost files with >40% content similarity. */
    fun findDuplicates(files: List<ContextFile>): List<DuplicatePair> {
        val highFiles = files.filter {
            it.cost == CostLevel.HIGH && it.content.length >= MIN_CONTENT_LENGTH
        }

        val pairs = mutableListOf<DuplicatePair>()
        for (i in highFiles.indices) {
            val fileA = highFiles[i]
            val bigramsA = bigrams(fileA.content)

            for (j in i + 1 until highFiles.size) {
                val fileB = highFiles[j]
                val score = computeSimilarityWithBigrams(bigramsA, bigrams(fileB.content))

                if (score > SIMILARITY_THRESHOLD) {
                    pairs.add(DuplicatePair(fileA.path, fileB.path, (score * 100).toInt()))
                }
            }
        }
        return pairs.sortedByDescending { it.percent }
    }

    private fun computeSimilarityWithBigrams(setA: Set<String>, setB: Set<String>): Double {
        if (setA.isEmpty() || setB.isEmpty()) {
            return if (setA.isEmpty() && setB.isEmpty()) 1.0 else 0.0
        }
        val intersection = if (setA.size < setB.size) {
            setA.count { it in setB }
        } else {
            setB.count { it in setA }
        }
        return (2.0 * intersection) / (setA.size + setB.size)
    }
}
