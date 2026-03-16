# Implementation Plan: K9s-inspired UI Layout

## Phase 1: Foundation & Header
- [ ] Task: Create `MainShell` layout structure in `modules/ui-common`
    - [ ] Create `MainShell.kt` with a basic `Scaffold` or custom layout.
    - [ ] Define slots for Header, Content, and Footer.
- [ ] Task: Implement `NavigationHeader` component
    - [ ] Create `NavigationHeader.kt`.
    - [ ] Add display for Context/Namespace and Breadcrumbs.
    - [ ] Write unit tests for `NavigationHeader` in `NavigationHeaderTest.kt`.
- [ ] Task: Conductor - User Manual Verification 'Foundation & Header' (Protocol in workflow.md)

## Phase 2: Footer & Main Area
- [ ] Task: Implement `ShortcutsFooter` component
    - [ ] Create `ShortcutsFooter.kt`.
    - [ ] Add a list of shortcuts (label + key).
    - [ ] Write unit tests for `ShortcutsFooter` in `ShortcutsFooterTest.kt`.
- [ ] Task: Implement `ScrollableMainArea` component
    - [ ] Create `ScrollableMainArea.kt`.
    - [ ] Optimize for Table/Grid scrolling.
    - [ ] Write unit tests for `ScrollableMainArea` in `ScrollableMainAreaTest.kt`.
- [ ] Task: Conductor - User Manual Verification 'Footer & Main Area' (Protocol in workflow.md)

## Phase 3: Global Integration
- [ ] Task: Update `KhornApp` to use `MainShell` as the root container
    - [ ] Wrap the main navigation content in `MainShell`.
    - [ ] Ensure all views are correctly displayed in the content slot.
- [ ] Task: Update existing views to provide header/footer metadata
    - [ ] Update `NamespaceSelectionView`, `PVCSelectionView`, etc.
    - [ ] Verify that breadcrumbs and shortcuts update on navigation.
- [ ] Task: Conductor - User Manual Verification 'Global Integration' (Protocol in workflow.md)
