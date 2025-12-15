package com.example.roomdb

import android.app.Application
import com.example.roomdb.data.InventoryDatabase
import com.example.roomdb.data.ItemsRepository

class RoomDBApplication : Application() {
    val database by lazy { InventoryDatabase.getDatabase(this) }
    val repository by lazy { ItemsRepository(database.itemDao()) }
}
