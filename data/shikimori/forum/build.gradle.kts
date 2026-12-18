plugins {
    alias(libs.plugins.com.dezdeqness.data)
}

android {
    namespace = "com.dezdeqness.data.shikimori.forum"
}

dependencies {
    implementation(project(":contract:forum"))
    implementation(project(":contract:topic"))

    implementation(project(":data:core"))

    implementation(libs.square.retrofit)
}
