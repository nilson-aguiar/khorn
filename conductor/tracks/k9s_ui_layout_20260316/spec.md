# Track Specification: k9s UI and Cluster Selection

## Overview
This track introduces a cluster selection screen and a k9s-inspired table view for managing Longhorn PVCs. It aims to provide a familiar and efficient keyboard-driven interface for Kubernetes administrators.

## Functional Requirements

### Cluster Selection
- **Discovery:** Automatically detect Kubernetes contexts from the local `~/.kube/config` or the path specified by the `$KUBECONFIG` environment variable.
- **Initial Screen:** Display a list of available clusters when the application starts.
- **Selection:** Allow the user to select a cluster using keyboard navigation (arrows/numeric selection).

### k9s-Inspired PVC Table
- **Table Layout:** Replace the main content area with a responsive table.
- **Default Columns:**
    - Name & Namespace
    - Status & Size
    - Age
    - Snapshots count (Longhorn-specific data)
- **Keyboard Interactions:**
    - `/`: Activate search/filter mode to refine the table results.
    - `0`: Switch the context to "All Namespaces."
    - `1-9`: Switch to a specific namespace context (as numbered in the list).
    - `d`: Open a "Describe" view for the selected PVC.
    - `y`: Open a "YAML" view for the selected PVC.

### Navigation
- **Cluster Switching:** Implement a global shortcut `:c` to return to the cluster selection screen from any view.

## Acceptance Criteria
- [ ] The application successfully reads and lists contexts from the user's `kubeconfig`.
- [ ] Selecting a cluster correctly initializes the Kubernetes client and navigates to the main resource view.
- [ ] The PVC table correctly displays all specified columns, including the Longhorn-specific snapshot count.
- [ ] All specified keyboard shortcuts (`/`, `0`, `1-9`, `d`, `y`, and `:c`) function as described.
- [ ] The interface remains fully responsive and keyboard-navigable throughout the session.

## Out of Scope
- Detailed content for "Describe" and "YAML" views (placeholders are acceptable).
- Support for managing multiple clusters simultaneously.
- Editing resource YAML directly from the UI.
