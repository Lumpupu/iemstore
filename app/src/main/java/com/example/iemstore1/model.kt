package com.example.iemstore1

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "iem_products")
data class IemProduct(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val brand: String,
    val price: Double,
    val driverConfig: String,
    val impedance: Int,
    val country: String,
    val connectionType: String,
    val frequencyRange: String,
    val connectorType: String,
    val description: String,
    val imageResId: Int,
    val isFavorite: Boolean = false,
    val addedToFavTimestamp: Long? = null // время добавления в избранное
)

@Dao
interface IemDao {
    @Query("SELECT * FROM iem_products")
    fun getAllProducts(): Flow<List<IemProduct>>

    @Query("SELECT * FROM iem_products WHERE isFavorite = 1 ORDER BY addedToFavTimestamp DESC")
    fun getFavoriteProducts(): Flow<List<IemProduct>>

    @Query("SELECT * FROM iem_products WHERE id = :id")
    fun getProductById(id: Int): Flow<IemProduct?>

    @Update
    suspend fun updateProduct(product: IemProduct)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(products: List<IemProduct>)
}

@Database(entities = [IemProduct::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun iemDao(): IemDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "iem_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}

