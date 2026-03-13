package com.wanderleyfa.contextoptimizer.scanner

import com.intellij.openapi.project.Project
import com.intellij.openapi.vfs.VfsUtil
import com.intellij.openapi.vfs.VfsUtilCore
import com.intellij.openapi.vfs.VirtualFile
import com.intellij.openapi.vfs.VirtualFileVisitor
import com.intellij.psi.search.FilenameIndex
import com.intellij.psi.search.GlobalSearchScope
import com.wanderleyfa.contextoptimizer.model.ContextFile

class ContextFileScanner(private val project: Project) {

    fun discover(): List<ContextFile> {
        val results = mutableListOf<ContextFile>()
        val seen = mutableSetOf<String>()
        val baseDir = project.baseDir ?: return emptyList()

        // 1. Search by filename
        for (fileName in CONTEXT_FILE_NAMES) {
            val files = FilenameIndex.getVirtualFilesByName(
                fileName,
                GlobalSearchScope.projectScope(project)
            )
            for (vFile in files) {
                val relativePath = VfsUtil.getRelativePath(vFile, baseDir) ?: continue
                if (relativePath in seen) continue
                if (shouldSkip(relativePath)) continue
                seen.add(relativePath)
                results.add(readContextFile(vFile, relativePath))
            }
        }

        // 2. Search in specific directories
        for (dirScan in CONTEXT_DIR_SCANS) {
            val dir = baseDir.findFileByRelativePath(dirScan.directory) ?: continue
            VfsUtilCore.visitChildrenRecursively(dir, object : VirtualFileVisitor<Any?>() {
                override fun visitFile(file: VirtualFile): Boolean {
                    if (file.name.endsWith(dirScan.extension)) {
                        val rel = VfsUtil.getRelativePath(file, baseDir) ?: return true
                        if (rel !in seen) {
                            seen.add(rel)
                            results.add(readContextFile(file, rel))
                        }
                    }
                    return true
                }
            })
        }

        // Sort by cost (HIGH first) and lines (most first)
        return results.sortedWith(
            compareBy<ContextFile> { it.cost.ordinal }
                .thenByDescending { it.lines }
        )
    }

    private fun readContextFile(vFile: VirtualFile, relativePath: String): ContextFile {
        val content = String(vFile.contentsToByteArray(), Charsets.UTF_8)
        val lines = content.lines().size
        val classification = FileClassifier.classify(relativePath)
        return ContextFile(
            path = relativePath,
            lines = lines,
            content = content,
            cost = classification.cost,
            tool = classification.tool,
            loading = classification.loading
        )
    }

    /**
     * Filters false positives (e.g., generic config.json not from an AI tool)
     */
    private fun shouldSkip(path: String): Boolean {
        val p = path.lowercase()
        // config.json is only relevant inside .continue/ or .augment/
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
