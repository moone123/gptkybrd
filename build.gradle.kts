plugins {
    id("com.android.application") version "8.7.3"
    id("org.jetbrains.kotlin.android") version "2.0.21"
}

android {
    namespace = "com.kurdappdev.kurdkey"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.kurdappdev.kurdkey"
        minSdk = 23
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }

    sourceSets["main"].apply {
        manifest.srcFile("AndroidManifest.xml")
        java.srcDirs(".")
        res.srcDir(layout.buildDirectory.dir("generated/kurdkey-res"))
    }
}

val generateKeyboardResources by tasks.registering(Copy::class) {
    from("method.xml")
    into(layout.buildDirectory.dir("generated/kurdkey-res/xml"))
    rename { "method.xml" }
}

tasks.named("preBuild").configure {
    dependsOn(generateKeyboardResources)
}
