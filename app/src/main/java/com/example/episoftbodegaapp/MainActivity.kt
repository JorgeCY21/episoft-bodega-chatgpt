package com.example.episoftbodegaapp

import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.ViewModelProvider
import com.example.episoftbodegaapp.ui.AppNav
import com.example.episoftbodegaapp.viewmodel.ProductViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: android.os.Bundle?) {
        super.onCreate(savedInstanceState)

        val factory = ViewModelProvider.AndroidViewModelFactory.getInstance(application)
        val vm = ViewModelProvider(this, factory).get(ProductViewModel::class.java)

        setContent {
            AppNav(vm)
        }
    }
}
