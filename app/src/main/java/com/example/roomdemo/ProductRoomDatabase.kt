package com.example.roomdemo

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [Product::class],
    version = 1,
    exportSchema = false
)
abstract class ProductRoomDatabase : RoomDatabase() {
    abstract fun productDao(): ProductDao

    companion object {
        private var instance: ProductRoomDatabase? = null

        @Synchronized
        fun getInstance(context: Context): ProductRoomDatabase {
            val existing = instance
            if (existing != null) return existing

            return Room.databaseBuilder(
                context.applicationContext,
                ProductRoomDatabase::class.java,
                "product_database"
            ).build().also { instance = it }
        }
    }
}