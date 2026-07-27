package fr.stp.domain.service

import com.luckycatlabs.sunrisesunset.SunriseSunsetCalculator
import com.luckycatlabs.sunrisesunset.dto.Location
import java.text.SimpleDateFormat
import java.util.Base64
import java.util.Calendar
import java.util.Date
import java.util.Locale
import java.util.TimeZone
import kotlin.math.roundToInt

/**
 * Global tools
 * 
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
class GlobalTools {
    companion object {
        ////////////////////////////////////////////////////////////////////////////////////////////
        /////                                     MATH                                         /////
        ////////////////////////////////////////////////////////////////////////////////////////////

        /**
         * Round to nearest half (0.5)
         *
         * @param value Float
         * @return Float
         */
        fun roundToNearestHalf(value: Float): Float {
            return (value * 2).roundToInt() / 2f
        }

        ////////////////////////////////////////////////////////////////////////////////////////////
        /////                                    FORMAT                                        /////
        ////////////////////////////////////////////////////////////////////////////////////////////

        /**
         * Get date from timestamp
         *
         * @param timestamp Long
         * @return String
         */
        fun getDate(timestamp: Long): String {
            var formattedTimestamp = "01/01/2026"
            try {
                val date = Date(timestamp)
                val sdf = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
                formattedTimestamp = sdf.format(date)
            } catch (_: Exception) {
            }
            return formattedTimestamp
        }

        /**
         * Get time from timestamp
         *
         * @param timestamp Long
         * @return String
         */
        fun getTime(timestamp: Long): String {
            var formattedTimestamp = "00:00"
            try {
                val date = Date(timestamp)
                val sdf = SimpleDateFormat("HH:mm", Locale.getDefault())
                formattedTimestamp = sdf.format(date)
            } catch (_: Exception) {
            }
            return formattedTimestamp
        }

        ////////////////////////////////////////////////////////////////////////////////////////////
        /////                                    ENCODING                                      /////
        ////////////////////////////////////////////////////////////////////////////////////////////

        /**
         * Encode
         *
         * @param text String
         * @return String?
         */
        fun encode(text: String): String? {
            var encodedText: String? = null
            try {
                encodedText =
                    Base64.getEncoder().withoutPadding().encodeToString(text.toByteArray())
            } catch (_: Exception) {
            }
            return encodedText
        }

        ////////////////////////////////////////////////////////////////////////////////////////////
        /////                                   SUNSET SUNRISE                                 /////
        ////////////////////////////////////////////////////////////////////////////////////////////

        /**
         * Compute whether current local time is between sunrise and sunset
         *
         * @param latitude Double
         * @param longitude Double
         * @return Boolean
         */
        fun isDayTime(latitude: Double, longitude: Double): Boolean {
            var isDayTime = true
            try {
                val now = Calendar.getInstance()
                // Initialize sunrise and sunset calculator
                val location = Location(latitude, longitude)
                val calculator = SunriseSunsetCalculator(location, TimeZone.getDefault().id)
                // Load official sunrise and sunset instants for today
                val sunrise: Calendar =
                    calculator.getOfficialSunriseCalendarForDate(Calendar.getInstance())
                val sunset: Calendar =
                    calculator.getOfficialSunsetCalendarForDate(Calendar.getInstance())
                // Daytime mean instant is after sunrise and before sunset
                isDayTime = now.after(sunrise) && now.before(sunset)
            } catch (_: Exception) {
            }
            // Return true when user is in daytime window
            return isDayTime
        }
    }
}
