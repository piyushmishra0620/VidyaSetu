package com.example.vidyasetu.core.common

import android.content.Context
import androidx.annotation.StringRes
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource

/**
 * Sealed class representing UI text in an architecture-safe manner.
 *
 * Allows ViewModels and Domain logic to emit localized UI messages (both raw static strings
 * and `@StringRes` Android string resources with format arguments) without referencing
 * or leaking an Android [Context].
 */
sealed class UiText {

    /**
     * Represents a raw or dynamic literal [String].
     *
     * @property value The literal string text.
     */
    data class DynamicString(val value: String) : UiText()

    /**
     * Represents an Android string resource ID with optional format arguments.
     *
     * @property resId The Android string resource ID (e.g. `R.string.error_network`).
     * @property args Optional format arguments to be injected into the string resource.
     */
    class StringResource(
        @get:StringRes val resId: Int,
        vararg val args: Any,
    ) : UiText() {

        override fun equals(other: Any?): Boolean {
            if (this === other) return true
            return (other is StringResource) && (resId == other.resId) && args.contentEquals(other.args)
        }

        override fun hashCode(): Int {
            var result = resId
            result = (31 * result) + args.contentHashCode()
            return result
        }
    }

    /**
     * Resolves the [UiText] into a [String] using an Android [Context].
     * Useful for Non-Compose components such as Android Notifications, Toasts, or WorkManager.
     */
    fun asString(context: Context): String {
        return when (this) {
            is DynamicString -> value
            is StringResource -> context.getString(resId, *args)
        }
    }

    /**
     * Resolves the [UiText] into a [String] directly within Jetpack Compose functions.
     */
    @Composable
    fun asString(): String {
        return when (this) {
            is DynamicString -> value
            is StringResource -> stringResource(resId, *args)
        }
    }
}
