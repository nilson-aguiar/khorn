package io.nilsonaguiar.khorn.core

import io.fabric8.kubernetes.api.model.Namespace
import io.fabric8.kubernetes.api.model.PersistentVolumeClaim
import io.fabric8.kubernetes.client.KubernetesClient
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Repository

@Repository
class LonghornResourceRepository(
    private val k8sClient: KubernetesClient,
) {
    private val logger = LoggerFactory.getLogger(LonghornResourceRepository::class.java)

    /**
     * List all namespaces in the cluster
     */
    fun listNamespaces(): List<Namespace> =
        try {
            k8sClient
                .namespaces()
                .list()
                .items
        } catch (e: Exception) {
            logger.error("Failed to list namespaces", e)
            emptyList()
        }

    /**
     * List PVCs in the given namespace, or all namespaces if null
     */
    fun listPVCs(namespace: String? = null): List<PersistentVolumeClaim> =
        try {
            if (namespace != null) {
                k8sClient
                    .persistentVolumeClaims()
                    .inNamespace(namespace)
                    .list()
                    .items
            } else {
                k8sClient
                    .persistentVolumeClaims()
                    .inAnyNamespace()
                    .list()
                    .items
            }
        } catch (e: Exception) {
            logger.error("Failed to list PVCs in namespace $namespace", e)
            emptyList()
        }
}
