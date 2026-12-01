package {{ cookiecutter.namespace }}

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import {{ cookiecutter.namespace }}.core.PlatformConfig
import com.kroegerama.kmp.kaiteki.PlatformContext

fun main() {
    PlatformContext.initialize("{{ cookiecutter.application_id }}")
    Init.initAll(
        PlatformConfig(
            isDebug = true,
        )
    )
    System.setProperty("apple.awt.application.appearance", "system")

    application {
        Window(
            onCloseRequest = ::exitApplication,
            title = "{{ cookiecutter.app_name }}",
        ) {
            App()
        }
    }
}
