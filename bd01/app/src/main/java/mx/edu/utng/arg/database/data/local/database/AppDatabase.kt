package mx.edu.utng.arg.database.data.local.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import mx.edu.utng.arg.database.data.local.dao.PostDao
import mx.edu.utng.arg.database.data.local.entity.Post

@Database(
    entities = [Post::class],
    version = 1
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun postDao(): PostDao

    companion object {
        // Instancia única (Singleton)
        private var instance: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            if (instance == null) {
                instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "app_database" // ✅ Comillas normales
                ).build()
            }
            return instance!!
        }
    }
}
