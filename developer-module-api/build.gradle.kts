plugins {
    id("com.android.library")
    id("maven-publish")
}

android {
    namespace = "com.kos.developermoduleapi"
    compileSdk = 36

    defaultConfig {
        minSdk = 24
        consumerProguardFiles("consumer-rules.pro")
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    publishing {
        singleVariant("release") {
            withSourcesJar()
        }
    }
}

publishing {
    publications {
        register<MavenPublication>("release") {
            groupId = "com.kos"
            artifactId = "developer-module-api"
            version = "1.0"

            afterEvaluate {
                from(components["release"])
            }

            pom {
                name.set("KOS Developer Module API")
                description.set("Public compile-time API for KOS Developer Space modules.")
                url.set("https://github.com/princeInjector/KOSDeveloperModuleApi")
                developers {
                    developer {
                        id.set("princeInjector")
                    }
                }
                scm {
                    url.set("https://github.com/princeInjector/KOSDeveloperModuleApi")
                    connection.set("scm:git:https://github.com/princeInjector/KOSDeveloperModuleApi.git")
                    developerConnection.set("scm:git:https://github.com/princeInjector/KOSDeveloperModuleApi.git")
                }
            }
        }
    }

    repositories {
        maven {
            name = "publicRepo"
            url = rootProject.layout.projectDirectory.dir("maven").asFile.toURI()
        }
    }
}
