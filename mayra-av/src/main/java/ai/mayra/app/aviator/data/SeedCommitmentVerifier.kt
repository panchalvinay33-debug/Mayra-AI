package ai.mayra.app.aviator.data

import java.security.MessageDigest

data class SeedVerificationResult(
    val matches: Boolean,
    val calculatedSha256: String
)

/** Checks a revealed server seed against the SHA-256 commitment saved before its round. */
object SeedCommitmentVerifier {
    fun sha256Hex(value: String): String {
        val bytes = MessageDigest.getInstance("SHA-256").digest(value.toByteArray(Charsets.UTF_8))
        return bytes.joinToString("") { byte -> "%02x".format(byte) }
    }

    fun verify(revealedServerSeed: String, preRoundCommitment: String): SeedVerificationResult {
        val calculated = sha256Hex(revealedServerSeed)
        val expected = preRoundCommitment.trim().lowercase()
        return SeedVerificationResult(
            matches = expected.matches(Regex("^[0-9a-f]{64}$")) && calculated == expected,
            calculatedSha256 = calculated
        )
    }
}
