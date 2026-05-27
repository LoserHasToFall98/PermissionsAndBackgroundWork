package com.tc.permission

import android.Manifest
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.rememberPermissionState

@OptIn(ExperimentalPermissionsApi::class)
@Composable
fun ColumnScope.NotifyScreen(){
    val permissionState =
        rememberPermissionState(Manifest.permission.POST_NOTIFICATIONS){ result ->

        }

    Text(permissionState.status.toString())

    Button(onClick = {
        permissionState.launchPermissionRequest()
    }) {
        Text("Ask for notification permission")
    }
}