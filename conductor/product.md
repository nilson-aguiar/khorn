# Product Definition: khorn

## Vision
A user-friendly Desktop application built in Kotlin that simplifies the management of Longhorn (https://longhorn.io/) snapshots and backups in Kubernetes clusters. This tool provides a terminal-inspired, efficient workflow for administrators who prefer a fast, keyboard-driven experience.

## Target Audience
The primary users are **Cluster Administrators** who manage Kubernetes data protection and disaster recovery workflows. They need a tool that provides quick visibility and simple, guided operations for Longhorn resources, with a modern desktop experience that remains familiar to CLI users.

## Goals & Objectives
- **Workflow Efficiency:** Drastically reduce the time and effort required to browse PVCs, snapshots, and backups.
- **Visibility:** Provide a clear, real-time overview of the data protection status within a namespace or cluster.
- **Ease of Use:** Offer an intuitive desktop interface that minimizes the risk of command-line errors during critical restore operations.

## Key Features (MVP)
- **Terminal-Inspired Desktop Experience:** A modern, declarative interface powered by Compose Multiplatform, providing a consistent terminal-like experience.
- **Resource Browsing:** Effortless listing and filtering of PersistentVolumeClaims (PVCs), snapshots, and backups across different namespaces.
- **Keyboard-Driven Navigation:** Optimized for efficiency with full keyboard support, including focus navigation (Tab/Shift-Tab), numeric selection (1-9), and common shortcuts (Enter, Ctrl-Enter, Esc).
- **Guided Restore:** A simple, step-by-step process to restore a PVC from an existing snapshot or backup.

## Future Roadmap
- **Terminal User Interface (TUI):** A terminal-based version of the application using Mosaic for users who work exclusively in terminal environments.

## Success Metrics
- **User Experience:** High user satisfaction with the keyboard-driven navigation.
- **Efficiency Gains:** Reduction in the time required to perform common snapshot and restore tasks.
