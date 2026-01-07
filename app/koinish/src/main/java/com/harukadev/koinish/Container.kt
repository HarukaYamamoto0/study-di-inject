package com.harukadev.koinish

import kotlin.reflect.KClass

object Container {
    private val providers = mutableMapOf<KClass<*>, Provider<*>>()
    private val singletons = mutableMapOf<KClass<*>, Any>()

    fun <T : Any> register(kClass: KClass<T>, provider: Provider<T>, isSingleton: Boolean = false) {
        providers[kClass] =
            if (isSingleton) {
                {
                    singletons.getOrPut(kClass) { provider() }
                }
            } else {
                provider
            }
    }

    @Suppress("UNCHECKED_CAST")
    fun <T : Any> resolve(kClass: KClass<T>): T {
        val provider =
            providers[kClass] ?: throw IllegalArgumentException("No provider found for $kClass")
        return provider() as T
    }
}