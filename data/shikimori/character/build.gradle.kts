plugins {
    alias(libs.plugins.com.dezdeqness.data)
}

android {
    namespace = "com.dezdeqness.data.shikimori.character"
}

dependencies {
    implementation(project(":contract:character"))
    implementation(project(":contract:anime"))

    implementation(project(":data:core"))

    implementation(libs.square.retrofit)
}
