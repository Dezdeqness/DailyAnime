plugins {
    alias(libs.plugins.com.dezdeqness.data)
}

android {
    namespace = "com.dezdeqness.data.shikimori.home"
}

dependencies {
    implementation(project(":contract:anime"))
    implementation(project(":contract:home"))
    implementation(project(":contract:settings"))

    implementation(project(":data:core"))
}
