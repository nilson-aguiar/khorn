# Implementation Plan: fix_focus_ui_color_20260315

## Phase 1: Update Documentation
Update the project documentation to reflect the removal of Mosaic (TUI) and focus on the Desktop client (Compose).

- [x] Task: Update `tech-stack.md` and `product.md`.
- [x] Task: Conductor - User Manual Verification 'Phase 1: Update Documentation'

## Phase 2: Fix Focus Infrastructure [checkpoint: c4d8f98]
The objective of this phase is to fix the underlying focus state logic and theme.

- [x] Task: Define `tertiary` color in `Theme.kt`.
- [x] Task: Implement `resetFocus()` in `GlobalUIState.kt`.
- [x] Task: Update `NavigationController` to reset focus on transitions.
- [x] Task: Conductor - User Manual Verification 'Phase 2: Fix Focus Infrastructure'

## Phase 3: Implement Keyboard Handling in KhornApp [checkpoint: e1d9c36]
Implement standard Compose keyboard handling to replace the Mosaic-specific logic.

- [x] Task: Add `onKeyEvent` handling to `KhornApp.kt`.
- [x] Task: Map keyboard events to `GlobalUIState` actions.
- [x] Task: Conductor - User Manual Verification 'Phase 3: Implement Keyboard Handling'

## Phase 4: Final Verification & Cleanup [checkpoint: aea8e5a]
Ensure all views are consistent and the implementation is clean.

- [x] Task: Perform a final run-through of the Desktop application.
- [x] Task: Refactor any redundant focus-handling logic.
- [x] Task: Conductor - User Manual Verification 'Phase 4: Final Verification & Cleanup'
