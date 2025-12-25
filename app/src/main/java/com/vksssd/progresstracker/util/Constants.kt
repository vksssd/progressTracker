package com.vksssd.progresstracker.util

object Constants {

//    database
    const val DATABASE_NAME= "progress_tracker_db"
    const val DATABASE_VERSION = 1

//    workmanager
    const val NOTIFICATION_WORK_NAME = "notification_worker"
    const val BACKUP_WORK_NAME = "backup_worker"
    const val SYNC_WORK_NAME = "sync_worker"

//    notification
    const val NOTIFICATION_CHANNEL_REMINDER = "reminder"
    const val NOTIFICATION_CHANNEL_SYNC = "sync"
    const val NOTIFICATION_CHANNEL_MOTIVATIONAL = "motivational"

//    preferences
    const val PREFERENCES_NAME = "progress_tracker_preferences"
    const val PREFERENCE_NOTIFICATION_ENABLED = "notification_enabled"
    const val PREFERENCE_NOTIFICATION_TIME = "notification_time"
    const val PREFERENCE_THEME_MODE = "theme_mode"

//    data formats
    const val DATE_FORMAT_DISPLAY = "MMM DD, yyyy"
    const val DATE_FORMAT_API = "yyyy-MM-dd"

//    deep links
    const val DEEP_LINK_HOST = "progresstracker.app"
    const val DEEP_LINK_SCHEME = "progresstracker"

//    pagination
    const val PAGE_SIZE = 20
    const val PREFETCH_DISTANCE = 5

}