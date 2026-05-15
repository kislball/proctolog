package ru.kislball.proctolog

import java.net.Authenticator
import java.net.InetSocketAddress
import java.net.PasswordAuthentication
import java.net.Proxy
import java.util.Properties

class Config(
    val botToken: String,
    val client: Long,
    val host: Long,
    val socksProxy: ProxyParams?,
) {
    constructor(properties: Properties) : this(
        botToken = properties.getProperty("botToken"),
        client = properties.getProperty("client").toLong(),
        host = properties.getProperty("host").toLong(),
        socksProxy = ProxyParams.from(properties),
    )

    data class ProxyParams(
        val socksHost: String,
        val socksPort: Int,
        val socksUser: String,
        val socksPass: String,
    ) {
        val socketAddress: InetSocketAddress
            get() = InetSocketAddress(socksHost, socksPort)

        fun makeProxy(): Proxy {
            Authenticator.setDefault(
                object : Authenticator() {
                    override fun getPasswordAuthentication(): PasswordAuthentication? {
                        val isMatchingProxy = requestorType == RequestorType.PROXY &&
                            requestingHost.equals(socksHost, ignoreCase = true) &&
                            requestingPort == socksPort

                        return if (isMatchingProxy) {
                            PasswordAuthentication(socksUser, socksPass.toCharArray())
                        } else {
                            null
                        }
                    }
                },
            )

            return Proxy(Proxy.Type.SOCKS, socketAddress)
        }

        companion object {
            fun from(properties: Properties): ProxyParams? {
                val socksEnabled = properties.getProperty("socksEnabled")
                    ?.toBooleanStrictOrNull()
                    ?: true

                if (!socksEnabled) {
                    return null
                }

                val socksHost = properties.getProperty("socksHost")?.takeIf(String::isNotBlank)
                val socksPort = properties.getProperty("socksPort")?.takeIf(String::isNotBlank)
                val socksUser = properties.getProperty("socksUser")?.takeIf(String::isNotBlank)
                val socksPass = properties.getProperty("socksPass")?.takeIf(String::isNotBlank)

                if (socksHost == null && socksPort == null && socksUser == null && socksPass == null) {
                    return null
                }

                requireNotNull(socksHost) { "socksHost is required when proxy is configured" }
                requireNotNull(socksPort) { "socksPort is required when proxy is configured" }
                requireNotNull(socksUser) { "socksUser is required when proxy is configured" }
                requireNotNull(socksPass) { "socksPass is required when proxy is configured" }

                return ProxyParams(
                    socksHost = socksHost,
                    socksPort = socksPort.toInt(),
                    socksUser = socksUser,
                    socksPass = socksPass,
                )
            }
        }
    }
}
