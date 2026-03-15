# Specification: Desktop Client and CMP Migration

## Overview
This track involves a significant architectural refactoring of the `khorn` application to support multiple client platforms, starting with a Compose for Desktop client. The goal is to migrate existing TUI logic into a shared UI module and introduce a new `client-desktop` module using Compose Multiplatform (CMP).

## Functional Requirements
1.  **Shared UI Module:** Create a new module (`modules/ui-common`) that contains platform-agnostic UI state, navigation logic, and shared Composable components.
2.  **Compose Multiplatform Integration:** Configure the project to use Compose Multiplatform (CMP) to facilitate code sharing between the Desktop client and a future TUI client.
3.  **Desktop Client Module:** Create a new `modules/client-desktop` module that implements a Desktop application using CMP.
4.  **TUI-like UI Aesthetic:** The desktop application should feature a custom theme and components that mimic the Terminal/TUI aesthetic (e.g., monospace fonts, terminal-inspired colors, keyboard-driven navigation).
5.  **Feature Parity (MVP):** The `client-desktop` module must implement the following features:
    - Namespace selection.
    - PVC browsing and selection.
    - Snapshot and Backup viewing.
    - Snapshot restore workflow.
6.  **Platform Support:** The desktop client should target macOS and Linux.

## Non-Functional Requirements
- **Maintainability:** Clear separation between platform-specific UI rendering and shared UI logic.
- **Extensibility:** The architecture should easily allow for a future TUI module to share the same `ui-common` logic.

## Acceptance Criteria
- [ ] `modules/ui-common` module created and contains core UI state and navigation logic.
- [ ] `modules/client-desktop` module created and can be built/run on macOS and Linux.
- [ ] Desktop UI successfully mimics the TUI style.
- [ ] Users can perform the full "Guided Restore" workflow in the Desktop application.
- [ ] Project build system (Gradle) is updated to support CMP and the new module structure.

## Out of Scope
- A fully functional TUI module (this will be a future track).
- Native desktop features (e.g., system notifications, complex menu bars) beyond the TUI aesthetic.
