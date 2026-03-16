# Implementation Plan: Fix Scrollable Area Arrow Key Navigation

## Phase 1: Research and Analysis
- [ ] Task: Analyze current `ScrollableMainArea` and `GlobalUIState` logic for offset management.
- [ ] Task: Identify how arrow key events are currently handled in `KhornApp` and passed to views.
- [ ] Task: Conductor - User Manual Verification 'Phase 1: Research and Analysis' (Protocol in workflow.md)

## Phase 2: Reproduce with Failing Tests
- [ ] Task: Create a reproduction test case in `ViewLogicTest.kt` or a new test file that demonstrates the viewport not following selection.
- [ ] Task: Conductor - User Manual Verification 'Phase 2: Reproduce with Failing Tests' (Protocol in workflow.md)

## Phase 3: Implementation
- [ ] Task: Update `GlobalUIState` or `ScrollableMainArea` logic to recalculate the offset based on the current selection.
- [ ] Task: Ensure the logic handles both top and bottom boundary scrolling.
- [ ] Task: Verify the fix with the tests created in Phase 2.
- [ ] Task: Conductor - User Manual Verification 'Phase 3: Implementation' (Protocol in workflow.md)

## Phase 4: Integration and Final Verification
- [ ] Task: Manually verify the fix across different views (Namespaces, PVCs, etc.).
- [ ] Task: Ensure no regressions in mouse-based scrolling or other navigation shortcuts.
- [ ] Task: Conductor - User Manual Verification 'Phase 4: Integration and Final Verification' (Protocol in workflow.md)
