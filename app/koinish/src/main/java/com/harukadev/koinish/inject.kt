package com.harukadev.koinish

import com.harukadev.koinish.annotations.Inject
import kotlin.reflect.KClass

inline fun <reified T : Any> inject(): T {
    val constructor = T::class.constructors.firstOrNull {
        it.annotations.any { annotation ->
            annotation is Inject
        }
    } ?: throw IllegalArgumentException("No @Inject constructor found in ${T::class.simpleName}")

    val params = constructor.parameters.map { param ->
        val kClass = param.type.classifier as? KClass<*>
            ?: throw IllegalArgumentException("Unsupported parameter type: ${param.type}")

        Container.resolve(kClass)
    }

    return constructor.call(*params.toTypedArray())
}