package net.yasseee.compose

import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.WindowPosition
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState

fun main() = application {
    // Sets initial size and position
    val state = rememberWindowState(
        size = DpSize(400.dp, 350.dp),
        position = WindowPosition(300.dp, 300.dp)
    )

    // Sets the title and uses the window state
    Window(
        onCloseRequest = ::exitApplication,
        title = "Local Time App",
        state = state,
        // Make sure that the window is always on top
        alwaysOnTop = true
    ) {
        App()
    }
}
