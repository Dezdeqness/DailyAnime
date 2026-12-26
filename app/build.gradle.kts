import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.ksp)
    id("kotlin-parcelize")
    id("com.google.gms.google-services")
    alias(libs.plugins.com.dezdeqness.compose)
    alias(libs.plugins.com.dezdeqness.room)
    alias(libs.plugins.com.dezdeqness.firebase)
    alias(libs.plugins.com.dezdeqness.config)
    alias(libs.plugins.com.dezdeqness.detekt)
    alias(libs.plugins.screenshot)
    alias(libs.plugins.kotlin.serialization)
    id("jacoco")
}

jacoco {
    toolVersion = "0.8.14"
}

val appVersionName = version.toString()

println("Version name: $appVersionName")

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(21))
    }
}

kotlin {
    jvmToolchain(21)
}

android {
    packaging {
        resources {
            excludes += "/META-INF/NOTICE"
            excludes += "/META-INF/NOTICE.md"
            excludes += "/META-INF/LICENSE"
            excludes += "/META-INF/LICENSE.md"
            excludes += "/META-INF/LICENSE-notice.md"
        }
    }

    defaultConfig {
        applicationId = "com.dezdeqness"
        versionCode = project.getParsedVersionCode(project.name)
        versionName = appVersionName

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    signingConfigs {
        create("release") {
            val keystoreFile = System.getenv("KEYSTORE_FILE")
            val keystorePassword = System.getenv("KEYSTORE_PASSWORD")
            val keyAlias = System.getenv("KEY_ALIAS")
            val keyPassword = System.getenv("KEY_PASSWORD")

            if (keystoreFile != null &&
                keystorePassword != null &&
                keyAlias != null &&
                keyPassword != null
            ) {
                storeFile = file(keystoreFile)
                storePassword = keystorePassword
                this.keyAlias = keyAlias
                this.keyPassword = keyPassword
            } else {
                val propsFile = rootProject.file("build.properties")

                val props = Properties().apply {
                    load(propsFile.inputStream())
                }

                this.keyAlias = props["keystore.key.alias"] as String
                this.keyPassword = props["keystore.key.password"] as String
                storeFile = file(props["keystore.release"] as String)
                storePassword = props["keystore.password"] as String
            }
        }
    }

    buildFeatures {
        viewBinding = true
        buildConfig = true
    }

    buildTypes {
        getByName("release") {
            isMinifyEnabled = true
            isShrinkResources = true
            isDebuggable = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro",
            )
            signingConfig = signingConfigs.getByName("release")
        }

        getByName("debug") {
            isMinifyEnabled = false
            isDebuggable = true
            applicationIdSuffix = ".debug"
            proguardFiles("proguard-rules.pro")
        }

        create("qa") {
            initWith(getByName("debug"))
            applicationIdSuffix = ".qa"
            signingConfig = signingConfigs.getByName("release")
        }
    }

    compileOptions {
        val javaVersion = JavaVersion.VERSION_21
        sourceCompatibility = javaVersion
        targetCompatibility = javaVersion
    }

    namespace = "com.dezdeqness"

    experimentalProperties["android.experimental.enableScreenshotTest"] = true
}

