package ru.kislball.proctolog

import java.nio.file.Files
import java.util.Properties
import kotlin.io.path.Path

fun main(args: Array<String>) {
    val properties = Properties()
    val configPath = Path(args.getOrNull(0) ?: "proctolog.properties")
    properties.load(Files.newInputStream(configPath))

    val config = Config(properties)
    println("Loaded config: sending screenshots from ${config.host} to ${config.client}")

    Bot(config).startPolling()
}
