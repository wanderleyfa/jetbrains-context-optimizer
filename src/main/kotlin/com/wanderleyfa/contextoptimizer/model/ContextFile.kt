package com.wanderleyfa.contextoptimizer.model

data class ContextFile(
    val path: String,
    val lines: Int,
    val content: String,
    val cost: CostLevel,
    val tool: String,
    val loading: String
)
