plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "{{ cookiecutter.namespace }}"
    compileSdk {
        version = release(libs.versions.android.compileSdk.get().toInt()) {
            minorApiLevel = libs.versions.android.compileSdkMinor.get().toInt()
        }
    }

    defaultConfig {
        applicationId = "{{ cookiecutter.application_id }}"
        minSdk {
            version = release(libs.versions.android.minSdk.get().toInt())
        }
        targetSdk {
            version = release(libs.versions.android.targetSdk.get().toInt())
        }
        versionCode = providers.gradleProperty("app.versionCode").get().toInt()
        versionName = providers.gradleProperty("app.versionName").get()
    }

    androidResources {
        generateLocaleConfig = true
    }

    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }

    buildTypes {
        debug {
            isDefault = true
            versionNameSuffix = "-dbg"
            applicationIdSuffix = ".dbg"
        }
        release {
            versionNameSuffix = "-rls"

            optimization {
                enable = true
            }
        }
    }
    compileOptions {
        isCoreLibraryDesugaringEnabled = true
    }
    buildFeatures {
        buildConfig = true
        compose = true
    }
    bundle {
        language {
            enableSplit = false
        }
    }
}

base {
    archivesName = android.defaultConfig.run {
        "$applicationId-$versionName-b$versionCode"
    }
}

dependencies {
    implementation(projects.shared)
    implementation(projects.network)

    implementation(libs.bundles.metro)

    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.window)
    implementation(libs.androidx.window.core)

    implementation(libs.compose.ui.tooling.preview)
    implementation(libs.compose.foundation)

    implementation(libs.kotlinx.coroutines.android)

    debugImplementation(libs.chucker)
    releaseImplementation(libs.chucker.noop)

    coreLibraryDesugaring(libs.desugar)
}

kotlin {
    jvmToolchain(libs.versions.jvm.toolchain.get().toInt())
}
