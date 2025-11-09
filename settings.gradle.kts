pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "TechAssignment-Aliaksandr_Ushakou"
include(":app")
include(":core")
include(":core:ui-kit")
include(":core:presentation")
include(":core:network")
include(":core:design-system")
include(":feature")
include(":feature:purchase")
include(":feature:purchase:purchase-api")
include(":feature:purchase:purchase-impl")
includeBuild("build-logic")
