# Implementation Plan: Project Rename to 'khorn'

## Phase 1: Build System and Configuration [checkpoint: 9063337]
- [x] Task: Update project name in `settings.gradle.kts` to 'khorn'
- [x] Task: Update any occurrences of 'longhorn-tui' in `build.gradle.kts` files across all modules
- [x] Task: Update Gradle wrapper or other build-related files containing 'longhorn-tui'
- [x] Task: Conductor - User Manual Verification 'Phase 1: Build System and Configuration' (Protocol in workflow.md)

## Phase 2: Source Code Package Refactoring [checkpoint: 90e4a37]
- [x] Task: Refactor `modules/common` package structure from `io.nilsonaguiar.longhorn` to `io.nilsonaguiar.khorn`
    - [x] Rename directories
    - [x] Update package declarations
- [x] Task: Refactor `modules/server` package structure from `io.nilsonaguiar.longhorn` to `io.nilsonaguiar.khorn`
    - [x] Rename directories
    - [x] Update package declarations
- [x] Task: Refactor `modules/client` package structure from `io.nilsonaguiar.longhorn` to `io.nilsonaguiar.khorn`
    - [x] Rename directories
    - [x] Update package declarations
- [x] Task: Update all imports across the project to reflect the new package name `io.nilsonaguiar.khorn`
- [x] Task: Verify all existing tests pass with the new package structure
- [x] Task: Conductor - User Manual Verification 'Phase 2: Source Code Package Refactoring' (Protocol in workflow.md)

## Phase 3: UI and String Updates (TDD) [checkpoint: 89ea649]
- [x] Task: Write failing tests in `modules/client` that expect the UI to display 'khorn'
- [x] Task: Update UI headers, titles, and text strings in `modules/client` to 'khorn'
- [x] Task: Update any other string constants or about information in the codebase
- [x] Task: Verify all UI-related tests pass
- [x] Task: Conductor - User Manual Verification 'Phase 3: UI and String Updates' (Protocol in workflow.md)

## Phase 4: Documentation and Final Cleanup [checkpoint: 7e9a12c]
- [x] Task: Update `README.md` with the new project name and any necessary links/instructions
- [x] Task: Update all Conductor project documentation in `conductor/` to reflect the name 'khorn'
- [x] Task: Final project-wide search for 'longhorn-tui' and 'Longhorn TUI' to ensure complete removal
- [x] Task: Conductor - User Manual Verification 'Phase 4: Documentation and Final Cleanup' (Protocol in workflow.md)
