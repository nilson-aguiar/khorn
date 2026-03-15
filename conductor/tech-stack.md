# Tech Stack: Longhorn TUI

## Language & Runtime
- **Kotlin 2.0.20:** Modern, expressive language with robust support for JVM 17+.
- **JVM 17:** Target runtime for cross-platform compatibility and stability.

## Build System
- **Maven:** Standard dependency management and build automation for Java/Kotlin projects.

## Core Libraries
- **Fabric8 Kubernetes Client (6.9.2):** High-performance, type-safe Java client for interacting with Kubernetes clusters.
- **Mosaic (0.18.0):** A framework for building terminal user interfaces using Jetpack Compose.
- **Mordant (3.0.2):** A library for terminal styling and full-featured TUI components (referenced as "Moderna" in specifications).
- **Jackson (2.15.2):** Used for JSON serialization and deserialization of Kubernetes resources.
- **Kotlin Coroutines (1.9.0):** Handles asynchronous operations (e.g., API calls, UI updates) efficiently and non-blockingly.
- **Lanterna (3.1.1):** Legacy TUI library, to be removed after migration.

## Infrastructure & Connectivity
- **Kubernetes (Standard Client):** Connects to the cluster using the local `kubeconfig` (defaulting to `~/.kube/config`).
- **BouncyCastle (bcpkix-jdk18on):** Required for supporting advanced cryptographic keys (e.g., EC) in certain Kubernetes environments like EKS.
- **SLF4J:** Standard logging facade used for application logging.
