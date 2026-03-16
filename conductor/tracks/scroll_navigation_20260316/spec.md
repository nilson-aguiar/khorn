# Specification: Fix Scrollable Area Arrow Key Navigation

## Overview
This track aims to fix the issue where the scrollable area in the TUI does not automatically follow the current selection when navigating with arrow keys beyond the visible viewport. This was specifically noted in the Namespace selection view but likely affects all lists using the `ScrollableMainArea`.

## Functional Requirements
- **Selection Tracking:** The scrollable viewport must automatically adjust its offset when the user navigates with arrow keys (Up/Down) such that the selected item is always visible.
- **Top Boundary:** When navigating up, the viewport should scroll up if the selection moves above the first visible item.
- **Bottom Boundary:** When navigating down, the viewport should scroll down if the selection moves below the last visible item.
- **Consistency:** This behavior should be consistent across all views utilizing the `ScrollableMainArea`.

## Non-Functional Requirements
- **Performance:** Scroll calculations should be efficient to maintain UI responsiveness.
- **Maintainability:** The scrolling logic should be encapsulated within the UI component or its state management.

## Acceptance Criteria
- [ ] Navigating down with the Down Arrow in a long list (e.g., Namespaces) scrolls the view when the selection reaches the bottom of the screen.
- [ ] Navigating up with the Up Arrow in a long list scrolls the view when the selection reaches the top of the screen.
- [ ] The selected item is always fully visible within the viewport during arrow key navigation.

## Out of Scope
- Fixes for mouse-based scrolling (unless directly related to the viewport offset logic).
- Changes to the visual style of the scrollbar or selection highlight.
