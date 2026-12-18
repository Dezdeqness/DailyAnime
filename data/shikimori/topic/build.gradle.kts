plugins {
    alias(libs.plugins.com.dezdeqness.data)
}

android {
    namespace = "com.dezdeqness.data.shikimori.topic"
}

dependencies {
    implementation(project(":contract:topic"))
    implementation(project(":contract:anime"))
    implementation(project(":contract:core"))

    implementation(project(":data:core"))

    implementation(libs.square.retrofit)
    implementation(libs.square.moshi)
}
