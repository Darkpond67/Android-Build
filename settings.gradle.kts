// Manages where Gradle looks for the plugins themselves (like com.android.application)
pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

// Manages where Gradle looks for your library dependencies (like Retrofit, Compose, etc.)
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "My-Headlines-Now"
include(":app")
 