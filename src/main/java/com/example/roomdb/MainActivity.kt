package com.example.roomdb

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.roomdb.ui.InventoryScreen
import com.example.roomdb.ui.InventoryViewModel
import com.example.roomdb.ui.theme.InventoryViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            val app = application as RoomDBApplication
            val vm: InventoryViewModel =
                viewModel(factory = InventoryViewModelFactory(app.repository))

            InventoryScreen(vm)
        }
    }
}

