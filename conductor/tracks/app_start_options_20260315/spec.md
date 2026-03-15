# Track Specification: Application Start Options

## Overview
Currently, the `khorn` application might fail to start gracefully or natively if not launched directly in a standard terminal environment. This track aims to enhance the application's startup process by providing two robust solutions: compiling the application into a standalone native binary, and implementing a fallback mechanism that launches an embedded Terminal Emulator within a Compose graphical window if a standard terminal is not detected.

## Functional Requirements
1.  **Native Binary Build:**
    *   Configure the project to support compiling `khorn` into a native executable (e.g., using GraalVM Native Image).
    *   The native binary must be functionally equivalent to the JVM version.
2.  **Terminal Detection:**
    *   Implement logic during the application startup to detect whether it is being run inside an active terminal session.
3.  **Compose Window Fallback (Terminal Emulator):**
    *   If no terminal is detected, the application must launch a Compose Multiplatform GUI window.
    *   This window must host a basic embedded Terminal Emulator that runs the `khorn` TUI interface.
4.  **Platform Support:**
    *   The solutions must be compatible with macOS (ARM64), macOS (Intel), and standard Linux distributions.

## Non-Functional Requirements
*   **Performance:** The native binary should have a significantly faster startup time compared to the JVM version.
*   **User Experience:** The transition to the Compose window fallback should be seamless, providing a consistent TUI experience even outside a standard terminal.

## Out of Scope
*   Windows platform support.
*   Full-featured GUI replacement for the TUI (the fallback is strictly an embedded terminal running the TUI).