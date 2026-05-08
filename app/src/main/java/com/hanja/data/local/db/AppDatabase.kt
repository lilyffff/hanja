package com.hanja.data.local.db

import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.hanja.data.local.converter.TagListConverter
import com.hanja.data.local.dao.TermDao
import com.hanja.data.local.entity.SubjectEntity
import com.hanja.data.local.entity.UnitEntity
import com.hanja.data.local.entity.TermEntity

@Database(
    entities = [SubjectEntity::class, UnitEntity::class, TermEntity::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(TagListConverter::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun termDao(): TermDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "hanja_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}