dependencies {
    // Dagger
    implementation(libs.dagger.dagger)
    ksp(libs.dagger.compilier)

    // Network
    implementation(libs.square.okhttp)
    implementation(libs.square.logging)
    implementation(libs.square.retrofit)
    implementation(libs.square.moshi)
    implementation(libs.square.scalars)
    implementation(libs.apollo.runtime)

    implementation(libs.kotlinx.serialization)

    // Chucker
    debugImplementation(libs.chucker.library)
    releaseImplementation(libs.chucker.noop)
    add("qaImplementation", libs.chucker.library)

    // Coroutines
    implementation(libs.kotlinx.coroutines)
    implementation(libs.kotlinx.coroutinesAndroid)

    // Lifecycle
    implementation(libs.androidx.lifecycle.runtime)
    implementation(libs.androidx.lifecycle.viewmodel)
    implementation(libs.androidx.lifecycle.compose)

    // Material Design
    implementation(libs.google.material)

    // Core
    implementation(libs.androidx.core)

    // Appcompat
    implementation(libs.androidx.appcompat)

    // Fragment
    implementation(libs.androidx.fragment)

    // Collection
    implementation(libs.androidx.collection)

    // Unit Testing
    testImplementation(libs.junit.api)
    testImplementation(libs.junit.engine)
    testImplementation(libs.turbine)
    testImplementation(libs.kotlinx.coroutines.test)

    // Android Testing
    testImplementation(libs.androidx.test.junit)
    testImplementation(libs.androidx.test.espresso)

    // Compose
    implementation(libs.lottie.compose)

    // Mock
    testImplementation(libs.mockk.mockk)

    // Coil
    implementation(libs.coil.compose)
    implementation(libs.coil)
    implementation(libs.coil.gif)

    // Datastore
    implementation(libs.androidx.datastore.preferences)

    // Crypto
    implementation(libs.google.tink)
    implementation(libs.protobuf.javalite)

    // LeakCanary
    debugImplementation(libs.leak.canary)
    add("qaImplementation", libs.leak.canary)

    // Common
    implementation(project(":common:foundation-ui"))
    implementation(project(":common:foundation"))

    // Shared
    implementation(project(":shared:shared-presentation"))
    implementation(project(":shared:shared-domain"))

    // Androidx
    implementation(libs.androidx.browser)

    implementation(libs.elmslie.core)
    implementation(project(":common:architecture"))

    implementation(project(":data:core"))
    implementation(project(":data:shikimori:anime"))
    implementation(project(":data:shikimori:searchfilter"))
    implementation(project(":data:shikimori:home"))
    implementation(project(":data:shikimori:history"))
    implementation(project(":data:shikimori:calendar"))
    implementation(project(":data:shikimori:character"))
    implementation(project(":data:shikimori:person"))
    implementation(project(":data:shikimori:achievements"))
    implementation(project(":data:shikimori:topic"))
    implementation(project(":data:shikimori:forum"))
    implementation(project(":data:analytics"))
    implementation(project(":data:user"))
    implementation(project(":data:anilist:remote"))
    implementation(project(":data:anilist:anime"))
    implementation(project(":data:anilist:home"))
    implementation(project(":domain:core"))
    implementation(project(":domain:anime"))
    implementation(project(":domain:userrate"))
    implementation(project(":domain:auth"))
    implementation(project(":domain:forum"))
    implementation(project(":domain:topic"))
    implementation(project(":domain:history"))
    implementation(project(":domain:favourite"))

    implementation(project(":contract:auth"))
    implementation(project(":contract:history"))
    implementation(project(":contract:user"))
    implementation(project(":contract:anime"))
    implementation(project(":contract:settings"))
    implementation(project(":contract:favourite"))
    implementation(project(":contract:topic"))
    implementation(project(":contract:forum"))
    implementation(project(":contract:filter"))
    implementation(project(":contract:achievements"))
    implementation(project(":contract:calendar"))
    implementation(project(":contract:character"))
    implementation(project(":contract:home"))
    implementation(project(":contract:person"))
    implementation(project(":contract:userrate"))
    implementation(project(":contract:source"))

    implementation(project(":feature:achievements"))
    implementation(project(":feature:auth"))
    implementation(project(":feature:calendar"))
    implementation(project(":feature:screenshotviewer"))
    implementation(project(":feature:history"))
    implementation(project(":feature:home"))
    implementation(project(":feature:favourite"))
    implementation(project(":feature:onboarding"))
    implementation(project(":feature:personallist"))
    implementation(project(":feature:profile"))
    implementation(project(":feature:userrate"))
    implementation(project(":feature:search"))
    implementation(project(":feature:searchfilter"))
    implementation(project(":feature:settings"))
    implementation(project(":feature:stats"))
    implementation(project(":feature:topics"))
    implementation(project(":feature:topicdetails"))
    implementation(project(":feature:forum"))
    implementation(project(":feature:details:common"))
    implementation(project(":feature:details:anime"))
    implementation(project(":feature:details:character"))
    implementation(project(":feature:details:person"))
    implementation(project(":feature:details:related"))

    screenshotTestImplementation(libs.androidx.compose.ui.tooling)
}

fun Project.getParsedVersionCode(projectName: String): Int {
    println("Project name: $projectName")
    val versionName = properties["version"].toString()

    val versionWithoutHash = versionName.split("-")[0]
    val parts = versionWithoutHash.split(".")
    println("Parts: $parts")

    if (parts.size != 3) {
        throw IllegalArgumentException(
            "Version name must have three parts: major.minor.patch (optional: -hash)",
        )
    }

    val major = parts[0].toInt()
    val minor = parts[1].toInt()
    val patch = parts[2].toInt()

    val buildNumber = System.getenv("BUILD_NUMBER")?.toIntOrNull()
        ?: properties["buildNumber"]?.toString()?.toIntOrNull()
        ?: 999

    println("Version is $versionName")
    println("Major: $major")
    println("Minor: $minor")
    println("Patch: $patch")
    println("Build number: $buildNumber")

    val versionCode = major * 10000000 + minor * 100000 + patch * 1000 + buildNumber
    println("Version code: $versionCode")

    return versionCode
}
