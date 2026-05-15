plugins {
    application
    kotlin("jvm")
    id("com.diffplug.spotless")
    id("org.openjfx.javafxplugin")
}

group = "ru.kislball"
version = "1.0-SNAPSHOT"

dependencies {
    implementation(project(":core"))
    implementation("no.tornado:tornadofx:1.7.20")
}

repositories {
    mavenCentral()
    maven {
        url = uri("https://jitpack.io")
    }
}

kotlin {
    jvmToolchain(25)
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
    mainClass = "ru.kislball.proctolog.ui.Main"
}

javafx {
    version = "25"
    modules("javafx.controls", "javafx.fxml")
}
