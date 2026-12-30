plugins {
    id("com.android.application") version "8.6.1"
    id("org.jetbrains.kotlin.android") version "2.0.20"
}

val generatedImeRes = layout.buildDirectory.dir("generated/ime-res")

val generateImeResource by tasks.registering(Copy::class) {
    from("method.xml")
    into(generatedImeRes.map { it.dir("xml") })
}

android {
    namespace = "com.kurdkey.keyboard"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.kurdkey.keyboard"
        minSdk = 23
        targetSdk = 28
        versionCode = 1
        versionName = "1.0.0"
    }

    sourceSets["main"].apply {
        manifest.srcFile("AndroidManifest.xml")
        java.srcDirs(".")
        res.srcDir(generatedImeRes)
    }
}


 tasks.named("preBuild").configure {
    dependsOn(generateImeResource)
}
