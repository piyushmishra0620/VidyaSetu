package com.example.vidyasetu.core.designsystem

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

/**
 * VidyaSetu Material 3 Shape Definitions.
 *
 * Provides consistent corner radii for UI components across the application:
 * - extraSmall (4.dp): Chips, small badges
 * - small (8.dp): Buttons, text fields, search bars
 * - medium (12.dp): Cards, list items
 * - large (16.dp): Bottom sheets, prominent cards, dialogs
 * - extraLarge (24.dp): Full screen modals, large containers
 */
val Shapes = Shapes(
    extraSmall = RoundedCornerShape(4.dp),
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(12.dp),
    large = RoundedCornerShape(16.dp),
    extraLarge = RoundedCornerShape(24.dp)
)
