package ipca.app.lojasas.utils

import org.junit.Assert.assertEquals
import org.junit.Test
import java.util.Calendar
import java.util.TimeZone

class AccountValidityTest {

    @Test
    fun testBeforeSeptember30() {
        val timeZone = TimeZone.getTimeZone("UTC")
        val now = Calendar.getInstance(timeZone).apply {
            set(2023, Calendar.JANUARY, 1, 12, 0, 0)
            set(Calendar.MILLISECOND, 0)
        }.time

        val expected = Calendar.getInstance(timeZone).apply {
            set(2023, Calendar.SEPTEMBER, 30, 23, 59, 59)
            set(Calendar.MILLISECOND, 999)
        }.time

        val result = AccountValidity.nextSeptembem30(now, timeZone)
        assertEquals(expected, result)
    }

    @Test
    fun testOnSeptember30BeforeMidnight() {
        val timeZone = TimeZone.getTimeZone("UTC")
        val now = Calendar.getInstance(timeZone).apply {
            set(2023, Calendar.SEPTEMBER, 30, 12, 0, 0)
            set(Calendar.MILLISECOND, 0)
        }.time

        val expected = Calendar.getInstance(timeZone).apply {
            set(2023, Calendar.SEPTEMBER, 30, 23, 59, 59)
            set(Calendar.MILLISECOND, 999)
        }.time

        val result = AccountValidity.nextSeptembem30(now, timeZone)
        assertEquals(expected, result)
    }

    @Test
    fun testExactlySeptember30Midnight() {
        val timeZone = TimeZone.getTimeZone("UTC")
        val now = Calendar.getInstance(timeZone).apply {
            set(2023, Calendar.SEPTEMBER, 30, 23, 59, 59)
            set(Calendar.MILLISECOND, 999)
        }.time

        val expected = Calendar.getInstance(timeZone).apply {
            set(2023, Calendar.SEPTEMBER, 30, 23, 59, 59)
            set(Calendar.MILLISECOND, 999)
        }.time

        val result = AccountValidity.nextSeptembem30(now, timeZone)
        assertEquals(expected, result)
    }

    @Test
    fun testAfterSeptember30() {
        val timeZone = TimeZone.getTimeZone("UTC")
        val now = Calendar.getInstance(timeZone).apply {
            set(2023, Calendar.OCTOBER, 1, 12, 0, 0)
            set(Calendar.MILLISECOND, 0)
        }.time

        val expected = Calendar.getInstance(timeZone).apply {
            set(2024, Calendar.SEPTEMBER, 30, 23, 59, 59)
            set(Calendar.MILLISECOND, 999)
        }.time

        val result = AccountValidity.nextSeptembem30(now, timeZone)
        assertEquals(expected, result)
    }
}