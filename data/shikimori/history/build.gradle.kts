plugins {
    alias(libs.plugins.com.dezdeqness.data)
}

android {
    namespace = "com.dezdeqness.data.shikimori.history"
}

dependencies {
    implementation(libs.kotlinx.coroutines)

    implementation(project(":common:foundation"))

    implementation(project(":contract:history"))

    implementation(project(":data:core"))
}
