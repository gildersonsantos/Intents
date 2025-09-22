pluginManagement {
    repositories {
        google() // Essencial para encontrar o Android Gradle Plugin
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google() // Importante para dependências do Android
        mavenCentral()
    }
}
rootProject.name = "Intents-master" // Ou o nome correto do seu projeto
include(":app") // Certifique-se de que o nome do seu módulo principal está aqui