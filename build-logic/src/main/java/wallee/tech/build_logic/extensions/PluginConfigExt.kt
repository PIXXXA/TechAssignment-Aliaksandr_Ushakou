package wallee.tech.build_logic.extensions

import org.gradle.api.Project
import org.gradle.api.artifacts.VersionCatalog
import org.gradle.api.artifacts.VersionCatalogsExtension
import org.gradle.kotlin.dsl.getByType
import wallee.tech.build_logic.constants.PluginConstants.ANDROID_LIBRARY
import wallee.tech.build_logic.constants.PluginConstants.KOTLIN_ANDROID

internal fun Project.getPluginImpl() {
    applyPluginIfExists(ANDROID_LIBRARY)
    applyPluginIfExists(KOTLIN_ANDROID)
//    applyPluginIfExists(KOTLIN_COMPOSE)
}

internal fun Project.applyPluginIfExists(pluginKey: String) {
    val optionalPlugin = libs.findPlugin(pluginKey)

    if (optionalPlugin.isPresent) {
        val pluginId = optionalPlugin.get().get().pluginId
        pluginManager.apply(pluginId)
    } else logger.warn("Plugin with key '$pluginKey' not found in the version catalog.")
}

internal val Project.libs: VersionCatalog
    get() = extensions.getByType<VersionCatalogsExtension>().named("libs")
