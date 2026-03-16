package io.nilsonaguiar.khorn.core

import io.nilsonaguiar.khorn.NamespaceInfo
import org.springframework.stereotype.Component

@Component
class ListNamespacesUseCase(
    private val longhornResourceRepository: LonghornResourceRepository,
) {
    fun execute(): List<NamespaceInfo> {
        val namespaces = longhornResourceRepository.listNamespaces().map { it.metadata.name }
        val pvcsByNamespace =
            longhornResourceRepository
                .listPVCs(null)
                .groupBy { it.metadata.namespace }
                .mapValues { it.value.size }

        return namespaces.map { ns ->
            NamespaceInfo(name = ns, pvcCount = pvcsByNamespace[ns] ?: 0)
        }
    }
}
