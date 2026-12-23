package ai.mayra.app.aviator.data

import org.junit.Assert.assertEquals
import org.junit.Test

class StarkBetSiteDataPolicyTest {
    @Test
    fun cleanupIncludesOnlyApprovedHttpsHostAndSubdomains() {
        val origins = setOf(
            "https://starkbetwebsite.com",
            "https://www.starkbetwebsite.com",
            "https://game.starkbetwebsite.com",
            "http://starkbetwebsite.com",
            "https://starkbetwebsite.com.evil.example",
            "https://example.com"
        )

        assertEquals(
            listOf(
                "https://game.starkbetwebsite.com",
                "https://starkbetwebsite.com",
                "https://www.starkbetwebsite.com"
            ),
            StarkBetSiteDataPolicy.allowedOrigins(origins)
        )
    }

    @Test
    fun cleanupReturnsEmptyListWhenNoApprovedOriginsExist() {
        assertEquals(
            emptyList<String>(),
            StarkBetSiteDataPolicy.allowedOrigins(setOf("https://unrelated.example"))
        )
    }
}
