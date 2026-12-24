import java.util.Properties

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.plugin.compose")
}

// 서명 키는 저장소 밖에 둔다. 이 파일이 없으면 서명하지 않은 APK가 나온다. (README 참고)
val signing = Properties().apply {
    val file = System.getenv("CODE_FIVE_SIGNING")?.let(::file) ?: return@apply
    file.inputStream().use(::load)
    setProperty("storeFile", file.resolveSibling(getProperty("storeFile")).path)
}

android {
    namespace = "io.github.samiblog.codefive"
    compileSdk = 37

    defaultConfig {
        applicationId = "io.github.samiblog.codefive"
        minSdk = 26
        targetSdk = 36
        versionCode = (findProperty("versionCode") as String?)?.toInt() ?: 1
        versionName = "0.1.${versionCode}"
    }

    if (!signing.isEmpty) {
        signingConfigs.create("release") {
            storeFile = file(signing.getProperty("storeFile"))
            storePassword = signing.getProperty("storePassword")
            keyAlias = signing.getProperty("keyAlias")
            keyPassword = signing.getProperty("storePassword")
        }
    }
    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"))
            signingConfig = signingConfigs.findByName("release")
        }
    }
    buildFeatures { compose = true }
    // 카드 마크다운을 그대로 앱 안에 담는다.
    sourceSets["main"].assets.directories.add("../cards")
    dependenciesInfo {
        includeInApk = false
        includeInBundle = false
    }
}

dependencies {
    implementation(platform("androidx.compose:compose-bom:2026.09.00"))
    implementation("androidx.compose.foundation:foundation")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.activity:activity-compose:1.12.0")
    implementation("androidx.core:core-ktx:1.17.0")
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.10.0")
    testImplementation("junit:junit:4.13.2")
}
