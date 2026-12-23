package ai.mayra.app.aviator.ui

import androidx.lifecycle.Lifecycle
import org.junit.Assert.assertEquals
import org.junit.Test

class BrowserLifecyclePolicyTest {
    @Test
    fun pausesWebViewWhenActivityLeavesForeground() {
        assertEquals(BrowserLifecycleAction.PAUSE, BrowserLifecyclePolicy.actionFor(Lifecycle.Event.ON_PAUSE))
        assertEquals(BrowserLifecycleAction.PAUSE, BrowserLifecyclePolicy.actionFor(Lifecycle.Event.ON_STOP))
    }

    @Test
    fun resumesWebViewWhenActivityReturnsToForeground() {
        assertEquals(BrowserLifecycleAction.RESUME, BrowserLifecyclePolicy.actionFor(Lifecycle.Event.ON_START))
        assertEquals(BrowserLifecycleAction.RESUME, BrowserLifecyclePolicy.actionFor(Lifecycle.Event.ON_RESUME))
    }

    @Test
    fun backgroundAndForegroundTransitionsRemainOrdered() {
        val actions = listOf(
            Lifecycle.Event.ON_PAUSE,
            Lifecycle.Event.ON_STOP,
            Lifecycle.Event.ON_START,
            Lifecycle.Event.ON_RESUME
        ).map(BrowserLifecyclePolicy::actionFor)

        assertEquals(
            listOf(
                BrowserLifecycleAction.PAUSE,
                BrowserLifecycleAction.PAUSE,
                BrowserLifecycleAction.RESUME,
                BrowserLifecycleAction.RESUME
            ),
            actions
        )
    }


    @Test
    fun repeatedPauseAndResumeEventsDoNotRepeatWebViewCalls() {
        val firstPause = BrowserLifecyclePolicy.transition(
            isPaused = false,
            event = Lifecycle.Event.ON_PAUSE
        )
        val duplicateStop = BrowserLifecyclePolicy.transition(
            isPaused = firstPause.isPaused,
            event = Lifecycle.Event.ON_STOP
        )
        val firstStart = BrowserLifecyclePolicy.transition(
            isPaused = duplicateStop.isPaused,
            event = Lifecycle.Event.ON_START
        )
        val duplicateResume = BrowserLifecyclePolicy.transition(
            isPaused = firstStart.isPaused,
            event = Lifecycle.Event.ON_RESUME
        )

        assertEquals(BrowserLifecycleTransition(true, BrowserLifecycleAction.PAUSE), firstPause)
        assertEquals(BrowserLifecycleTransition(true, BrowserLifecycleAction.NONE), duplicateStop)
        assertEquals(BrowserLifecycleTransition(false, BrowserLifecycleAction.RESUME), firstStart)
        assertEquals(BrowserLifecycleTransition(false, BrowserLifecycleAction.NONE), duplicateResume)
    }

    @Test
    fun repeatedBackgroundCyclesEachPauseAndResumeOnce() {
        var isPaused = true
        val events = listOf(
            Lifecycle.Event.ON_START,
            Lifecycle.Event.ON_RESUME,
            Lifecycle.Event.ON_PAUSE,
            Lifecycle.Event.ON_STOP,
            Lifecycle.Event.ON_START,
            Lifecycle.Event.ON_RESUME,
            Lifecycle.Event.ON_PAUSE
        )
        val actions = events.map { event ->
            BrowserLifecyclePolicy.transition(isPaused, event).also {
                isPaused = it.isPaused
            }.action
        }

        assertEquals(
            listOf(
                BrowserLifecycleAction.RESUME,
                BrowserLifecycleAction.NONE,
                BrowserLifecycleAction.PAUSE,
                BrowserLifecycleAction.NONE,
                BrowserLifecycleAction.RESUME,
                BrowserLifecycleAction.NONE,
                BrowserLifecycleAction.PAUSE
            ),
            actions
        )
        assertEquals(true, isPaused)
    }

    @Test
    fun unrelatedEventsPreserveCurrentPauseState() {
        assertEquals(
            BrowserLifecycleTransition(true, BrowserLifecycleAction.NONE),
            BrowserLifecyclePolicy.transition(true, Lifecycle.Event.ON_CREATE)
        )
        assertEquals(
            BrowserLifecycleTransition(false, BrowserLifecycleAction.NONE),
            BrowserLifecyclePolicy.transition(false, Lifecycle.Event.ON_DESTROY)
        )
    }

    @Test
    fun ignoresUnrelatedLifecycleEvents() {
        assertEquals(BrowserLifecycleAction.NONE, BrowserLifecyclePolicy.actionFor(Lifecycle.Event.ON_CREATE))
        assertEquals(BrowserLifecycleAction.NONE, BrowserLifecyclePolicy.actionFor(Lifecycle.Event.ON_DESTROY))
        assertEquals(BrowserLifecycleAction.NONE, BrowserLifecyclePolicy.actionFor(Lifecycle.Event.ON_ANY))
    }
}
