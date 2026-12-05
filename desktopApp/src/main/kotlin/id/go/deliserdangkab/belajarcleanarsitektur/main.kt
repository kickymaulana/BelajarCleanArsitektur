package id.go.deliserdangkab.belajarcleanarsitektur

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import id.go.deliserdangkab.belajarcleanarsitektur.di.initKoin

fun main() {
    initKoin()
    application {
        Window(
            onCloseRequest = ::exitApplication,
            title = "BelajarCleanArsitektur",
        ) {
            App()
        }
    }
}
