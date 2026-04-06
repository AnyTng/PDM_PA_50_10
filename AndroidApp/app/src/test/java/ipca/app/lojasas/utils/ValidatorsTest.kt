package ipca.app.lojasas.utils

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class ValidatorsTest {

    @Test
    fun normalizePostalCodePT_valid7Digits_returnsFormatted() {
        assertEquals("1234-567", Validators.normalizePostalCodePT("1234567"))
    }

    @Test
    fun normalizePostalCodePT_validFormatted_returnsFormatted() {
        assertEquals("1234-567", Validators.normalizePostalCodePT("1234-567"))
    }

    @Test
    fun normalizePostalCodePT_validWithSpaces_returnsFormatted() {
        assertEquals("1234-567", Validators.normalizePostalCodePT(" 1234 - 567 "))
    }

    @Test
    fun normalizePostalCodePT_validWithLetters_returnsFormatted() {
        assertEquals("1234-567", Validators.normalizePostalCodePT("abc1234def567ghi"))
    }

    @Test
    fun normalizePostalCodePT_invalidTooShort_returnsNull() {
        assertNull(Validators.normalizePostalCodePT("123456"))
    }

    @Test
    fun normalizePostalCodePT_invalidTooLong_returnsNull() {
        assertNull(Validators.normalizePostalCodePT("12345678"))
    }

    @Test
    fun normalizePostalCodePT_emptyString_returnsNull() {
        assertNull(Validators.normalizePostalCodePT(""))
    }

    @Test
    fun normalizePostalCodePT_onlyLetters_returnsNull() {
        assertNull(Validators.normalizePostalCodePT("abcdefg"))
    }
}
