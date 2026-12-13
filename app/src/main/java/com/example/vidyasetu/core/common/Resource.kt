package com.example.vidyasetu.core.common

/**
 * Sealed class representing application data resources for UI and Domain layer consumption.
 *
 * Distinct from [NetworkResult] (which models raw HTTP API call outcomes), [Resource] encapsulates
 * domain data state across repository calls, local database caching, offline-first syncing, and ViewModels.
 *
 * @param T The type of data carried by this resource.
 */
sealed class Resource<out T>(
    open val data: T? = null,
    val message: String? = null,
    val throwable: Throwable? = null,
) {

    /**
     * Represents a successful data state carrying non-null [data].
     */
    class Success<out T>(override val data: T) : Resource<T>(data = data)

    /**
     * Represents an error state containing a descriptive [message], optional [throwable], and optional cached/stale [data].
     */
    class Error<out T>(
        message: String,
        throwable: Throwable? = null,
        data: T? = null,
    ) : Resource<T>(data = data, message = message, throwable = throwable)

    /**
     * Represents an in-flight or loading operation state, optionally holding cached [data].
     */
    class Loading<out T>(data: T? = null) : Resource<T>(data = data)
}

/**
 * Converts a [NetworkResult] into a domain-level [Resource].
 */
fun <T> NetworkResult<T>.toResource(): Resource<T> {
    return when (this) {
        is NetworkResult.Success -> Resource.Success(data)
        is NetworkResult.Error -> Resource.Error(message, throwable)
        is NetworkResult.Loading -> Resource.Loading()
    }
}

/**
 * Converts a [NetworkResult] into a mapped [Resource] using the given [transform] function.
 */
inline fun <T, R> NetworkResult<T>.toResource(transform: (T) -> R): Resource<R> {
    return when (this) {
        is NetworkResult.Success -> Resource.Success(transform(data))
        is NetworkResult.Error -> Resource.Error(message, throwable)
        is NetworkResult.Loading -> Resource.Loading()
    }
}

/**
 * Executes [action] if this [Resource] is [Resource.Success].
 */
inline fun <T> Resource<T>.onSuccess(action: (data: T) -> Unit): Resource<T> {
    if (this is Resource.Success) {
        action(data)
    }
    return this
}

/**
 * Executes [action] if this [Resource] is [Resource.Error].
 */
inline fun <T> Resource<T>.onError(action: (message: String, throwable: Throwable?) -> Unit): Resource<T> {
    if (this is Resource.Error) {
        action(message ?: "An unknown error occurred", throwable)
    }
    return this
}

/**
 * Executes [action] if this [Resource] is [Resource.Loading].
 */
inline fun <T> Resource<T>.onLoading(action: (data: T?) -> Unit): Resource<T> {
    if (this is Resource.Loading) {
        action(data)
    }
    return this
}

/**
 * Maps the payload of a [Resource] using [transform], maintaining [Resource.Error] and [Resource.Loading] states.
 */
inline fun <T, R> Resource<T>.map(transform: (T) -> R): Resource<R> {
    return when (this) {
        is Resource.Success -> Resource.Success(transform(data))
        is Resource.Error -> Resource.Error(message ?: "Error", throwable, data?.let(transform))
        is Resource.Loading -> Resource.Loading(data?.let(transform))
    }
}
