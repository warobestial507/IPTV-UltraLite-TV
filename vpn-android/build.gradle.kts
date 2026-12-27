import java.io.File

plugins {
    id("com.android.library")
}

// The standalone root and the host's library project have different AGP identities.
// Sharing merger state between them produces duplicate assets/native inputs on Windows.
if (rootProject.name == "nuvio-vpn-android") {
    layout.buildDirectory.set(layout.projectDirectory.dir("build/standalone"))
}

android {
    namespace = "com.nuvio.vpn.android"
    compileSdk = 36
    ndkVersion = "29.0.14206865"
    defaultConfig {
        minSdk = 24
        consumerProguardFiles("consumer-rules.pro")
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
    testOptions { unitTests.isIncludeAndroidResources = true }
    sourceSets {
        getByName("test").java.srcDir("src/sharedTest/java")
    }
}

dependencies {
    implementation(project(":vpn-core"))
    implementation("com.wireguard.android:tunnel:1.0.20260102")
    implementation("com.squareup.okhttp3:okhttp:4.12.0")
    compileOnly("androidx.media3:media3-datasource:1.8.0")
    testImplementation("androidx.media3:media3-datasource:1.8.0")
    testImplementation("junit:junit:4.13.2")
    testImplementation("org.robolectric:robolectric:4.17")
}
