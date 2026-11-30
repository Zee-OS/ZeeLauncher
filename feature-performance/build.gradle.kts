plugins {
    alias(libs.plugins.zee.android.feature)
}

android {
    namespace = "com.zeelauncher.feature_performance"
}

dependencies {
    implementation(projects.corePerformance)
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.lifecycle.runtime.ktx)
}
