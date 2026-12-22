package dev.atsushieno.midicci

import android.os.Bundle
import android.view.WindowInsets
import org.libsdl.app.SDLActivity

class MainActivity : SDLActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        SDLActivity.getContentView()?.setOnApplyWindowInsetsListener { layout, insets ->
            val safe = insets.getInsets(WindowInsets.Type.systemBars() or WindowInsets.Type.displayCutout())
            layout.setPadding(safe.left, safe.top, safe.right, safe.bottom)
            insets.inset(safe)
        }
    }
}
