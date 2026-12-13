package com.example.vidyasetu.core.designsystem

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

/**
 * VidyaSetu Color Palette and Material 3 Color Schemes.
 *
 * Designed for a professional, trustworthy, and modern educational application experience.
 * Includes primary, secondary, tertiary, surface, background, error, outline, and specialized state colors
 * (success, warning, info) for both Light and Dark themes.
 */

// ==========================================
// Base Color Palette
// ==========================================

// Primary: Trust-inspiring Indigo / Blue
val PrimaryLight = Color(0xFF1E88E5)       // Material Blue 600
val OnPrimaryLight = Color(0xFFFFFFFF)
val PrimaryContainerLight = Color(0xFFBBDEFB) // Light Blue 100
val OnPrimaryContainerLight = Color(0xFF0D47A1)

val PrimaryDark = Color(0xFF90CAF9)       // Light Blue 200
val OnPrimaryDark = Color(0xFF0D47A1)
val PrimaryContainerDark = Color(0xFF1565C0)
val OnPrimaryContainerDark = Color(0xFFBBDEFB)

// Secondary: Warm Educational Amber / Orange
val SecondaryLight = Color(0xFFFF9800)     // Orange 500
val OnSecondaryLight = Color(0xFFFFFFFF)
val SecondaryContainerLight = Color(0xFFFFE0B2) // Orange 100
val OnSecondaryContainerLight = Color(0xFFE65100)

val SecondaryDark = Color(0xFFFFB74D)     // Orange 300
val OnSecondaryDark = Color(0xFFE65100)
val SecondaryContainerDark = Color(0xFFEF6C00)
val OnSecondaryContainerDark = Color(0xFFFFE0B2)

// Tertiary: Calm Teal / Learning Green
val TertiaryLight = Color(0xFF00897B)      // Teal 600
val OnTertiaryLight = Color(0xFFFFFFFF)
val TertiaryContainerLight = Color(0xFFB2DFDB) // Teal 100
val OnTertiaryContainerLight = Color(0xFF004D40)

val TertiaryDark = Color(0xFF80CBC4)      // Teal 200
val OnTertiaryDark = Color(0xFF004D40)
val TertiaryContainerDark = Color(0xFF00695C)
val OnTertiaryContainerDark = Color(0xFFB2DFDB)

// Background & Surface
val BackgroundLightColor = Color(0xFFF8F9FA)
val OnBackgroundLightColor = Color(0xFF1A1A1A)
val SurfaceLightColor = Color(0xFFFFFFFF)
val OnSurfaceLightColor = Color(0xFF1A1A1A)
val SurfaceVariantLightColor = Color(0xFFE9ECEF)
val OnSurfaceVariantLightColor = Color(0xFF495057)

val BackgroundDarkColor = Color(0xFF121212)
val OnBackgroundDarkColor = Color(0xFFE0E0E0)
val SurfaceDarkColor = Color(0xFF1E1E1E)
val OnSurfaceDarkColor = Color(0xFFE0E0E0)
val SurfaceVariantDarkColor = Color(0xFF2C2C2C)
val OnSurfaceVariantDarkColor = Color(0xFFB0BEC5)

// Error & Validation
val ErrorLightColor = Color(0xFFD32F2F)         // Red 700
val OnErrorLightColor = Color(0xFFFFFFFF)
val ErrorContainerLightColor = Color(0xFFFFCDD2) // Red 100
val OnErrorContainerLightColor = Color(0xFFB71C1C)

val ErrorDarkColor = Color(0xFFEF9A9A)         // Red 200
val OnErrorDarkColor = Color(0xFFB71C1C)
val ErrorContainerDarkColor = Color(0xFFC62828)
val OnErrorContainerDarkColor = Color(0xFFFFCDD2)

// Outline & Borders
val OutlineLightColor = Color(0xFFCED4DA)
val OutlineVariantLightColor = Color(0xFFDEE2E6)
val OutlineDarkColor = Color(0xFF495057)
val OutlineVariantDarkColor = Color(0xFF343A40)

// Specialized Educational State Colors (Success, Warning, Info)
val SuccessColor = Color(0xFF2E7D32)
val SuccessContainerColor = Color(0xFFC8E6C9)
val WarningColor = Color(0xFFF57C00)
val WarningContainerColor = Color(0xFFFFE0B2)
val InfoColor = Color(0xFF0288D1)
val InfoContainerColor = Color(0xFFB3E5FC)


// ==========================================
// Material 3 Color Schemes
// ==========================================

val LightColorScheme = lightColorScheme(
    primary = PrimaryLight,
    onPrimary = OnPrimaryLight,
    primaryContainer = PrimaryContainerLight,
    onPrimaryContainer = OnPrimaryContainerLight,
    secondary = SecondaryLight,
    onSecondary = OnSecondaryLight,
    secondaryContainer = SecondaryContainerLight,
    onSecondaryContainer = OnSecondaryContainerLight,
    tertiary = TertiaryLight,
    onTertiary = OnTertiaryLight,
    tertiaryContainer = TertiaryContainerLight,
    onTertiaryContainer = OnTertiaryContainerLight,
    background = BackgroundLightColor,
    onBackground = OnBackgroundLightColor,
    surface = SurfaceLightColor,
    onSurface = OnSurfaceLightColor,
    surfaceVariant = SurfaceVariantLightColor,
    onSurfaceVariant = OnSurfaceVariantLightColor,
    error = ErrorLightColor,
    onError = OnErrorLightColor,
    errorContainer = ErrorContainerLightColor,
    onErrorContainer = OnErrorContainerLightColor,
    outline = OutlineLightColor,
    outlineVariant = OutlineVariantLightColor
)

val DarkColorScheme = darkColorScheme(
    primary = PrimaryDark,
    onPrimary = OnPrimaryDark,
    primaryContainer = PrimaryContainerDark,
    onPrimaryContainer = OnPrimaryContainerDark,
    secondary = SecondaryDark,
    onSecondary = OnSecondaryDark,
    secondaryContainer = SecondaryContainerDark,
    onSecondaryContainer = OnSecondaryContainerDark,
    tertiary = TertiaryDark,
    onTertiary = OnTertiaryDark,
    tertiaryContainer = TertiaryContainerDark,
    onTertiaryContainer = OnTertiaryContainerDark,
    background = BackgroundDarkColor,
    onBackground = OnBackgroundDarkColor,
    surface = SurfaceDarkColor,
    onSurface = OnSurfaceDarkColor,
    surfaceVariant = SurfaceVariantDarkColor,
    onSurfaceVariant = OnSurfaceVariantDarkColor,
    error = ErrorDarkColor,
    onError = OnErrorDarkColor,
    errorContainer = ErrorContainerDarkColor,
    onErrorContainer = OnErrorContainerDarkColor,
    outline = OutlineDarkColor,
    outlineVariant = OutlineVariantDarkColor
)
