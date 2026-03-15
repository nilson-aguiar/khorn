# Initial Concept

A Terminal User Interface (TUI) application called **khorn**, built in Kotlin for managing Longhorn snapshots and backups in Kubernetes clusters. This application works based on Longhorn (https://longhorn.io/) resources. It provides a user-friendly interface to list PVCs, view snapshots and backups, and restore snapshots/backups to new PVCs, using the Fabric8 Kubernetes Client and Mosaic (Jetpack Compose) libraries, now managed with Gradle.
The project follows a modular architecture with separate submodules for the TUI (client), core logic (server), and shared models (common).

---

# Product Definition: khorn

## Vision
A user-friendly Terminal User Interface (TUI) application built in Kotlin that simplifies the management of Longhorn (https://longhorn.io/) snapshots and backups in Kubernetes clusters. This tool aims to replace complex `kubectl` commands with an efficient, interactive workflow for cluster administrators.

## Target Audience
The primary users are **Cluster Administrators** who manage Kubernetes data protection and disaster recovery workflows. They need a tool that provides quick visibility and simple, guided operations for Longhorn resources.

## Goals & Objectives
- **Workflow Efficiency:** Drastically reduce the time and effort required to browse PVCs, snapshots, and backups.
- **Visibility:** Provide a clear, real-time overview of the data protection status within a namespace or cluster.
- **Ease of Use:** Offer an intuitive TUI that minimizes the risk of command-line errors during critical restore operations.

## Key Features (MVP)
- **Interactive TUI:** A modern, declarative terminal interface powered by Mosaic (Jetpack Compose), designed for efficient, keyboard-driven navigation.
- **Resource Browsing:** Effortless listing and filtering of PersistentVolumeClaims (PVCs), snapshots, and backups across different namespaces.
- **Guided Restore:** A simple, step-by-step process to restore a PVC from an existing snapshot or backup, ensuring data integrity and consistency.

## Success Metrics
- **User Experience:** High user satisfaction with the TUI navigation, as measured by ease of navigation and intuitiveness of the restore workflow.
- **Efficiency Gains:** Reduction in the time required to perform common snapshot and restore tasks compared to standard `kubectl` workflows.
