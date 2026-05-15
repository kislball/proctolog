plugins {
    application
    kotlin("jvm")
    id("com.diffplug.spotless")
}

group = "ru.kislball"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
    maven {
        url = uri("https://jitpack.io")
    }
}

dependencies {
    testImplementation(kotlin("test"))
    implementation("io.github.kotlin-telegram-bot.kotlin-telegram-bot:telegram:6.3.0")
    implementation("com.squareup.retrofit2:retrofit:3.0.0")
}

kotlin {
    jvmToolchain(25)
}

tasks.test {
    useJUnitPlatform()
}

spotless {
    val ktlintConfig = mapOf(
        "indent_style" to "space",
        "indent_size" to "4",
        "tab_width" to "4",
        "ij_kotlin_continuation_indent_size" to "4",
    )

    kotlin {
        target("src/**/*.kt")
        ktlint().editorConfigOverride(ktlintConfig)
        trimTrailingWhitespace()
        endWithNewline()
    }

    kotlinGradle {
        target("*.gradle.kts")
        ktlint().editorConfigOverride(ktlintConfig)
        trimTrailingWhitespace()
        endWithNewline()
    }
}

application {
    mainClass = "ru.kislball.proctolog.MainKt"
}
