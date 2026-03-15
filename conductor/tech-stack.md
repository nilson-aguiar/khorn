# Tech Stack: Longhorn TUI

## Language & Runtime
- **Kotlin 2.3.10:** Modern, expressive language with robust support for JVM 25+.
- **JVM 25:** Target runtime for performance and modern features.

## Build System
- **Gradle 9.1:** Modern dependency management and build automation with multi-project support and Kotlin DSL.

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

## Project Architecture
The project follows a **Clean Architecture** approach with three Gradle submodules:
- **modules/common:** Contains shared data models, constants, and utility functions used by both the client and server.
- **modules/server:** Contains the core business logic and infrastructure for interacting with Longhorn and Kubernetes APIs.
- **modules/client:** Contains the TUI presentation layer and application entry point.

This separation enables better testability and prepares the codebase for a potential distributed architecture.
