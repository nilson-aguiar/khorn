# Tech Stack: khorn

## Language & Runtime
- **Kotlin 2.3.10:** Modern, expressive language with robust support for JVM 25+.
- **JVM 25:** Target runtime for performance and modern features.

## Build System
- **Gradle 9.1:** Modern dependency management and build automation with multi-project support and Kotlin DSL.

## Core Libraries
- **Fabric8 Kubernetes Client (6.9.2):** High-performance, type-safe Java client for interacting with Kubernetes clusters.
- **Compose Multiplatform (1.7.3):** Framework for building cross-platform UIs.
- **Jackson (2.15.2):** Used for JSON serialization and deserialization of Kubernetes resources.
- **Kotlin Coroutines (1.9.0):** Handles asynchronous operations (e.g., API calls, UI updates) efficiently and non-blockingly.
- **Spring Boot (4.0.3):** Backend framework for dependency injection, RESTful services, and standardized development.

## Testing Libraries
- **MockK (1.13.13):** Native Kotlin mocking library.
- **AssertJ (3.27.3):** Fluent assertions for Java and Kotlin.
- **SpringMockK (4.0.2):** Integration between Spring Boot and MockK.

## Infrastructure & Connectivity
- **Kubernetes (Standard Client):** Connects to the cluster using the local `kubeconfig` (defaulting to `~/.kube/config`).
- **BouncyCastle (bcpkix-jdk18on):** Required for supporting advanced cryptographic keys (e.g., EC) in certain Kubernetes environments like EKS.
- **SLF4J:** Standard logging facade used for application logging.

## Project Architecture
The project follows a **Clean Architecture** approach with a shared UI layer enabled by Compose Multiplatform:
- **modules/common:** Shared data models, constants, and utility functions.
- **modules/server:** Core business logic and infrastructure for interacting with Longhorn and Kubernetes APIs.
- **modules/ui-common:** Shared UI state, navigation logic, and platform-agnostic Compose components.
- **modules/client:** (Deprecated) Future TUI presentation layer.
- **modules/client-desktop:** Primary desktop presentation layer using Compose for Desktop.

## Future Roadmap
- **Mosaic (0.18.0):** A framework for building terminal user interfaces using Jetpack Compose. Planned for future terminal-based clients.
