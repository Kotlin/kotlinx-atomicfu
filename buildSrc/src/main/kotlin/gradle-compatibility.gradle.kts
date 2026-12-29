import org.jetbrains.kotlin.buildtools.api.ExperimentalBuildToolsApi
import org.jetbrains.kotlin.gradle.ExperimentalKotlinGradlePluginApi

plugins {
    kotlin("jvm")
}

project.extra["kotlin.compiler.runViaBuildToolsApi"] = "true"

kotlin {
    @OptIn(ExperimentalBuildToolsApi::class, ExperimentalKotlinGradlePluginApi::class)
    compilerVersion.set(
        versionCatalogs
            .named("libs")
            .findVersion("kotlin-for-gradle-plugin")
            .get()
            .requiredVersion
    )

    // Gradle plugin must be compiled targeting the same Kotlin version as used by Gradle
    @Suppress("DEPRECATION", "DEPRECATION_ERROR", "DEPRECATION_ERROR_MIGRATION_PERIOD_WARNING")
    compilerOptions {
        setWarningsAsErrors(project)
        freeCompilerArgs.add("-Xsuppress-version-warnings")
        languageVersion = org.jetbrains.kotlin.gradle.dsl.KotlinVersion.KOTLIN_1_6
        apiVersion = org.jetbrains.kotlin.gradle.dsl.KotlinVersion.KOTLIN_1_6
    }
}
