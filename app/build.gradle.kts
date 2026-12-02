plugins { id("com.android.application"); id("org.jetbrains.kotlin.android") }
android { namespace = "Com.nexus.project"; compileSdk = 36; defaultConfig { applicationId = "Com.nexus.project"; minSdk = 23; targetSdk = 36; versionCode = 1; versionName = "1.0.0" }; compileOptions { sourceCompatibility = JavaVersion.VERSION_17; targetCompatibility = JavaVersion.VERSION_17 } }
kotlin { compilerOptions { jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17) } }
