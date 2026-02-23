package com.knoux.artstudio.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.knoux.artstudio.data.local.dao.ProjectDao
import com.knoux.artstudio.data.local.entities.ProjectEntity

@Database(entities = [ProjectEntity::class], version = 1, exportSchema = false)
abstract class KnouxDatabase : RoomDatabase() {
    abstract fun projectDao(): ProjectDao
}
