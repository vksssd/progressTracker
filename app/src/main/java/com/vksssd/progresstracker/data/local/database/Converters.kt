package com.vksssd.progresstracker.data.local.database

import androidx.room.TypeConverter
import java.time.Instant
import java.time.LocalDate

class Converters {

//    localdate to epoch date(long)
    @TypeConverter
    fun fromLocalDate(date: LocalDate?): Long?{
        return date?.toEpochDay()
    }

    @TypeConverter
    fun toLocalDate(epochDay: Long?): LocalDate?{
        return epochDay?.let{ LocalDate.ofEpochDay(it) }
    }

//    timestamp to epoch miliseconds
    @TypeConverter
    fun fromInstant(instant: Instant?): Long?{
        return instant?.toEpochMilli()
    }

    @TypeConverter
    fun toInstant(epochMili: Long?): Instant?{
        return epochMili?.let{ Instant.ofEpochMilli(it) }
    }

}