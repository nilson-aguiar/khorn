# Specification: Project Rename to 'khorn'

## Overview
This track aims to rename the application from "Longhorn TUI" (or "longhorn-tui") to "khorn" across all layers of the project, including the user interface, documentation, build system configuration, and source code packages. The goal is to establish a more concise and catchy brand identity.

## Functional Requirements
- **UI Rebranding:**
    - Update the main window title, headers, and all in-app text references to "khorn".
    - Update any help or 'About' information to reflect the new name.
    - If a splash screen or banner exists, update it to 'khorn'.
- **Source Code Refactoring:**
    - Rename Kotlin packages from `io.nilsonaguiar.longhorn` to `io.nilsonaguiar.khorn` across all modules (`client`, `server`, `common`).
    - Update all import statements to reflect the new package structure.
- **Build System Updates:**
    - Update `settings.gradle.kts` to change the project name to `khorn`.
    - Update `build.gradle.kts` files in all modules to reflect the name change if necessary.
- **Documentation Update:**
    - Perform a global search and replace of "Longhorn TUI" and "longhorn-tui" with "khorn" in `README.md`.
    - Update all Conductor project documentation (`product.md`, `tech-stack.md`, `index.md`, etc.) to use the new name.

## Non-Functional Requirements
- **Build Integrity:** The project must build successfully using `./gradlew build` after all changes.
- **Functional Parity:** The application's behavior must remain unchanged except for the naming.
- **Test Integrity:** All existing unit tests must be updated to the new package names and pass.

## Acceptance Criteria
- [ ] Running the TUI shows "khorn" in the title/header.
- [ ] `README.md` and all `conductor/` files refer to the project as "khorn".
- [ ] Source files are located in the `io/nilsonaguiar/khorn/` directory structure.
- [ ] `./gradlew tasks` or similar shows the project as `khorn`.
- [ ] All tests pass.

## Out of Scope
- Changing the underlying logic or adding new features.
- Modifying external dependencies (Fabric8, Mosaic, etc.).
- Renaming existing Kubernetes resources (e.g., Longhorn custom resources) as they are external to this project's name.
