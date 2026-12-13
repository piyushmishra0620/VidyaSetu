
package com.example.vidyasetu.core.location

import android.Manifest
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.provider.Settings
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat

fun hasLocationPermission(context: Context): Boolean {

    val fineLocationGranted =
        ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED

    val coarseLocationGranted =
        ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_COARSE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED

    return fineLocationGranted || coarseLocationGranted
}

@Composable
fun LocationPermissionHandler(
    onPermissionGranted: () -> Unit,
    onPermissionDenied: () -> Unit,
    modifier: Modifier = Modifier
) {

    val context = LocalContext.current

    val currentOnGranted by rememberUpdatedState(
        onPermissionGranted
    )

    val currentOnDenied by rememberUpdatedState(
        onPermissionDenied
    )

    var permissionGranted by remember {
        mutableStateOf(hasLocationPermission(context))
    }

    var permissionDenied by remember {
        mutableStateOf(false)
    }

    val settingsLauncher =
        rememberLauncherForActivityResult(
            contract = ActivityResultContracts
                .StartActivityForResult()
        ) {
            permissionGranted =
                hasLocationPermission(context)

            permissionDenied = !permissionGranted
        }

    val permissionLauncher =
        rememberLauncherForActivityResult(
            contract = ActivityResultContracts
                .RequestMultiplePermissions()
        ) { permissions ->

            permissionGranted =
                permissions[Manifest.permission.ACCESS_FINE_LOCATION] == true ||
                        permissions[Manifest.permission.ACCESS_COARSE_LOCATION] == true ||
                        hasLocationPermission(context)

            permissionDenied = !permissionGranted

            if (!permissionGranted) {
                currentOnDenied()
            }
        }

    LaunchedEffect(permissionGranted) {
        if (permissionGranted) {
            currentOnGranted()
        }
    }

    if (!permissionGranted) {

        Column(
            modifier = modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = "Enable location",
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "VidyaSetu uses your location to help " +
                        "you discover nearby educational institutions.",
                style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = {
                    permissionLauncher.launch(
                        arrayOf(
                            Manifest.permission.ACCESS_FINE_LOCATION,
                            Manifest.permission.ACCESS_COARSE_LOCATION
                        )
                    )
                }
            ) {
                Text("Allow location access")
            }

            if (permissionDenied) {

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "You can enable location access " +
                            "from your application settings.",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.bodySmall,
                    textAlign = TextAlign.Center
                )

                TextButton(
                    onClick = {

                        val intent = Intent(
                            Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
                            Uri.fromParts(
                                "package",
                                context.packageName,
                                null
                            )
                        )

                        settingsLauncher.launch(intent)
                    }
                ) {
                    Text("Open settings")
                }
            }

            TextButton(
                onClick = {
                    currentOnDenied()
                }
            ) {
                Text("Continue without location")
            }
        }
    }
}
