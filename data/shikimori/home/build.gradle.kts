plugins {
    alias(libs.plugins.com.dezdeqness.data)
}

android {
    namespace = "com.dezdeqness.data.shikimori.home"
}

dependencies {
    implementation(libs.kotlinx.coroutines)

    implementation(project(":common:foundation"))

    implementation(project(":contract:home"))
    implementation(project(":contract:settings"))

    implementation(project(":data:core"))
}
