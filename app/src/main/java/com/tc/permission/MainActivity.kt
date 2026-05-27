package com.tc.permission

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.tc.permission.ui.theme.PermissionTheme

class MainActivity : ComponentActivity() {

    private val permissionResult = mutableStateOf(false)

    val permissionLauncher =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { result ->
            if(result){
                openCam()
            }
            else{
                permissionResult.value = false
            }
        }

    fun openCam(){

    }



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PermissionTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column(

                        modifier = Modifier.padding(innerPadding)
                    ) {
                        Button(onClick = {

                            if(checkPermission(Manifest.permission.CAMERA, 101, 101) ==
                                PackageManager.PERMISSION_GRANTED){
                                openCam()

                            }else{
                                permissionLauncher.launch(Manifest.permission.CAMERA)
                            }


                        }) {
                            Text("Launch Camera")
                        }

                        NotifyScreen()


                        BackgroundWorkScreen()
                    }
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    PermissionTheme {
        Greeting("Android")
    }
}