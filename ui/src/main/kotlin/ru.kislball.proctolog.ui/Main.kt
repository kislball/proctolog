package ru.kislball.proctolog.ui

import tornadofx.App
import tornadofx.View
import tornadofx.button
import tornadofx.label
import tornadofx.textfield
import tornadofx.vbox

class MainView : View() {
    override val root = vbox {
        textfield {
            promptText = "Токен бота"
        }
        textfield {
            promptText = "Помощник"
        }
        textfield {
            promptText = "Хост"
        }
        button {
            label("Запустить бота")
        }
    }
}

class Main : App(MainView::class)
