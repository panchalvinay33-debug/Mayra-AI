package ai.mayra.app.aviator.data

/**
 * Limits WebStorage deletion to origins covered by the already-approved HTTPS host policy.
 * Android CookieManager exposes app-WebView-wide cookie deletion, not per-origin deletion.
 */
internal object StarkBetSiteDataPolicy {
    fun allowedOrigins(origins: Set<String>): List<String> =
        origins.filter(StarkBetUrlPolicy::isAllowed).sorted()
}
