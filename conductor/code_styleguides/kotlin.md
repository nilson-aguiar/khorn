# Kotlin Style Guide

## General
- Follow standard Kotlin coding conventions.
- Use `ktlint` for automatic formatting and linting.

## Testing
- **Framework:** JUnit 5.
- **Assertions:** Use `AssertJ` for expressive and readable assertions.
- **Mocking:** Use `MockK` for idiomatic Kotlin mocking.
- **Naming:** Use descriptive test function names, potentially with backticks (e.g., `` `should return true when input is valid` ``).

## Structure
- Maintain a clear separation between source and test code (standard Maven/Gradle structure).
- Prefer top-level functions or extension functions when appropriate.
- Use sealed classes for representing restricted class hierarchies.
