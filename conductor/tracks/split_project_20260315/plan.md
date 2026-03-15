# Implementation Plan: split_project_20260315 (DDD & Clean Architecture)

## Phase 1: Preparation and Environment Setup [checkpoint: cfac702]
- [x] Task: Create module directory structure (`modules/client`, `modules/server`, `modules/common`)
- [x] Task: Update `settings.gradle.kts` to include new modules
- [x] Task: Configure root `build.gradle.kts` for multi-project build
- [x] Task: Conductor - User Manual Verification 'Phase 1: Preparation and Environment Setup' (Protocol in workflow.md)

## Phase 2: Common Module Migration (Shared Kernel & Domain Base) [checkpoint: fca900c]
- [x] Task: Identify and move shared models/utilities to `modules/common/src/main/kotlin`
- [x] Task: Create Domain-Driven Design base classes (e.g., Entity, ValueObject, AggregateRoot) if necessary
- [x] Task: Update package names and imports as necessary
- [x] Task: Migrate relevant tests to `modules/common/src/test/kotlin`
- [x] Task: Conductor - User Manual Verification 'Phase 2: Common Module Migration' (Protocol in workflow.md)

## Phase 3: Server Module Migration (Domain & Infrastructure Layers) [checkpoint: f7bac7e]
- [x] Task: Move Longhorn service logic to `modules/server/src/main/kotlin`
- [x] Task: Apply DDD patterns to organize `server` code (e.g., domain, infrastructure, application layers)
- [x] Task: Update dependencies to include `common` module
- [x] Task: Migrate relevant tests to `modules/server/src/test/kotlin`
- [x] Task: Conductor - User Manual Verification 'Phase 3: Server Module Migration' (Protocol in workflow.md)

## Phase 4: Client Module Migration (Presentation Layer) [checkpoint: f0a4057]
- [x] Task: Move TUI logic to `modules/client/src/main/kotlin`
- [x] Task: Apply Clean Architecture principles to the TUI (e.g., UI, Use Case layers)
- [x] Task: Update dependencies to include `common` and `server` modules
- [x] Task: Migrate relevant tests to `modules/client/src/test/kotlin`
- [x] Task: Conductor - User Manual Verification 'Phase 4: Client Module Migration' (Protocol in workflow.md)

## Phase 5: Integration and Final Verification
- [x] Task: Remove old `src/` directory from the root
- [x] Task: Verify the entire project build and run all tests
- [~] Task: Manually verify the TUI application launches and functions correctly
- [ ] Task: Conductor - User Manual Verification 'Phase 5: Integration and Final Verification' (Protocol in workflow.md)
