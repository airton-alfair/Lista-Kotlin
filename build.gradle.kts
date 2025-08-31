// build.gradle.kts da raiz do projeto (Aula07/build.gradle.kts)
plugins {
    // Android Gradle Plugin, sem aplicar no projeto raiz
    id("com.android.application") version "8.1.2" apply false
    // Plugin Kotlin Android, sem aplicar no projeto raiz
    id("org.jetbrains.kotlin.android") version "1.9.0" apply false
    // Se estiver usando KSP, descomente e alinhe versão com Kotlin
    // id("com.google.devtools.ksp") version "1.9.0-1.0.13" apply false
}
