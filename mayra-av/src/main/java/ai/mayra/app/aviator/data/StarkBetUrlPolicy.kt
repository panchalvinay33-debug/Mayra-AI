package ai.mayra.app.aviator.data

import java.net.URI
import java.util.Locale

/**
 * Restricts top-level browser navigation to the owner-confirmed StarkBet host.
 * Redirect destinations are subject to the same policy as manually entered URLs.
 */
object StarkBetUrlPolicy {
    private const val APPROVED_HOST = "starkbetwebsite.com"

    fun isAllowed(rawUrl: String): Boolean {
        if (rawUrl.isBlank() || rawUrl.any { it.isWhitespace() }) return false
        val uri = runCatching { URI(rawUrl) }.getOrNull() ?: return false
        if (!uri.scheme.equals("https", ignoreCase = true)) return false
        if (uri.rawUserInfo != null) return false
        if (uri.port != -1 && uri.port != 443) return false

        val host = uri.host?.lowercase(Locale.ROOT) ?: return false
        if (host.endsWith(".")) return false
        return host == APPROVED_HOST || host.endsWith(".$APPROVED_HOST")
    }
}
