package com.limelight.shell.ps

import com.limelight.ps.PsAccountId
import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

/** The account id typed by hand instead of Sony's page: base64 of the 8 bytes, or the decimal user id. */
class PsManualAccountTest {
    @Test fun base64OfTheEightBytesIsTaken() {
        val id = PsManualAccount.parse("dp93cWlY034=")
        assertArrayEquals(PsAccountId.fromBase64("dp93cWlY034="), id)
        assertEquals("dp93cWlY034=", PsAccountId.toBase64(id!!))
    }

    @Test fun base64WithoutPaddingIsPadded() {
        assertArrayEquals(PsAccountId.fromBase64("dp93cWlY034="), PsManualAccount.parse("dp93cWlY034"))
    }

    @Test fun surroundingSpaceIsIgnored() {
        assertArrayEquals(PsAccountId.fromBase64("dp93cWlY034="), PsManualAccount.parse("  dp93cWlY034=  "))
    }

    @Test fun theDecimalUserIdIsTheSameEightBytes() {
        val fromDecimal = PsManualAccount.parse("9138745278763343734")
        assertArrayEquals(PsAccountId.fromBase64("dp93cWlY034="), fromDecimal)
    }

    @Test fun theDecimalUserIdRoundTripsThroughTheAccountId() {
        val bytes = PsManualAccount.parse("9138745278763343734")!!
        assertEquals(8, bytes.size)
        assertEquals("dp93cWlY034=", PsAccountId.toBase64(bytes))
    }

    @Test fun emptyAndBlankAreRejected() {
        assertNull(PsManualAccount.parse(""))
        assertNull(PsManualAccount.parse("   "))
    }

    @Test fun aDecimalIdOutsideTheUnsignedRangeIsRejected() {
        assertNull(PsManualAccount.parse("18446744073709551616"))
    }

    @Test fun aBase64ValueThatIsNotEightBytesIsRejected() {
        assertNull(PsManualAccount.parse("AAAA"))
        assertNull(PsManualAccount.parse("AAAAAAAAAAAAAAAA"))
    }

    @Test fun randomTextIsRejected() {
        assertNull(PsManualAccount.parse("not an account id"))
    }
}
