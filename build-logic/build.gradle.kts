plugins {
    `kotlin-dsl`
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(17))
    }
}

repositories {
    google()
    mavenCentral()
    gradlePluginPortal()
}

dependencies {
    compileOnly("androidx.annotation:annotation-jvm:1.9.1")
    compileOnly("org.jetbrains.kotlin:kotlin-gradle-plugin:2.2.21")
    compileOnly("com.android.tools.build:gradle:8.12.3")
}

gradlePlugin {
    plugins {
        register("androidLibraryPlugin") {
            id = "wallee.tech.android.library"
            implementationClass = "wallee.tech.build_logic.AndroidLibraryPlugin"
        }
    }
}
