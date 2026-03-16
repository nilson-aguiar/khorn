# Implementation Plan: k9s UI and Cluster Selection

## Phase 1: Cluster Selection Screen
- [ ] Task: Write Tests for Cluster Discovery Logic
    - [ ] Unit test for reading kubeconfig contexts
    - [ ] Unit test for identifying current context
- [ ] Task: Implement Cluster Discovery Logic
    - [ ] Integrate with Fabric8 client's context discovery
    - [ ] Provide list of contexts to UI state
- [ ] Task: Write Tests for Cluster Selection UI Component
    - [ ] Unit test for rendering context list
    - [ ] Unit test for keyboard selection in list
- [ ] Task: Implement Cluster Selection UI Component
    - [ ] Create `ClusterSelectionView` with Compose
    - [ ] Handle enter key to confirm selection
- [ ] Task: Conductor - User Manual Verification 'Phase 1: Cluster Selection' (Protocol in workflow.md)

## Phase 2: k9s-Inspired PVC Table Layout
- [ ] Task: Write Tests for PVC Table UI Component
    - [ ] Unit test for rendering table rows and headers
    - [ ] Unit test for mapping PVC data to table columns
- [ ] Task: Implement PVC Table UI Component
    - [ ] Create `ResourceTableView` component
    - [ ] Map PVC metadata, status, and size to columns
- [ ] Task: Write Tests for Table Selection and Navigation
    - [ ] Unit test for arrow key row selection
    - [ ] Unit test for scroll behavior
- [ ] Task: Implement Table Selection and Navigation
    - [ ] Add state for selected row index
    - [ ] Ensure selection remains visible while scrolling
- [ ] Task: Conductor - User Manual Verification 'Phase 2: PVC Table Layout' (Protocol in workflow.md)

## Phase 3: Keyboard Interactions and Shortcuts
- [ ] Task: Write Tests for Navigation Shortcuts
    - [ ] Unit test for namespace filtering (0-9)
    - [ ] Unit test for search filtering (/)
- [ ] Task: Implement Navigation Shortcuts
    - [ ] Add input handler for '/', '0-9'
    - [ ] Filter PVC list based on search/namespace state
- [ ] Task: Write Tests for Resource Actions and Global Shortcuts
    - [ ] Unit test for action shortcuts (d, y)
    - [ ] Unit test for global return to cluster selection (:c)
- [ ] Task: Implement Resource Actions and Global Shortcuts
    - [ ] Add handler for 'd', 'y' (show placeholder views)
    - [ ] Add handler for ':c' to reset application state
- [ ] Task: Conductor - User Manual Verification 'Phase 3: Keyboard Interactions' (Protocol in workflow.md)

## Phase 4: Longhorn Integration and Final Polish
- [ ] Task: Write Tests for Snapshot Count Fetching
    - [ ] Unit test for fetching snapshots associated with a PVC
- [ ] Task: Implement Snapshot Count Fetching
    - [ ] Update `LonghornService` to fetch snapshot counts
    - [ ] Update table view to display snapshot counts
- [ ] Task: Refactor and UI Polish
    - [ ] Refactor state management for clarity
    - [ ] Ensure UI remains responsive during cluster switch
- [ ] Task: Conductor - User Manual Verification 'Phase 4: Final Polish' (Protocol in workflow.md)
