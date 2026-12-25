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
        versionCode = (findProperty("versionCode") as String?)?.toInt() ?: 4
        versionName = "0.4.0"
        buildConfigField("String", "CARDS_URL", "\"https://raw.githubusercontent.com/samiblog/code-five/cards/v2/cards.txt\"")
        manifestPlaceholders["cleartext"] = "false"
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
        // 끊긴 내려받기나 망가진 카드를 시험할 때만 쓴다. 카드를 시험용 컴퓨터에서 받는 것 말고는 release와 같다. 나눠 주지 않는다.
        create("trial") {
            initWith(getByName("release"))
            buildConfigField("String", "CARDS_URL", "\"http://10.0.2.2:8000/cards.txt\"")
            manifestPlaceholders["cleartext"] = "true"
        }
    }
    buildFeatures {
        compose = true
        buildConfig = true
    }
    // 카드와 과정의 마크다운을 그대로 앱 안에 담는다.
    sourceSets["main"].assets.directories.addAll(listOf("../cards", "../lessons"))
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
