plugins {
    alias(libs.plugins.com.dezdeqness.data)
}

android {
    namespace = "com.dezdeqness.data.shikimori.searchfilter"
}

dependencies {
    implementation(project(":contract:anime"))
    implementation(project(":contract:filter"))

    implementation(project(":data:core"))
}
