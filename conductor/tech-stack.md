# Tech Stack: Longhorn TUI

## Language & Runtime
- **Kotlin 1.9.20:** Modern, expressive language with robust support for JVM 17+.
- **JVM 17:** Target runtime for cross-platform compatibility and stability.

## Build System
- **Maven:** Standard dependency management and build automation for Java/Kotlin projects.

## Core Libraries
- **Fabric8 Kubernetes Client (6.9.2):** High-performance, type-safe Java client for interacting with Kubernetes clusters.
- **Lanterna (3.1.1):** A library for creating text-based GUIs in the terminal.
- **Jackson (2.15.2):** Used for JSON serialization and deserialization of Kubernetes resources.
- **Kotlin Coroutines (1.7.3):** Handles asynchronous operations (e.g., API calls, UI updates) efficiently and non-blockingly.

## Infrastructure & Connectivity
- **Kubernetes (Standard Client):** Connects to the cluster using the local `kubeconfig` (defaulting to `~/.kube/config`).
- **BouncyCastle (bcpkix-jdk18on):** Required for supporting advanced cryptographic keys (e.g., EC) in certain Kubernetes environments like EKS.
- **SLF4J:** Standard logging facade used for application logging.
