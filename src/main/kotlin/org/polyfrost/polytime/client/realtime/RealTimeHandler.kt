package org.polyfrost.polytime.client.realtime

import org.apache.logging.log4j.LogManager
import org.polyfrost.polytime.irlTime
import org.shredzone.commons.suncalc.MoonIllumination
import org.shredzone.commons.suncalc.MoonPhase
import java.util.Calendar

object RealTimeHandler {
    private val logger = LogManager.getLogger(RealTimeHandler::class.java)

    private var cachedLunarPhase = 0
    private var lastLunarPhaseUpdate = 0L
    private const val LUNAR_PHASE_UPDATE_INTERVAL_MS = 60L * 60L * 1000L

    @JvmStatic
    val currentLunarPhase: Int
        get() {
            val now = System.currentTimeMillis()

            if (now - lastLunarPhaseUpdate >= LUNAR_PHASE_UPDATE_INTERVAL_MS) {
                populateCurrentLunarPhase()
                lastLunarPhaseUpdate = now
            }

            return cachedLunarPhase
        }

    val currentTime: Float
        get() = irlTime

    private fun populateCurrentLunarPhase() {
        val illumination = MoonIllumination.compute()
            .today()
            .timezone(Calendar.getInstance().timeZone)
            .execute()
        cachedLunarPhase = when (illumination.closestPhase) {
            MoonPhase.Phase.FULL_MOON -> 0
            MoonPhase.Phase.WANING_GIBBOUS -> 1
            MoonPhase.Phase.LAST_QUARTER -> 2
            MoonPhase.Phase.WANING_CRESCENT -> 3
            MoonPhase.Phase.NEW_MOON -> 4
            MoonPhase.Phase.WAXING_CRESCENT -> 5
            MoonPhase.Phase.FIRST_QUARTER -> 6
            MoonPhase.Phase.WAXING_GIBBOUS -> 7
            else -> 0
        }

        logger.info("Obtained lunar phase: $cachedLunarPhase")
    }
}
