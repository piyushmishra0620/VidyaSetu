package com.example.vidyasetu.core.designsystem

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CardGiftcard
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.School
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.vidyasetu.core.navigation.AppRoutes

/**
 * Data class representing a bottom navigation destination item.
 */
data class BottomNavItem(
    val route: String,
    val title: String,
    val icon: ImageVector,
    val contentDescription: String
)

/**
 * A reusable bottom navigation bar for VidyaSetu using Material 3 [NavigationBar].
 *
 * Supports primary application destinations, selected/unselected states, icons, labels,
 * and passes click actions through [onItemClick].
 *
 * @param currentRoute The route string of the currently active destination.
 * @param onItemClick Callback invoked when a navigation item is clicked.
 * @param modifier Modifier applied to the navigation bar.
 */
@Composable
fun AppBottomBar(
    currentRoute: String?,
    onItemClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val items = listOf(
        BottomNavItem(
            route = AppRoutes.DASHBOARD,
            title = "Home",
            icon = Icons.Default.Home,
            contentDescription = "Dashboard Home"
        ),
        BottomNavItem(
            route = AppRoutes.COURSES,
            title = "Courses",
            icon = Icons.Default.MenuBook,
            contentDescription = "Courses & Learning"
        ),
        BottomNavItem(
            route = AppRoutes.INSTITUTES,
            title = "Institutes",
            icon = Icons.Default.School,
            contentDescription = "Educational Institutes"
        ),
        BottomNavItem(
            route = AppRoutes.SCHOLARSHIPS,
            title = "Scholarships",
            icon = Icons.Default.CardGiftcard,
            contentDescription = "Scholarships & Admissions"
        ),
        BottomNavItem(
            route = AppRoutes.PROFILE,
            title = "Profile",
            icon = Icons.Default.Person,
            contentDescription = "User Profile"
        )
    )

    NavigationBar(
        modifier = modifier,
        containerColor = MaterialTheme.colorScheme.surface,
        contentColor = MaterialTheme.colorScheme.onSurface
    ) {
        items.forEach { item ->
            val selected = currentRoute == item.route
            NavigationBarItem(
                selected = selected,
                onClick = {
                    if (currentRoute != item.route) {
                        onItemClick(item.route)
                    }
                },
                icon = {
                    Icon(
                        imageVector = item.icon,
                        contentDescription = item.contentDescription
                    )
                },
                label = {
                    Text(
                        text = item.title,
                        style = MaterialTheme.typography.labelSmall
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = MaterialTheme.colorScheme.primary,
                    selectedTextColor = MaterialTheme.colorScheme.primary,
                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    indicatorColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        }
    }
}
