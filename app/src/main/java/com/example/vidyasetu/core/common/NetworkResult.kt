package com.example.vidyasetu.core.common

/**
 * Sealed interface representing the outcome of a network request or API operation.
 *
 * Encapsulates network communication into [Success], [Error], and [Loading] states with
 * covariance and null safety. Suitable for Retrofit API calls and Kotlin Coroutines.
 *
 * @param T The payload type returned on success.
 */
sealed interface NetworkResult<out T> {

    /**
     * Represents a successful network operation.
     *
     * @property data The response payload.
     * @property code Optional HTTP status code (e.g., 200, 201).
     */
    data class Success<out T>(
        val data: T,
        val code: Int? = null,
    ) : NetworkResult<T>

    /**
     * Represents a failed network operation.
     *
     * @property message Descriptive error message.
     * @property code Optional HTTP error status code (e.g., 400, 401, 404, 500).
     * @property throwable Optional underlying exception (e.g., IOException, HttpException).
     */
    data class Error(
        val message: String,
        val code: Int? = null,
        val throwable: Throwable? = null,
    ) : NetworkResult<Nothing>

    /**
     * Represents an ongoing network operation.
     */
    data object Loading : NetworkResult<Nothing>
}

/**
 * Executes [action] if the [NetworkResult] is [NetworkResult.Success].
 */
inline fun <T> NetworkResult<T>.onSuccess(action: (data: T) -> Unit): NetworkResult<T> {
    if (this is NetworkResult.Success) {
        action(data)
    }
    return this
}

/**
 * Executes [action] if the [NetworkResult] is [NetworkResult.Error].
 */
inline fun <T> NetworkResult<T>.onError(action: (message: String, code: Int?, throwable: Throwable?) -> Unit): NetworkResult<T> {
    if (this is NetworkResult.Error) {
        action(message, code, throwable)
    }
    return this
}

/**
 * Executes [action] if the [NetworkResult] is [NetworkResult.Loading].
 */
inline fun <T> NetworkResult<T>.onLoading(action: () -> Unit): NetworkResult<T> {
    if (this is NetworkResult.Loading) {
        action()
    }
    return this
}

/**
 * Returns the data payload if [NetworkResult] is [NetworkResult.Success], or null otherwise.
 */
fun <T> NetworkResult<T>.getOrNull(): T? {
    return (this as? NetworkResult.Success)?.data
}

/**
 * Returns the data payload if [NetworkResult] is [NetworkResult.Success], or [defaultValue] otherwise.
 */
fun <T> NetworkResult<T>.getOrDefault(defaultValue: T): T {
    return (this as? NetworkResult.Success)?.data ?: defaultValue
}

/**
 * Transforms the data payload of [NetworkResult.Success] using [transform], preserving [NetworkResult.Error] and [NetworkResult.Loading].
 */
inline fun <T, R> NetworkResult<T>.map(transform: (T) -> R): NetworkResult<R> {
    return when (this) {
        is NetworkResult.Success -> NetworkResult.Success(transform(data), code)
        is NetworkResult.Error -> NetworkResult.Error(message, code, throwable)
        is NetworkResult.Loading -> NetworkResult.Loading
    }
}
