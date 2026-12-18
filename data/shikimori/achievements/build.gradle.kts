plugins {
    alias(libs.plugins.com.dezdeqness.data)
}

android {
    namespace = "com.dezdeqness.data.shikimori.achievements"
}

dependencies {
    implementation(project(":contract:achievements"))

    implementation(project(":data:core"))

    implementation(libs.square.retrofit)
    implementation(libs.square.moshi)
}
