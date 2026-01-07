package com.harukadev.di_inject_android

import androidx.compose.runtime.Composable
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.harukadev.koinish.Container

@Composable
inline fun <reified VM : ViewModel> viewModelInject(): VM {
    val owner = checkNotNull(LocalViewModelStoreOwner.current) {
        "viewModelInject must be called within a ViewModelStoreOwner"
    }

    return viewModel(
        viewModelStoreOwner = owner,
        factory = viewModelFactory {
            initializer {
                // Container.resolve should return VM
                // No need for manual casting if resolve is generic
                Container.resolve(VM::class)
            }
        }
    )
}