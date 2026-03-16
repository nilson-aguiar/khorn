# Specification: K9s-inspired UI Layout

## Overview
This track implements a global shell layout for `khorn` that mimics the efficient, terminal-inspired design of `k9s`. The layout consists of a persistent Header for navigation information, a main scrollable area for resource listings (Table/Grid), and a Footer for keyboard shortcuts.

## Functional Requirements
- **Global Shell Implementation**: A unified container that wraps all application views.
- **Navigation Header**:
    - Display the current Kubernetes Context and Namespace.
    - Display Breadcrumbs to show the current navigation path (e.g., `Namespaces > default > PVCs`).
- **Main Content Area**:
    - A scrollable container optimized for displaying tables and grids of resources.
    - Support for keyboard-driven scrolling and selection.
- **Shortcuts Footer**:
    - A persistent bar at the bottom showing available keyboard shortcuts for the current view (e.g., `? Help`, `/ Search`, `Esc Back`).
- **Responsive Design**: The layout should adjust to different window sizes while maintaining the terminal-like proportions.

## Non-Functional Requirements
- **Performance**: The UI must remain responsive even with large lists of resources.
- **Accessibility**: Support for screen readers and high-contrast modes.
- **Consistency**: Follow the project's Compose Multiplatform conventions and theme.

## Acceptance Criteria
- [ ] A `MainShell` component exists in `modules/ui-common`.
- [ ] The Header correctly displays the current Namespace and Context.
- [ ] Breadcrumbs update dynamically as the user navigates.
- [ ] The main area is scrollable and displays a sample table correctly.
- [ ] The Footer displays common shortcuts.
- [ ] All views are correctly rendered within this new shell.

## Out of Scope
- Implementation of specific resource views (PVCs, Snapshots, etc.) - these will be handled in separate tracks.
- Implementation of the actual keyboard shortcut logic (only the UI component is in scope).
