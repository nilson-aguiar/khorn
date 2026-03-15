# Track Specification: split_project_20260315

## Overview
This track aims to split the `longhorn-tui` project into three logically separated submodules: `client`, `server`, and `common`. The goal is to enforce a clean architecture where the TUI logic (`client`), the core service logic (`server`), and shared data models/utilities (`common`) are clearly decoupled. While the communication remains in-process for now, the split should prepare the codebase for a potential distributed architecture in the future.

## Functional Requirements
- **Submodule Creation:** Create a nested structure under a `modules/` directory:
    - `modules/client`: TUI application logic (using Mosaic/Mordant).
    - `modules/server`: Longhorn management logic (using Fabric8 Kubernetes Client).
    - `modules/common`: Shared models, constants, and utility functions.
- **Dependency Management:**
    - `client` depends on `common` and `server`.
    - `server` depends on `common`.
    - `common` has no internal dependencies.
- **Build Configuration:** Use a single root `build.gradle.kts` file to manage the multi-project build configuration, including dependencies and plugins for all submodules.
- **Code Migration:** Move existing source files from `src/main/kotlin` to their respective new module directories.
- **Test Migration:** Ensure existing tests are moved to the correct module and continue to pass.

## Non-Functional Requirements
- **Clean Architecture:** Maintain a strict separation of concerns between the UI and the core service logic.
- **Build Performance:** The multi-project build should not significantly increase build times.
- **Code Coverage:** Maintain at least 70% code coverage across all new modules.

## Acceptance Criteria
- [ ] Project compiles successfully with the new multi-project structure.
- [ ] The TUI application (client) can still be launched and interact with the server logic.
- [ ] All existing tests pass in their new module locations.
- [ ] `settings.gradle.kts` correctly includes the new modules.
- [ ] Root `build.gradle.kts` manages dependencies for all submodules.

## Out of Scope
- Implementing network-based communication (gRPC/REST) between client and server.
- Adding new features to the TUI or Longhorn service logic during the split.
