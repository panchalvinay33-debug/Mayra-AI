package ai.mayra.app.aviator.ui

import androidx.lifecycle.Lifecycle

internal enum class BrowserLifecycleAction {
    PAUSE,
    RESUME,
    NONE
}

internal data class BrowserLifecycleTransition(
    val isPaused: Boolean,
    val action: BrowserLifecycleAction
)

internal object BrowserLifecyclePolicy {
    fun actionFor(event: Lifecycle.Event): BrowserLifecycleAction = when (event) {
        Lifecycle.Event.ON_PAUSE, Lifecycle.Event.ON_STOP -> BrowserLifecycleAction.PAUSE
        Lifecycle.Event.ON_START, Lifecycle.Event.ON_RESUME -> BrowserLifecycleAction.RESUME
        else -> BrowserLifecycleAction.NONE
    }

    fun transition(isPaused: Boolean, event: Lifecycle.Event): BrowserLifecycleTransition =
        when (actionFor(event)) {
            BrowserLifecycleAction.PAUSE ->
                if (isPaused) {
                    BrowserLifecycleTransition(isPaused = true, action = BrowserLifecycleAction.NONE)
                } else {
                    BrowserLifecycleTransition(isPaused = true, action = BrowserLifecycleAction.PAUSE)
                }

            BrowserLifecycleAction.RESUME ->
                if (isPaused) {
                    BrowserLifecycleTransition(isPaused = false, action = BrowserLifecycleAction.RESUME)
                } else {
                    BrowserLifecycleTransition(isPaused = false, action = BrowserLifecycleAction.NONE)
                }

            BrowserLifecycleAction.NONE ->
                BrowserLifecycleTransition(isPaused = isPaused, action = BrowserLifecycleAction.NONE)
        }
}
