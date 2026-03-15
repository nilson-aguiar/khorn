# khorn (Longhorn Manager)

A Terminal User Interface (TUI) application built in Kotlin for managing Longhorn snapshots and backups in Kubernetes clusters.

## Features

- **List PVCs**: Browse all PersistentVolumeClaims across namespaces
- **View Snapshots**: List all snapshots for a selected PVC
- **View Backups**: List all backups for a selected PVC
- **Restore**: Create a new PVC from an existing snapshot or backup

## Prerequisites

- Java 25 or higher
- Kubernetes cluster with Longhorn installed
- `kubectl` configured with access to your cluster (the app uses your kubeconfig)
- VolumeSnapshot CRDs installed (usually comes with Longhorn)

## Building

```bash
./gradlew assemble
```

## Running

```bash
./gradlew run
```

Or run the standalone JAR:

```bash
./gradlew jar
java -jar modules/client/build/libs/khorn-1.0.0.jar
```

## Usage

1. **Start the application**: Run `./gradlew run`
2. **Select Namespace**: Choose the namespace containing your PVCs
3. **Select PVC**: Choose the PersistentVolumeClaim you want to manage
4. **View Snapshots/Backups**: Browse the list of available snapshots and backups
5. **Restore**: Select a snapshot or backup and click "Restore" to create a new PVC from it

### Navigation

- Use arrow keys to navigate lists and tables
- Press Enter or click buttons to select
- Use Tab to switch between elements

## How It Works

The application uses the **Fabric8 Kubernetes Client** library to interact with your Kubernetes cluster. It:

1. Queries Kubernetes VolumeSnapshot CRDs to list snapshots
2. Uses the Kubernetes REST API to create new PVCs from snapshots
3. Provides a user-friendly TUI interface using Mosaic (Jetpack Compose)

### Why Kubernetes Client Library?

- **Better than kubectl**: Direct programmatic access without shell invocation
- **Better than raw REST API**: Type-safe, easier error handling, automatic authentication
- **Efficient**: Reuses connections and handles authentication automatically
- **Cross-platform**: Works on any platform that supports Java

## Configuration

The application automatically uses your Kubernetes configuration from:
- `~/.kube/config` (default kubeconfig location)
- Or the `KUBECONFIG` environment variable

No additional configuration is needed if `kubectl` already works in your environment.

## Troubleshooting

### "No snapshots found"
- Ensure VolumeSnapshot CRDs are installed: `kubectl get crd volumesnapshots.snapshot.storage.k8s.io`
- Verify snapshots exist: `kubectl get volumesnapshots -n <namespace>`

### "Failed to connect to cluster"
- Verify your kubeconfig is correct: `kubectl cluster-info`
- Ensure you have permissions to list PVCs and VolumeSnapshots

### "Failed to restore snapshot"
- Check that the snapshot is ready: `kubectl get volumesnapshot <name> -n <namespace>`
- Verify you have permissions to create PVCs in the namespace
- Check application logs for detailed error messages

## Development

### Project Structure

```
modules/client/src/main/kotlin/io/nilsonaguiar/khorn/
├── Main.kt              # Application entry point
├── core/
│   └── LonghornService.kt # Kubernetes API interactions (in server module)
├── ui/
│   ├── MainMenuView.kt    # Main menu UI
│   ├── ...                # Other UI views
│   └── UIContext.kt       # UI state management
├── Khorn.kt             # TUI orchestrator
└── Models.kt            # Data classes (in common module)
```

### Dependencies

- **Fabric8 Kubernetes Client**: Kubernetes API client
- **Mosaic**: Terminal UI library using Jetpack Compose
- **Jackson**: JSON processing
- **Kotlin Coroutines**: Async operations support
- **Gradle**: Build system

## License

MIT
