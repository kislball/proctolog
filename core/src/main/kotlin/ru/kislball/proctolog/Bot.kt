package ru.kislball.proctolog

import com.github.kotlintelegrambot.bot
import com.github.kotlintelegrambot.dispatch
import com.github.kotlintelegrambot.dispatcher.command
import com.github.kotlintelegrambot.dispatcher.text
import com.github.kotlintelegrambot.entities.ChatId
import com.github.kotlintelegrambot.entities.KeyboardReplyMarkup
import com.github.kotlintelegrambot.entities.TelegramFile.ByFile
import com.github.kotlintelegrambot.entities.keyboard.KeyboardButton
import java.net.Proxy

class Bot(
    private val config: Config,
) {
    private val telegram = bot {
        token = config.botToken
        proxy = config.socksProxy?.makeProxy() ?: Proxy.NO_PROXY
        dispatch {
            command("start") {
                val authorId = message.from?.id ?: return@command
                if (authorId != config.client && authorId != config.host) return@command

                bot.sendMessage(
                    ChatId.fromId(message.chat.id),
                    "Нажми на кнопку ниже, чтобы отправить client скриншот.\n\nВсе остальные сообщения будут пересылаться в чат другому.",
                    replyMarkup = KeyboardReplyMarkup(
                        KeyboardButton(SCREENSHOT_BUTTON),
                    ),
                )
            }
            text(SCREENSHOT_BUTTON) {
                val authorId = message.from?.id ?: return@text
                if (authorId != config.client && authorId != config.host) return@text

                try {
                    val screen = Screenshot()
                    bot.sendPhoto(
                        ChatId.fromId(config.client),
                        ByFile(screen.tempFile.toFile()),
                    )
                } catch (e: Exception) {
                    bot.sendMessage(
                        ChatId.fromId(message.chat.id),
                        "Произошла ошибка при создании скриншота",
                    )
                    println(e.stackTraceToString())
                }
            }
            text {
                val authorId = message.from?.id ?: return@text
                if (authorId != config.client && authorId != config.host) return@text
                if (message.text == SCREENSHOT_BUTTON) return@text

                val other = if (authorId == config.client) {
                    config.host
                } else {
                    config.client
                }

                bot.copyMessage(
                    ChatId.fromId(other),
                    ChatId.fromId(authorId),
                    messageId = message.messageId,
                )
            }
        }
    }

    fun startPolling() {
        telegram.startPolling()
    }
}
