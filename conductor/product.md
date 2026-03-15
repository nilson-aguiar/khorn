# Initial Concept

A cross-platform application called **khorn**, built in Kotlin for managing Longhorn snapshots and backups in Kubernetes clusters. It provides a user-friendly interface to list PVCs, view snapshots and backups, and restore snapshots/backups to new PVCs using the Fabric8 Kubernetes Client and Compose Multiplatform.
The project follows a shared UI architecture, supporting both a Terminal User Interface (TUI) and a Desktop application with a consistent terminal-inspired aesthetic.

---

# Product Definition: khorn

## Vision
A user-friendly, cross-platform application built in Kotlin that simplifies the management of Longhorn (https://longhorn.io/) snapshots and backups in Kubernetes clusters. This tool aims to replace complex `kubectl` commands with an efficient, interactive workflow available in both terminal and desktop environments.

## Target Audience
The primary users are **Cluster Administrators** who manage Kubernetes data protection and disaster recovery workflows. They need a tool that provides quick visibility and simple, guided operations for Longhorn resources, whether they prefer a CLI-based TUI or a native Desktop application.

## Goals & Objectives
- **Workflow Efficiency:** Drastically reduce the time and effort required to browse PVCs, snapshots, and backups.
- **Visibility:** Provide a clear, real-time overview of the data protection status within a namespace or cluster.
- **Ease of Use:** Offer an intuitive TUI that minimizes the risk of command-line errors during critical restore operations.

## Key Features (MVP)
- **Unified TUI & Desktop Experience:** A modern, declarative interface powered by Compose Multiplatform, providing a consistent terminal-inspired experience across TUI and Desktop clients.
- **Resource Browsing:** Effortless listing and filtering of PersistentVolumeClaims (PVCs), snapshots, and backups across different namespaces.
- **Keyboard-Driven Navigation:** Optimized for efficiency with full keyboard support, including focus navigation (Tab/Shift-Tab), numeric selection (1-9), and common shortcuts (Enter, Ctrl-Enter, Esc).
- **Guided Restore:** A simple, step-by-step process to restore a PVC from an existing snapshot or backup, ensuring data integrity and consistency.

## Success Metrics
- **User Experience:** High user satisfaction with the keyboard-driven TUI navigation, as measured by ease of navigation and intuitiveness of the restore workflow.
- **Efficiency Gains:** Reduction in the time required to perform common snapshot and restore tasks compared to standard `kubectl` workflows.
