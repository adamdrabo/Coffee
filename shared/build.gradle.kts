import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.android.kmp.library)
    alias(libs.plugins.kotlin.compose)
    id("org.jetbrains.compose") version "1.13.0"
}

kotlin {
    android {
        namespace = "com.adamdrabo.coffee.shared"
        compileSdk {
            version = release(37) { minorApiLevel = 1 }
        }
        minSdk = 26
        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_11)
        }
        androidResources {
            enable = true
        }
    }

    listOf(iosArm64(), iosSimulatorArm64()).forEach { target ->
        target.binaries.framework {
            baseName = "Shared"
            isStatic = true
        }
    }

    sourceSets {
        commonMain.dependencies {
            implementation("org.jetbrains.compose.runtime:runtime:1.13.0")
            api("org.jetbrains.compose.material3:material3:1.13.0-rc01")
            api("org.jetbrains.compose.material:material-icons-extended:1.7.3")
            implementation("org.jetbrains.compose.ui:ui-tooling-preview:1.13.0")
            implementation("org.jetbrains.androidx.navigation:navigation-compose:2.10.0")
            api("org.jetbrains.compose.components:components-resources:1.13.0")
            api("org.jetbrains.kotlinx:kotlinx-datetime:0.8.0")
        }
    }
}

compose.resources {
    publicResClass = true
    packageOfResClass = "com.adamdrabo.coffee.resources"
    generateResClass = always
}