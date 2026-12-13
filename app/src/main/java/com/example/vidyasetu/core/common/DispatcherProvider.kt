package com.example.vidyasetu.core.common

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers

/**
 * Interface for providing [CoroutineDispatcher] instances across the application.
 *
 * Abstracting dispatchers avoids hardcoding [Dispatchers] in ViewModels, Repositories,
 * and UseCases, allowing them to be replaced with TestDispatchers during unit testing.
 */
interface DispatcherProvider {
    val main: CoroutineDispatcher
    val io: CoroutineDispatcher
    val default: CoroutineDispatcher
    val unconfined: CoroutineDispatcher
}

/**
 * Production implementation of [DispatcherProvider] using standard Kotlin Coroutines dispatchers.
 *
 * Can be instantiated directly or injected via Dependency Injection frameworks (e.g., Hilt).
 * Allows custom dispatchers to be passed for testing or custom scoping.
 */
class DefaultDispatcherProvider(
    override val main: CoroutineDispatcher = Dispatchers.Main,
    override val io: CoroutineDispatcher = Dispatchers.IO,
    override val default: CoroutineDispatcher = Dispatchers.Default,
    override val unconfined: CoroutineDispatcher = Dispatchers.Unconfined,
) : DispatcherProvider
