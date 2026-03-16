# Implementation Plan: K9s-inspired UI Layout

## Phase 1: Foundation & Header [checkpoint: 15c06c6]
- [x] Task: Create `MainShell` layout structure in `modules/ui-common`
    - [x] Create `MainShell.kt` with a basic `Scaffold` or custom layout.
    - [x] Define slots for Header, Content, and Footer.
- [x] Task: Implement `NavigationHeader` component
    - [x] Create `NavigationHeader.kt`.
    - [x] Add display for Context/Namespace and Breadcrumbs.
    - [x] Write unit tests for `NavigationHeader` in `NavigationHeaderTest.kt`.
- [ ] Task: Conductor - User Manual Verification 'Foundation & Header' (Protocol in workflow.md)

## Phase 2: Footer & Main Area [checkpoint: 7bec5a3]
- [x] Task: Implement `ShortcutsFooter` component
    - [x] Create `ShortcutsFooter.kt`.
    - [x] Add a list of shortcuts (label + key).
    - [x] Write unit tests for `ShortcutsFooter` in `ShortcutsFooterTest.kt`.
- [x] Task: Implement `ScrollableMainArea` component
    - [x] Create `ScrollableMainArea.kt`.
    - [x] Optimize for Table/Grid scrolling.
    - [x] Write unit tests for `ScrollableMainArea` in `ScrollableMainAreaTest.kt`.
- [ ] Task: Conductor - User Manual Verification 'Footer & Main Area' (Protocol in workflow.md)

## Phase 3: Global Integration [checkpoint: aa2482d]
- [x] Task: Update `KhornApp` to use `MainShell` as the root container
    - [x] Wrap the main navigation content in `MainShell`.
    - [x] Ensure all views are correctly displayed in the content slot.
- [x] Task: Update existing views to provide header/footer metadata
    - [x] Update `NamespaceSelectionView`, `PVCSelectionView`, etc.
    - [x] Verify that breadcrumbs and shortcuts update on navigation.
- [ ] Task: Conductor - User Manual Verification 'Global Integration' (Protocol in workflow.md)
