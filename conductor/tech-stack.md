# Tech Stack: khorn

## Language & Runtime
- **Kotlin 2.3.10:** Modern, expressive language with robust support for JVM 25+.
- **JVM 25:** Target runtime for performance and modern features.

## Build System
- **Gradle 9.1:** Modern dependency management and build automation with multi-project support and Kotlin DSL.

## Core Libraries
- **Fabric8 Kubernetes Client (6.9.2):** High-performance, type-safe Java client for interacting with Kubernetes clusters.
- **Mosaic (0.18.0):** A framework for building terminal user interfaces using Jetpack Compose.
- **Compose Multiplatform (1.7.3):** Framework for building cross-platform UIs.
- **Jackson (2.15.2):** Used for JSON serialization and deserialization of Kubernetes resources.
- **Kotlin Coroutines (1.9.0):** Handles asynchronous operations (e.g., API calls, UI updates) efficiently and non-blockingly.

## Infrastructure & Connectivity
- **Kubernetes (Standard Client):** Connects to the cluster using the local `kubeconfig` (defaulting to `~/.kube/config`).
- **BouncyCastle (bcpkix-jdk18on):** Required for supporting advanced cryptographic keys (e.g., EC) in certain Kubernetes environments like EKS.
- **SLF4J:** Standard logging facade used for application logging.

## Project Architecture
The project follows a **Clean Architecture** approach with a shared UI layer enabled by Compose Multiplatform:
- **modules/common:** Shared data models, constants, and utility functions.
- **modules/server:** Core business logic and infrastructure for interacting with Longhorn and Kubernetes APIs.
- **modules/ui-common:** Shared UI state, navigation logic, and platform-agnostic Compose components.
- **modules/client:** TUI presentation layer using Mosaic.
- **modules/client-desktop:** Desktop presentation layer using Compose for Desktop.

This separation enables better testability and prepares the codebase for a potential distributed architecture.
