package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        BedEntity::class,
        RollCallStudentEntity::class,
        OperationalExceptionEntity::class,
        StudentRequestEntity::class,
        FeeRecordEntity::class,
        UserPreferencesEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class HostelDatabase : RoomDatabase() {
    abstract fun hostelDao(): HostelDao

    companion object {
        @Volatile
        private var INSTANCE: HostelDatabase? = null

        fun getInstance(context: Context): HostelDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    HostelDatabase::class.java,
                    "hostel_erp_ops.db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
