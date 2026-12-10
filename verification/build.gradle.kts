plugins { kotlin("jvm") version "2.1.20" }

kotlin {
    compilerOptions { jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17) }
    sourceSets {
        main {
            kotlin.srcDir("../app/src/main/java")
            kotlin.include("**/domain/**", "**/data/model/**", "**/data/repository/**",
                "**/data/local/TodoDataSource.kt")
        }
        test { kotlin.srcDir("../app/src/test/java") }
    }
}
java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}
sourceSets.test { resources.srcDir("../app/src/main/assets") }
dependencies {
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.9.0")
    testImplementation("com.google.code.gson:gson:2.11.0")
    testImplementation("org.jetbrains.kotlinx:kotlinx-coroutines-test:1.9.0")
    testImplementation("junit:junit:4.13.2")
}
tasks.test { testLogging { events("passed", "failed", "skipped") } }
