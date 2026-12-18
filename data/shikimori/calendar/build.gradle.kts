plugins {
    alias(libs.plugins.com.dezdeqness.data)
}

android {
    namespace = "com.dezdeqness.data.shikimori.calendar"
}

dependencies {
    implementation(project(":contract:calendar"))
    implementation(project(":contract:settings"))
    implementation(project(":contract:anime"))

    implementation(project(":data:core"))

    implementation(libs.square.retrofit)
    implementation(libs.square.moshi)
}
