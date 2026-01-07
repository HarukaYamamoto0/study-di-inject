package com.harukadev.diinject

import android.util.Log
import androidx.lifecycle.ViewModel
import com.harukadev.koinish.annotations.Inject

class MainViewModel @Inject constructor(private val repository: Repository) : ViewModel() {
    fun getPosts() {
        Log.d("MainViewModel", "getPosts")
        repository.fetchData()
    }
}