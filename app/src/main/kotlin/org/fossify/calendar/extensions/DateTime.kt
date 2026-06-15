package org.fossify.calendar.extensions

import org.joda.time.DateTime
import org.joda.time.DateTimeZone

fun DateTime.seconds() = millis / 1000L

// Interpret the start wall-clock in startZone and the end wall-clock in endZone,
// returning the two absolute instants (epoch seconds). The DateTimes' own zones are
// ignored; only their wall-clock fields are used.
fun computeStartEndSeconds(
    start: DateTime,
    startZone: String,
    end: DateTime,
    endZone: String,
): Pair<Long, Long> {
    val startTS = start.withZoneRetainFields(DateTimeZone.forID(startZone)).seconds()
    val endTS = end.withZoneRetainFields(DateTimeZone.forID(endZone)).seconds()
    return startTS to endTS
}
