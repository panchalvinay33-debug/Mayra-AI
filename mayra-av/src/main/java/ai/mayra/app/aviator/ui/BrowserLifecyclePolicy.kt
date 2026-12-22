package ai.mayra.app.aviator.ui

import androidx.lifecycle.Lifecycle

internal enum class BrowserLifecycleAction {
    PAUSE,
    RESUME,
    NONE
}

internal object BrowserLifecyclePolicy {
    fun actionFor(event: Lifecycle.Event): BrowserLifecycleAction = when (event) {
        Lifecycle.Event.ON_PAUSE, Lifecycle.Event.ON_STOP -> BrowserLifecycleAction.PAUSE
        Lifecycle.Event.ON_START, Lifecycle.Event.ON_RESUME -> BrowserLifecycleAction.RESUME
        else -> BrowserLifecycleAction.NONE
    }
}
