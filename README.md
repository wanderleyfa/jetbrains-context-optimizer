**🌐 Languages:** [English](#english) | [Português Brasileiro](#pt-br) | [Español](#es)

---

# <a id="english"></a>AI Context Optimizer (JetBrains Plugin)

> **Privacy & Security:** This plugin runs entirely locally. It makes **zero network requests**, does not collect telemetry, and does not persist any data outside your project. File contents are read from the local filesystem via IntelliJ Virtual File System (VFS). Analysis features requiring AI (`/optimize`, `/compare`) are optional and depend on the JetBrains AI Assistant API if enabled. No data leaves your machine through this plugin.

## What it does

<!-- Plugin description -->
<h3>Stop Wasting AI Tokens! 🚀</h3>

<p><b>AI Context Optimizer</b> helps you identify and reduce the "hidden costs" of your AI coding sessions. Every interaction with tools like Copilot, Claude, or Cursor starts by loading your context files. If these files are bloated or duplicated, you are burning tokens on every message.</p>

<b>Key Features:</b>
<ul>
    <li>🔍 <b>Multi-Tool Audit:</b> Scans for instructions and rules from 15+ AI tools (GitHub Copilot, Claude Code, Gemini, Cursor, Windsurf, Aider, Continue, Cline, and more).</li>
    <li>📊 <b>Token Estimation:</b> Real-time visibility into how many tokens your auto-loaded files are consuming (~30 tokens/line).</li>
    <li>🔴 <b>Cost Classification:</b> Automatically identifies HIGH-cost files that impact every single message vs. LOW-cost scoped rules.</li>
    <li>🔁 <b>Similarity Detection:</b> Flags duplicated instructions across different files using the Dice coefficient to help you create a single source of truth.</li>
    <li>📋 <b>Universal Chat Support:</b> Use the <b>"Copy Report"</b> button to easily paste your context audit into <b>GitHub Copilot, Cody, Tabnine</b>, or any other AI chat installed in your IDE.</li>
    <li>🛠️ <b>Project Scaffolding:</b> Generate optimized starter context files (<code>/init</code>) based on your project's tech stack (Java, Kotlin, JS/TS, Python, Rust, Go, etc.).</li>
    <li>🔒 <b>Privacy First:</b> Runs 100% locally. No data collection, no telemetry, and zero network requests.</li>
</ul>

<p><b>How to use:</b><br>
1. Go to <b>Tools → AI Context Optimizer → Run Audit</b> (or open the Tool Window in the bottom panel).<br>
2. The plugin will automatically open the audit panel and scan your project.<br>
3. View the token distribution and use the <b>"Copy Report"</b> button to send the data to your favorite AI chat.
</p>

<i>Optimize your context, reduce latency, and save tokens!</i>
<!-- Plugin description end -->

## The Problem

Every AI-powered coding session starts by loading context files (`copilot-instructions.md`, `CLAUDE.md`, `GEMINI.md`, `.cursorrules`, etc.). If these files are bloated, duplicated, or poorly structured, you're paying extra tokens on **every single interaction** — before you even ask a question.

## Quick Start

> **1.** Open your project in any JetBrains IDE (IntelliJ, WebStorm, PyCharm, etc.)
>
> **2.** Go to **View → Tool Windows → AI Context Optimizer**
>
> **3.** Click **"Run Audit"** to scan your workspace.
> 
> **4.** Click **"Copy Report"** and paste it into **GitHub Copilot** or any other chat to get AI-powered optimization advice.

### `/audit` — See What You're Spending

Accessible via **Tools → AI Context Optimizer → Run Audit**. This command automatically opens the Tool Window in the bottom panel and triggers a full workspace scan. Returns a full inventory of every AI context file, classified by cost level with line counts.

### `/init` — Scaffold Your Context

Accessible via **Tools → AI Context Optimizer → Init Context Files**. Reads your `build.gradle.kts`, `pom.xml`, `package.json`, `pyproject.toml`, `Cargo.toml`, or `go.mod` to detect your stack and generates a starter `.github/copilot-instructions.md`.

## Supported Files

| Tool                 | Files Detected                                                           |
| -------------------- | ------------------------------------------------------------------------ |
| **GitHub Copilot**   | `copilot-instructions.md`, `.instructions.md`, `.agent.md`, `.prompt.md` |
| **Claude Code**      | `CLAUDE.md`, `AGENTS.md`, `MEMORY.md`, `hooks.json`                      |
| **Gemini**           | `GEMINI.md`, `settings.json`                                             |
| **Cursor**           | `.cursorrules`, `.cursor/rules/*.mdc`                                    |
| **Windsurf**         | `.windsurfrules`                                                         |
| **Aider**            | `.aider.conf.yml`, `.aiderignore`                                        |
| **Continue.dev**     | `.continuerules`, `.continue/config.json`, `.continue/rules/*.md`        |
| **Cline**            | `.clinerules`, `.cline/settings.json`, `.cline/rules/*.md`               |
| **Amazon Q**         | `.q/rules/*.md`                                                          |
| **Tabnine**          | `.tabnine.json`                                                          |
| **Sourcegraph Cody** | `.cody/cody.json`, `.cody/rules/*.md`                                    |
| **Augment**          | `.augment/config.json`, `.augment/rules/*.md`                            |
| **Sourcery**         | `.sourcery.yaml`                                                         |
| **Devin**            | `.devin/guidelines.md`, `.devin/rules/*.md`                              |
| **SpecKit**          | `constitution.md`, templates                                             |

## Cost Classification

| Level         | Meaning                  | Impact                              |
| ------------- | ------------------------ | ----------------------------------- |
| 🔴 **HIGH**   | Loaded every interaction | Tokens spent on every message       |
| 🟡 **MEDIUM** | Loaded conditionally     | Tokens spent in specific modes      |
| 🟢 **LOW**    | Scoped with `applyTo`    | Tokens spent only on matching files |
| ⚪ **FREE**   | On-demand only           | Zero cost until explicitly invoked  |

## Commands (Tools Menu)

| Action              | What it does                                                       |
| ------------------- | ------------------------------------------------------------------ |
| **Run Audit**       | Full audit report with line counts, token estimates and costs      |
| **Optimize (AI)**   | Detailed file-by-file optimization plan (requires AI Assistant)    |
| **Compare**         | Before/after projection without applying changes (requires AI)     |
| **Init**            | Scaffold context files from your project metadata                  |
| **Show Help**       | Show available commands and usage                                  |

## Settings

| Setting           | Default | Description                                                                         |
| ----------------- | ------- | ----------------------------------------------------------------------------------- |
| `Line Threshold`  | `80`    | Max recommended lines for auto-loaded files. Configurable in the Tool Window.       |

## Features

- **Token estimation** — every file shows approximate token cost (~30 tokens/line)
- **Content similarity detection** — flags HIGH-cost files with >40% overlap (Dice coefficient)
- **Integrated Tool Window** — interactive table with real-time audit results
- **Project scaffolding** — `/init` detects your tech stack and generates optimized templates
- **Cross-IDE Support** — works on IntelliJ, WebStorm, PyCharm, GoLand, Rider, and more

## Requirements

- JetBrains IDE 2024.1+ (Community or Ultimate)
- Java 17+

## License

[MIT](LICENSE)

---

# <a id="pt-br"></a>🇧🇷 AI Context Optimizer (Plugin JetBrains)

> **Privacidade & Segurança:** Este plugin é executado inteiramente localmente. Faz **zero requisições de rede**, não coleta telemetria e não persiste nenhum dado fora do seu projeto. Os conteúdos dos arquivos são lidos do sistema de arquivos local via IntelliJ VFS. Funcionalidades que requerem IA (`/optimize`, `/compare`) são opcionais e dependem do JetBrains AI Assistant se ativado. Nenhum dado sai da máquina através deste plugin.

## O que faz

AI Context Optimizer é um **Plugin para a Plataforma IntelliJ** que analisa estaticamente arquivos de contexto de IA em 15+ ferramentas — GitHub Copilot, Claude Code, Gemini, Cursor, Windsurf, Aider, Continue, Cline, Amazon Q, Tabnine, Cody, Augment, Sourcery, Devin e SpecKit. Ele escaneia seu projeto em busca de arquivos de instrução, regras e configuração que são auto-carregados por essas ferramentas, classifica cada um por **frequência de carregamento** e **custo de token** (HIGH / MEDIUM / LOW / FREE), e produz um relatório de auditoria em uma Tool Window dedicada.

## Início Rápido

> **1.** Abra seu projeto em qualquer IDE JetBrains (IntelliJ, WebStorm, PyCharm, etc.)
>
> **2.** Vá em **View → Tool Windows → AI Context Optimizer**
>
> **3.** Clique em **"Run Audit"** para escanear seu workspace.
>
> **4.** Clique em **"Copy Report"** e cole no **GitHub Copilot** ou qualquer outro chat para obter recomendações de otimização via IA.

## Comandos (Menu Tools)

| Ação                | O que faz                                                                      |
| ------------------- | ------------------------------------------------------------------------------ |
| **Run Audit**       | Relatório de auditoria com contagens de linhas, estimativas de tokens e custos |
| **Optimize (AI)**   | Plano de otimização detalhado (requer AI Assistant)                            |
| **Compare**         | Projeção antes/depois sem aplicar alterações (requer AI)                       |
| **Init**            | Cria arquivos de contexto a partir dos metadados do projeto                    |
| **Show Help**       | Mostra comandos disponíveis e uso                                              |

## Requisitos

- IDE JetBrains 2024.1+ (Community ou Ultimate)
- Java 17+

---

# <a id="es"></a>🇪🇸 AI Context Optimizer (Plugin JetBrains)

> **Privacidad y Seguridad:** Este plugin se ejecuta completamente localmente. Realiza **cero solicitudes de red**, no recopila telemetría y no persiste ningún dato fuera de su proyecto. Los contenidos de los archivos se leen del sistema de archivos local a través de IntelliJ VFS. Las funciones que requieren IA (`/optimize`, `/compare`) son opcionales y dependen de JetBrains AI Assistant si está habilitado. Ningún dato sale de su máquina a través de este plugin.

## Qué hace

AI Context Optimizer es un **Plugin de la Plataforma IntelliJ** que analiza estáticamente archivos de contexto de IA en 15+ herramientas. Escanea su proyecto en busca de archivos de instrucción, reglas y configuración que se cargan automáticamente, los clasifica por costo de tokens y genera un informe de auditoría en una Tool Window dedicada.

## Inicio Rápido

> **1.** Abra su proyecto en cualquier IDE de JetBrains.
>
> **2.** Vaya a **View → Tool Windows → AI Context Optimizer**.
>
> **3.** Haga clic en **"Run Audit"** para ver el análisis de tokens.

## Requisitos

- IDE de JetBrains 2024.1+
- Java 17+
