package ai.mayra.app.aviator.data

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class StarkBetUrlPolicyTest {
    @Test
    fun acceptsOnlyHttpsApprovedHostAndItsSubdomains() {
        assertTrue(StarkBetUrlPolicy.isAllowed("https://starkbetwebsite.com/"))
        assertTrue(StarkBetUrlPolicy.isAllowed("https://www.starkbetwebsite.com/aviator"))
        assertTrue(StarkBetUrlPolicy.isAllowed("HTTPS://GAME.STARKBETWEBSITE.COM/"))
        assertTrue(StarkBetUrlPolicy.isAllowed("https://starkbetwebsite.com/?currency=INR"))
    }

    @Test
    fun rejectsInsecureLookalikeAndUnapprovedDestinations() {
        assertFalse(StarkBetUrlPolicy.isAllowed("http://starkbetwebsite.com/"))
        assertFalse(StarkBetUrlPolicy.isAllowed("https://starkbetwebsite.com.evil.example/"))
        assertFalse(StarkBetUrlPolicy.isAllowed("https://evil-starkbetwebsite.com/"))
        assertFalse(StarkBetUrlPolicy.isAllowed("https://starkbetwebsite.com.evil/"))
        assertFalse(StarkBetUrlPolicy.isAllowed("https://example.com/"))
        assertFalse(StarkBetUrlPolicy.isAllowed("file:///etc/passwd"))
    }

    @Test
    fun rejectsCredentialInjectionAndUnexpectedPorts() {
        assertFalse(StarkBetUrlPolicy.isAllowed("https://user@starkbetwebsite.com/"))
        assertFalse(StarkBetUrlPolicy.isAllowed("https://starkbetwebsite.com:8443/"))
        assertFalse(StarkBetUrlPolicy.isAllowed("https://starkbetwebsite.com./"))
        assertFalse(StarkBetUrlPolicy.isAllowed("https://"))
        assertFalse(StarkBetUrlPolicy.isAllowed(""))
    }
}
