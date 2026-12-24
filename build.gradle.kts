buildscript {
    dependencies {
        // AGP 9에 들어 있는 Kotlin 대신, 카드의 기준 버전과 같은 Kotlin으로 앱을 만든다.
        classpath("org.jetbrains.kotlin:kotlin-gradle-plugin:2.5.0")
    }
}
plugins {
    id("com.android.application") version "9.5.3" apply false
    id("org.jetbrains.kotlin.plugin.compose") version "2.5.0" apply false
}
