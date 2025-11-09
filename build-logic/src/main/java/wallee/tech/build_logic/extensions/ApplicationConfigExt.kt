package wallee.tech.build_logic.extensions

import com.android.build.api.dsl.ApplicationExtension
import com.android.build.api.dsl.CommonExtension
import com.android.build.api.dsl.LibraryExtension
import com.android.build.gradle.BaseExtension
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import wallee.tech.build_logic.constants.BuildGradleConfig
import wallee.tech.build_logic.constants.BuildTypes
import java.io.File

internal fun Project.getDefaultApplicationConfig(
    minifyEnabledForRelease: Boolean = false,
    minifyEnabledForDebug: Boolean = false,
) {
    extensions.configure<ApplicationExtension> {
        configureCommonDefaults()
        configureCompileOptions()
        configureBuildTypes(
            minifyEnabledForRelease,
            ::getDefaultProguardFile,
            minifyEnabledForDebug
        )
    }
}

internal fun Project.getDefaultLibraryConfig() {
    extensions.configure<LibraryExtension> {
        configureCommonDefaults()
        configureCompileOptions()
    }
}

private fun CommonExtension<*, *, *, *, *, *>.configureCommonDefaults() {
    compileSdk = BuildGradleConfig.COMPILE_SDK
    defaultConfig {
        minSdk = BuildGradleConfig.MIN_SDK
    }
}

internal fun CommonExtension<*, *, *, *, *, *>.configureCompileOptions() {
    compileOptions {
        sourceCompatibility = BuildGradleConfig.javaVersion
        targetCompatibility = BuildGradleConfig.javaVersion
    }
}

internal fun Project.configureBuildTypes(
    minifyEnabledForRelease: Boolean = false,
    getDefaultProguardFile: (String) -> File,
    minifyEnabledForDebug: Boolean = false
) {
    val androidExtension = extensions.getByType(BaseExtension::class.java)
    androidExtension.buildTypes.all {
        when (name) {
            BuildTypes.RELEASE -> isMinifyEnabled = minifyEnabledForRelease
            BuildTypes.DEBUG -> isMinifyEnabled = minifyEnabledForDebug
        }
    }

    if (minifyEnabledForRelease) {
        androidExtension.buildTypes.getByName(BuildTypes.RELEASE) {
            proguardFiles(
                getDefaultProguardFile(BuildGradleConfig.PROGUARD_ANDROID),
                BuildGradleConfig.PROGUARD_RULES
            )
        }
    }
}

internal fun Project.configureNamespace(extension: LibraryExtension): String {
    val moduleName = path.split(":")
        .drop(1)
        .joinToString(".")
        .replace("-", "_")

    val baseNamespace = "wallee.tech"
    val namespace = if (moduleName.isNotEmpty()) "$baseNamespace.$moduleName" else baseNamespace

    extension.namespace = namespace
    return namespace
}
