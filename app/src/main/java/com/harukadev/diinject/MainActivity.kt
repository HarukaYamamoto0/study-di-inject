package com.harukadev.diinject

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.harukadev.di_inject_android.viewModelInject
import com.harukadev.diinject.ui.theme.DIInjectTheme
import com.harukadev.koinish.Container
import com.harukadev.koinish.inject
import com.harukadev.koinish.module

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        module<Logger>(isSingleton = true) {
            ConsoleLogger()
        }
        module<Repository> {
            inject()
        }
        module<MainViewModel> {
            inject()
        }

        val repository = Container.resolve(Repository::class)
        repository.fetchData()

        val repository2 = Container.resolve(Repository::class)
        repository2.fetchData()

        enableEdgeToEdge()
        setContent {
            DIInjectTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                val viewModel = viewModelInject<MainViewModel>()
                Log.d("MainActivity", "onCreate: $viewModel")
                viewModel.getPosts()
                    HomeScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}