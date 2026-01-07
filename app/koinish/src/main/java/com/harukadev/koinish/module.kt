package com.harukadev.koinish

inline fun <reified T : Any> module(
    isSingleton: Boolean = false,
    noinline provider: Provider<T>,
) {
    Container.register(T::class, provider, isSingleton)
}