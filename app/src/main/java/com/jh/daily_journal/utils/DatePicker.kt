package com.jh.daily_journal.utils

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

object DateUtils {

    /**
     * Devuelve la fecha actual en formato ISO (yyyy-MM-dd) en UTC
     */
    fun todayIso(): String {
        val date = Date()
        val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
        sdf.timeZone = TimeZone.getTimeZone("UTC")
        return sdf.format(date)
    }

    /**
     * Convierte un objeto Date a ISO (yyyy-MM-dd)
     */
    fun dateToIso(date: Date): String {
        val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
        sdf.timeZone = TimeZone.getTimeZone("UTC")
        return sdf.format(date)
    }

    /**
     * Convierte una cadena ISO (yyyy-MM-dd) a Date
     */
    fun isoToDate(iso: String): Date? {
        return try {
            val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
            sdf.timeZone = TimeZone.getTimeZone("UTC")
            sdf.parse(iso)
        } catch (e: Exception) {
            null
        }
    }
}