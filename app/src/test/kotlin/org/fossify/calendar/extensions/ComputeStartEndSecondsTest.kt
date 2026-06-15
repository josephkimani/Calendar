package org.fossify.calendar.extensions

import org.joda.time.DateTime
import org.joda.time.DateTimeZone
import org.junit.Assert.assertEquals
import org.junit.Test

class ComputeStartEndSecondsTest {
    // Tokyo (JST, +9) departure 07:00, Colombo (+0530) arrival 08:30, same date.
    @Test
    fun differentZonesProduceIndependentInstants() {
        val startWall = DateTime(2026, 8, 30, 7, 0, DateTimeZone.UTC)
        val endWall = DateTime(2026, 8, 30, 8, 30, DateTimeZone.UTC)
        val (startTS, endTS) = computeStartEndSeconds(
            startWall, "Asia/Tokyo", endWall, "Asia/Colombo"
        )
        // 07:00 JST == 22:00 UTC on 2026-08-29
        assertEquals(DateTime(2026, 8, 29, 22, 0, DateTimeZone.UTC).millis / 1000L, startTS)
        // 08:30 +0530 == 03:00 UTC on 2026-08-30
        assertEquals(DateTime(2026, 8, 30, 3, 0, DateTimeZone.UTC).millis / 1000L, endTS)
        // Flight duration is 5 hours
        assertEquals(5 * 60 * 60L, endTS - startTS)
    }

    @Test
    fun sameZoneMatchesPlainConversion() {
        val startWall = DateTime(2026, 1, 1, 9, 0, DateTimeZone.UTC)
        val endWall = DateTime(2026, 1, 1, 10, 0, DateTimeZone.UTC)
        val (startTS, endTS) = computeStartEndSeconds(
            startWall, "Europe/London", endWall, "Europe/London"
        )
        assertEquals(
            startWall.withZoneRetainFields(DateTimeZone.forID("Europe/London")).millis / 1000L,
            startTS
        )
        assertEquals(
            endWall.withZoneRetainFields(DateTimeZone.forID("Europe/London")).millis / 1000L,
            endTS
        )
    }
}
