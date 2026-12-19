package com.example.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.data.dao.HasilKuisDao
import com.example.data.dao.HurufDao
import com.example.data.dao.KosakataDao
import com.example.data.dao.MateriDao
import com.example.data.dao.ProgresDao
import com.example.data.dao.RiwayatDao
import com.example.data.dao.UserDao
import com.example.data.entity.HasilKuisEntity
import com.example.data.entity.HurufHijaiyahEntity
import com.example.data.entity.KosakataEntity
import com.example.data.entity.MateriEntity
import com.example.data.entity.ProgresBelajarEntity
import com.example.data.entity.RiwayatLatihanEntity
import com.example.data.entity.UserEntity
import com.example.utils.Constants

@Database(
    entities = [
        UserEntity::class,
        MateriEntity::class,
        HurufHijaiyahEntity::class,
        KosakataEntity::class,
        RiwayatLatihanEntity::class,
        HasilKuisEntity::class,
        ProgresBelajarEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun materiDao(): MateriDao
    abstract fun hurufDao(): HurufDao
    abstract fun kosakataDao(): KosakataDao
    abstract fun riwayatDao(): RiwayatDao
    abstract fun hasilKuisDao(): HasilKuisDao
    abstract fun progresDao(): ProgresDao

    companion object {
        @Volatile
        private var instance: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    Constants.DB_NAME
                ).build().also { instance = it }
            }
        }
    }
}
