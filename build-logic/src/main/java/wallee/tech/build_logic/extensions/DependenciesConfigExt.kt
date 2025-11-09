package wallee.tech.build_logic.extensions

import org.gradle.api.Project
import org.gradle.api.artifacts.Dependency
import org.gradle.api.artifacts.VersionCatalog
import org.gradle.api.artifacts.VersionCatalogsExtension
import org.gradle.kotlin.dsl.getByType
import wallee.tech.build_logic.constants.DependencyConstants.ANDROIDX_APPCOMPAT
import wallee.tech.build_logic.constants.DependencyConstants.ANDROIDX_CORE_KTX
import wallee.tech.build_logic.constants.DependencyConstants.ANDROIDX_ESPRESSO_CORE
import wallee.tech.build_logic.constants.DependencyConstants.ANDROIDX_JUNIT
import wallee.tech.build_logic.constants.DependencyConstants.COMPOSE_BUNDLE
import wallee.tech.build_logic.constants.DependencyConstants.CORE_DESIGN_SYSTEM
import wallee.tech.build_logic.constants.DependencyConstants.CORE_NETWORK
import wallee.tech.build_logic.constants.DependencyConstants.CORE_PRESENTATION
import wallee.tech.build_logic.constants.DependencyConstants.CORE_UI_KIT
import wallee.tech.build_logic.constants.DependencyConstants.FEATURE_PURCHASE_API
import wallee.tech.build_logic.constants.DependencyConstants.JUNIT
import wallee.tech.build_logic.constants.DependencyConstants.KOIN_ANDROID
import wallee.tech.build_logic.constants.DependencyConstants.KOIN_COMPOSE
import wallee.tech.build_logic.constants.DependencyConstants.KOIN_COMPOSE_NAVIGATION
import wallee.tech.build_logic.constants.DependencyConstants.KOIN_COMPOSE_VIEWMODEL
import wallee.tech.build_logic.constants.DependencyConstants.KOIN_CORE
import wallee.tech.build_logic.constants.DependencyConstants.KOTLINX_COROUTINES
import wallee.tech.build_logic.constants.DependencyConstants.KOTLINX_COROUTINES_CORE
import wallee.tech.build_logic.constants.DependencyConstants.MATERIAL
import wallee.tech.build_logic.constants.DependencyConstants.OKHTTP_3_LOGGING_INTERCEPTOR
import wallee.tech.build_logic.constants.DependencyConstants.OKHTTP_3_OKHTTP
import wallee.tech.build_logic.constants.DependencyConstants.RETROFIT_2_CONVERTER_GSON
import wallee.tech.build_logic.constants.DependencyConstants.RETROFIT_2_RETROFIT

internal fun Project.getDependenciesImpl() {
    implementation(ANDROIDX_CORE_KTX)
    implementation(ANDROIDX_APPCOMPAT)
//    implementationPlatform(ANDROIDX_COMPOSE_BOM)
    implementation(COMPOSE_BUNDLE)
    implementation(MATERIAL)

    implementation(KOTLINX_COROUTINES)
    implementation(KOTLINX_COROUTINES_CORE)

    implementation(KOIN_ANDROID)
    implementation(KOIN_COMPOSE)
    implementation(KOIN_CORE)
    implementation(KOIN_COMPOSE_VIEWMODEL)
    implementation(KOIN_COMPOSE_NAVIGATION)

    implementation(OKHTTP_3_LOGGING_INTERCEPTOR)
    implementation(OKHTTP_3_OKHTTP)
    implementation(RETROFIT_2_CONVERTER_GSON)
    implementation(RETROFIT_2_RETROFIT)

    testImplementation(JUNIT)
    androidTestImplementation(ANDROIDX_JUNIT)
    androidTestImplementation(ANDROIDX_ESPRESSO_CORE)

    implementationProject(CORE_PRESENTATION)
    implementationProject(CORE_UI_KIT)
    implementationProject(CORE_DESIGN_SYSTEM)
    implementationProject(CORE_NETWORK)
    implementationProject(FEATURE_PURCHASE_API)
}

internal val Project.lib: VersionCatalog
    get() = extensions.getByType<VersionCatalogsExtension>().named("libs")

internal fun Project.implementation(library: String): Dependency? {
    val provider = lib.findLibrary(library).orElse(null)
    return provider?.let { dependencies.add("implementation", it) }
}

internal fun Project.implementationPlatform(library: String): Dependency? {
    val provider = lib.findLibrary(library).orElse(null)
    return provider?.let { dependencies.add("implementation", dependencies.platform(it.get())) }
}

internal fun Project.testImplementation(library: String): Dependency? {
    val provider = lib.findLibrary(library).orElse(null)
    return provider?.let { dependencies.add("testImplementation", it) }
}

internal fun Project.androidTestImplementation(library: String): Dependency? {
    val provider = lib.findLibrary(library).orElse(null)
    return provider?.let { dependencies.add("androidTestImplementation", it) }
}

internal fun Project.implementationProject(modulePath: String): Dependency? =
    dependencies.add("implementation", project(modulePath))
