# AI Context Optimizer Changelog

## [0.1.0]
### Added
- **Universal AI Context Audit**: Support for 15+ AI tools including GitHub Copilot, Claude Code, Gemini, Cursor, Windsurf, Aider, and more.
- **Token Estimation Engine**: Real-time calculation of auto-loaded tokens (~30 tokens/line) to help reduce LLM latency and costs.
- **Cost Classification**: Automatic categorization of context files into HIGH (auto-loaded), MEDIUM (conditional), LOW (scoped), and FREE (on-demand) levels.
- **Content Similarity Detection**: Identifies duplicated instructions across different AI tools using the Dice coefficient.
- **Universal Chat Support**: "Copy Report" feature to easily share audit data with any AI chat (Copilot, Cody, Tabnine, etc.).
- **Interactive Tool Window**: Dedicated panel in the bottom bar for real-time project scanning and inventory.
- **Tools Menu Integration**: Quick access to Run Audit, Project Scaffolding (/init), and Help directly from the main menu.
- **Project Scaffolding**: Detects project tech stack (Java, Kotlin, JS/TS, Python, Rust, Go) and generates optimized starter context files.
- **Privacy-First Design**: 100% local analysis with zero network requests and no data collection.
