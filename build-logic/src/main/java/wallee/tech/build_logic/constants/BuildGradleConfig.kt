package wallee.tech.build_logic.constants

import org.gradle.api.JavaVersion

object BuildGradleConfig {
    const val NAMESPACE = "wallee.tech.app"
    const val COMPILE_SDK = 36
    const val MIN_SDK = 24

    val javaVersion = JavaVersion.VERSION_17

    const val PROGUARD_ANDROID = "proguard-android-optimize.txt"
    const val PROGUARD_RULES = "proguard-rules.pro"
}
