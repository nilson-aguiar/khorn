# Product Guidelines: khorn

## Prose Style
- **Concise & Technical:** All UI text, tooltips, and documentation should be direct, short, and use technical terminology appropriate for Kubernetes administrators.
- **Supportive but Efficient:** Provide clear, actionable feedback without unnecessary conversational filler.

## UX Principles
- **Keyboard First:** All functionality must be accessible via keyboard shortcuts and arrow-key navigation in both TUI and Desktop clients. Ensure a fast, efficient workflow for power users.
- **State Clarity:** The UI should always clearly indicate the current state (e.g., "Loading...", "PVC Selected: [Name]", "Namespace: [NS]"). The user must never be in doubt about the current context or operation progress.
- **Immediate Feedback:** Provide visual cues (e.g., status bar updates, color changes) for every user action to ensure the application feels responsive.

## Error Handling Philosophy
- **Technical Details:** When an error occurs (e.g., API failure, connection issue), display detailed technical information to help the user troubleshoot the root cause.
- **Actionable Advice:** Whenever possible, accompany technical error messages with a brief suggestion for resolution (e.g., "Check kubeconfig permissions").

## Terminal Aesthetics
- **Unified Look:** The UI must strictly adhere to a terminal-inspired look and feel across all platforms (TUI and Desktop).
- **Modern Unicode:** Utilize Unicode and box-drawing characters (e.g., `┌`, `─`, `┐`, `│`, `└`, `┘`) to create a structured and modern-looking interface.
- **Color-Coded Status:** Use ANSI colors strategically to highlight resource status (e.g., Green for Healthy/Ready, Yellow for Warning, Red for Error) and to emphasize selected items or primary actions.
- **Layout Consistency:** Maintain a consistent layout structure (e.g., Header, Main Content Area, Status Bar) across all views to reduce cognitive load.
- **Monospace Everywhere:** Use monospaced fonts for all UI text.
- **ANSI Palette:** Use a restricted color palette inspired by standard terminal colors.
