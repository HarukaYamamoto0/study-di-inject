package com.harukadev.diinject

import com.harukadev.koinish.annotations.Inject

class Repository @Inject constructor(
    private val logger: Logger
) {
    fun fetchData() {
        logger.log("Fetching data from the repository")
    }
}