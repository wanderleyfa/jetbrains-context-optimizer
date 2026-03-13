package com.wanderleyfa.contextoptimizer.scanner

import com.intellij.openapi.project.Project
import com.intellij.openapi.project.guessProjectDir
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
        val baseDir = project.guessProjectDir() ?: return emptyList()

        // 1. Search by filename
        for (fileName in CONTEXT_FILE_NAMES) {
            val files = FilenameIndex.getVirtualFilesByName(
                fileName,
                GlobalSearchScope.projectScope(project)
            )
            for (vFile in files) {
                processFile(vFile, baseDir, seen, results)
            }
        }

        // 2. Search in specific directories
        for (dirScan in CONTEXT_DIR_SCANS) {
            val dir = baseDir.findFileByRelativePath(dirScan.directory) ?: continue
            VfsUtilCore.visitChildrenRecursively(dir, object : VirtualFileVisitor<Any?>() {
                override fun visitFile(file: VirtualFile): Boolean {
                    if (file.name.endsWith(dirScan.extension)) {
                        processFile(file, baseDir, seen, results)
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

    private fun processFile(
        vFile: VirtualFile,
        baseDir: VirtualFile,
        seen: MutableSet<String>,
        results: MutableList<ContextFile>
    ) {
        val relativePath = VfsUtil.getRelativePath(vFile, baseDir) ?: return
        if (relativePath in seen) return

        val classification = FileClassifier.classify(relativePath) ?: return

        seen.add(relativePath)
        results.add(readContextFile(vFile, relativePath, classification))
    }

    private fun readContextFile(
        vFile: VirtualFile,
        relativePath: String,
        classification: Classification
    ): ContextFile {
        val content = String(vFile.contentsToByteArray(), Charsets.UTF_8)
        val lines = content.lines().size
        return ContextFile(
            path = relativePath,
            lines = lines,
            content = content,
            cost = classification.cost,
            tool = classification.tool,
            loading = classification.loading
        )
    }
}
