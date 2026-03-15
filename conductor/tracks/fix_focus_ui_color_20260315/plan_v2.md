# Plan: Update Project Documentation and Focus Implementation

## Objective
Update the project documentation to reflect the removal of Mosaic (TUI) and focus on the Desktop client (Compose). Fix the UI focus highlight issue in the Desktop client by implementing standard Compose keyboard event handling and fixing state-related bugs.

## Key Files & Context
- `conductor/product.md`, `conductor/tech-stack.md`: Project documentation.
- `conductor/tracks/fix_focus_ui_color_20260315/plan.md`: Track implementation plan.
- `modules/ui-common/src/commonMain/kotlin/io/nilsonaguiar/khorn/ui/Theme.kt`: UI theme definition.
- `modules/ui-common/src/commonMain/kotlin/io/nilsonaguiar/khorn/ui/GlobalUIState.kt`: Shared UI state.
- `modules/ui-common/src/commonMain/kotlin/io/nilsonaguiar/khorn/ui/KhornApp.kt`: Root UI component.
- `modules/client-desktop/src/main/kotlin/io/nilsonaguiar/khorn/Main.kt`: Desktop entry point.

## Implementation Steps

### Phase 1: Update Documentation
1. **Update `tech-stack.md`**: Move Mosaic to a "Future Roadmap" section and mark `modules:client` as deprecated/future.
2. **Update `product.md`**: Refine the vision to focus on the Desktop client with a "terminal-inspired aesthetic" instead of a dual TUI/Desktop MVP.
3. **Update Track Plan**: Update `conductor/tracks/fix_focus_ui_color_20260315/plan.md` to reflect that we are targeting the Desktop client and using standard Compose events.

### Phase 2: Fix Focus Infrastructure
1. **Define `tertiary` color in `Theme.kt`**: Add a distinct highlight color (e.g., a darker green or gray) to the `DarkColorScheme`.
2. **Implement `resetFocus()` in `GlobalUIState`**: Add a method to reset `focusIndex` to 0.
3. **Update `NavigationController`**: Call `state.resetFocus()` whenever `navigateTo` or `goBack` is called.

### Phase 3: Implement Keyboard Handling in `KhornApp`
1. **Add `onKeyEvent` to `KhornSurface` in `KhornApp.kt`**: Use `Modifier.onKeyEvent` to capture Tab, Arrow keys, Enter, and Escape.
2. **Map keys to `GlobalUIState` actions**:
    - `Tab` / `Down` -> `state.navigateFocus(forward = true)`
    - `Shift-Tab` / `Up` -> `state.navigateFocus(forward = false)`
    - `Enter` -> `state.handleEnter()`
    - `Escape` -> `state.handleBack()`
    - `1-9` -> `state.handleNumber(it)`

### Phase 4: Verification
1. **Verify in `client-desktop`**: Run the desktop application and confirm that the highlight moves correctly with the keyboard.
2. **Unit Tests**: Update/Add unit tests in `modules/ui-common` to verify the `GlobalUIState` logic.

## Verification & Testing
- **Manual Verification**: Run `./gradlew :modules:client-desktop:run` and navigate the menus using Tab and Arrow keys.
- **Automated Tests**: Run `./gradlew :modules:ui-common:test`.
