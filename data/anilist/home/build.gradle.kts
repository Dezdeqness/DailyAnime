plugins {
    alias(libs.plugins.com.dezdeqness.data)
}

android {
    namespace = "com.dezdeqness.data.anilist.home"
}

dependencies {
    implementation(libs.kotlinx.coroutines)

    implementation(project(":common:foundation"))

    implementation(project(":contract:home"))
    implementation(project(":contract:settings"))

    implementation(project(":data:anilist:remote"))
    implementation(project(":data:core"))
}
