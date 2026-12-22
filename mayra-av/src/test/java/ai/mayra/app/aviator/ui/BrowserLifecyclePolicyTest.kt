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
    fun ignoresUnrelatedLifecycleEvents() {
        assertEquals(BrowserLifecycleAction.NONE, BrowserLifecyclePolicy.actionFor(Lifecycle.Event.ON_CREATE))
        assertEquals(BrowserLifecycleAction.NONE, BrowserLifecyclePolicy.actionFor(Lifecycle.Event.ON_DESTROY))
        assertEquals(BrowserLifecycleAction.NONE, BrowserLifecyclePolicy.actionFor(Lifecycle.Event.ON_ANY))
    }
}
