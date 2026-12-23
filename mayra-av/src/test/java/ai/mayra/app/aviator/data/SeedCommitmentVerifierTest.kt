package ai.mayra.app.aviator.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class SeedCommitmentVerifierTest {
    @Test
    fun sha256MatchesKnownTestVector() {
        assertEquals(
            "ba7816bf8f01cfea414140de5dae2223b00361a396177a9cb410ff61f20015ad",
            SeedCommitmentVerifier.sha256Hex("abc")
        )
    }

    @Test
    fun verifiesMatchingCommitmentAndRejectsWrongLength() {
        val commitment = SeedCommitmentVerifier.sha256Hex("revealed-seed")
        assertTrue(SeedCommitmentVerifier.verify("revealed-seed", commitment.uppercase()).matches)
        assertFalse(SeedCommitmentVerifier.verify("revealed-seed", "not-a-hash").matches)
        assertFalse(SeedCommitmentVerifier.verify("different-seed", commitment).matches)
    }
}
