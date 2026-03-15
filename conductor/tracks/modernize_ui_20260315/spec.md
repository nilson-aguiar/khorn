# Specification: Modernize UI with Moderna and Jetpack Compose

## Objective
Replace the existing Lanterna-based TUI with a modern terminal interface powered by Moderna and Jetpack Compose (for TUI). This modernization aims to improve the UI responsiveness, aesthetics, and developer experience.

## Scope
- **UI Stack Migration:** Replace `com.googlecode.lanterna` with `Moderna` and `Jetpack Compose`.
- **Feature Parity:** Ensure all existing features are fully functional:
  - List PVCs across namespaces.
  - View snapshots and backups for a selected PVC.
  - Restore snapshot/backup to a new PVC.
- **Improved UX:** Utilize the new stack's capabilities to enhance navigation and feedback.

## Requirements
- Update `pom.xml` with the new dependencies.
- Re-implement all view components (MainMenuView, NamespaceSelectionView, PVCSelectionView, etc.) using Jetpack Compose.
- Maintain compatibility with the existing `LonghornService`.
- Ensure terminal compatibility for the new TUI stack.
