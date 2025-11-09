package wallee.tech.build_logic

import com.android.build.api.dsl.LibraryExtension
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.dependencies
import wallee.tech.build_logic.extensions.configureNamespace
import wallee.tech.build_logic.extensions.getDefaultLibraryConfig
import wallee.tech.build_logic.extensions.getDependenciesImpl

class AndroidLibraryPlugin : Plugin<Project> {

    override fun apply(target: Project) = with(target) {
        extensions.configure<LibraryExtension> {
            namespace = configureNamespace(this)
        }
        getDefaultLibraryConfig()
        dependencies { getDependenciesImpl() }
    }
}