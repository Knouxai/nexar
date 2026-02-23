package com.knoux.artstudio

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.fragment.app.FragmentActivity
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.knoux.artstudio.presentation.screens.home.HomeScreen
import com.knoux.artstudio.presentation.screens.photo.PhotoEditorScreen
import com.knoux.artstudio.presentation.screens.video.VideoEditorScreen
import com.knoux.artstudio.presentation.theme.KnouxArtStudioTheme
import com.knoux.artstudio.security.BiometricManager
import com.knoux.artstudio.util.UserPreferences
import kotlinx.coroutines.launch
import org.koin.android.ext.android.inject

class MainActivity : FragmentActivity() {
    
    private val biometricManager: BiometricManager by inject()
    private val userPreferences: UserPreferences by inject()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        setContent {
            KnouxArtStudioTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    var isAuthenticated by remember { mutableStateOf(false) }
                    val scope = rememberCoroutineScope()

                    LaunchedEffect(Unit) {
                        if (userPreferences.isSecureModeEnabled()) {
                            val result = biometricManager.authenticate(
                                this@MainActivity,
                                "Knoux Art Studio",
                                "Authenticate to access your secure studio"
                            )
                            isAuthenticated = result
                            if (!result) finish()
                        } else {
                            isAuthenticated = true
                        }
                    }

                    if (isAuthenticated) {
                        NavHost(navController = navController, startDestination = "home") {
                            composable("home") { HomeScreen(navController) }
                            composable("photo_editor") { PhotoEditorScreen(navController) }
                            composable("video_editor") { VideoEditorScreen(navController) }
                        }
                    }
                }
            }
        }
    }
}
