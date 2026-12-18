plugins {
    alias(libs.plugins.com.dezdeqness.data)
}

android {
    namespace = "com.dezdeqness.data.shikimori.person"
}

dependencies {
    implementation(project(":contract:person"))
    implementation(project(":contract:anime"))

    implementation(project(":data:core"))
    implementation(project(":common:foundation"))

    implementation(libs.square.retrofit)
    implementation(libs.square.moshi)
}
