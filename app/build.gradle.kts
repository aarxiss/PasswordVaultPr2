plugins { id("com.android.application") }
android {
    namespace = "com.example.utilityhub"
    compileSdk = 36
    defaultConfig { applicationId = "com.example.utilityhub"; minSdk = 24; targetSdk = 35; versionCode = 1; versionName = "1.0" }
    buildFeatures { viewBinding = false }
    compileOptions { sourceCompatibility = JavaVersion.VERSION_11; targetCompatibility = JavaVersion.VERSION_11 }
}
dependencies { implementation("androidx.biometric:biometric:1.1.0") }
