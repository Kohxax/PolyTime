package org.polyfrost.polytime

import java.util.Calendar

val irlTime: Float
    get() {
        val calendar: Calendar = Calendar.getInstance()
        return calendar.get(Calendar.HOUR_OF_DAY) +
                calendar.get(Calendar.MINUTE) / 60f +
                calendar.get(Calendar.SECOND) / 3600f +
                calendar.get(Calendar.MILLISECOND) / 3600000f
    }

fun Float.realTimeToGameTime(): Long {
    return (this * 1_000L).toLong() + 18_000L
}
