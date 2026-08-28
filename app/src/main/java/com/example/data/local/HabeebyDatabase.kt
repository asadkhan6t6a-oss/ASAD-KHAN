package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.data.model.CatalogData
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [CartEntity::class, WishlistEntity::class, OrderEntity::class, AddressEntity::class],
    version = 1,
    exportSchema = false
)
abstract class HabeebyDatabase : RoomDatabase() {

    abstract fun cartDao(): CartDao
    abstract fun wishlistDao(): WishlistDao
    abstract fun orderDao(): OrderDao
    abstract fun addressDao(): AddressDao

    companion object {
        @Volatile
        private var INSTANCE: HabeebyDatabase? = null

        fun getDatabase(context: Context): HabeebyDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    HabeebyDatabase::class.java,
                    "habeeby_uae_database.db"
                ).addCallback(object : Callback() {
                    override fun onCreate(db: SupportSQLiteDatabase) {
                        super.onCreate(db)
                        CoroutineScope(Dispatchers.IO).launch {
                            val database = getDatabase(context)
                            // Populate default addresses
                            database.addressDao().insertAll(
                                CatalogData.defaultAddresses.map { AddressEntity.fromAddress(it) }
                            )
                            // Initial order sample for rich tracking preview
                            val sampleOrder = OrderEntity(
                                id = "ord_10892",
                                orderNumber = "HBE-98432-DXB",
                                date = "Today at 09:40 AM",
                                itemCount = 2,
                                itemTitlesRaw = "Royal Amber & Taif Rose Extrait de Parfum|||24K Pure Gold Infused Youth Elixir Serum",
                                subtotalAed = 790.0,
                                discountAed = 158.0,
                                shippingAed = 0.0,
                                vatAed = 31.60,
                                totalAed = 663.60,
                                statusName = "OUT_FOR_DELIVERY",
                                paymentMethod = "Apple Pay",
                                deliveryAddress = "Al Wasl Road, Villa 42, Jumeirah 2, Dubai",
                                trackingNumber = "HB-EXP-DXB-99214"
                            )
                            database.orderDao().insert(sampleOrder)
                        }
                    }
                }).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
