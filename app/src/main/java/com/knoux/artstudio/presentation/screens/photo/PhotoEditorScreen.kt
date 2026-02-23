package com.knoux.artstudio.presentation.screens.photo

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.knoux.artstudio.presentation.theme.GoldPrimary
import com.knoux.artstudio.presentation.theme.WoodDark
import com.knoux.artstudio.presentation.theme.WoodMedium

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PhotoEditorScreen(navController: NavController) {
    var brightness by remember { mutableStateOf(0f) }
    var contrast by remember { mutableStateOf(1f) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Photo Editor", color = GoldPrimary) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = null, tint = GoldPrimary)
                    }
                },
                actions = {
                    IconButton(onClick = { /* Save */ }) {
                        Icon(Icons.Default.Save, contentDescription = null, tint = GoldPrimary)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = WoodDark)
            )
        },
        bottomBar = {
            BottomAppBar(containerColor = WoodDark) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    IconButton(onClick = { /* Filter */ }) { Icon(Icons.Default.Filter, contentDescription = null, tint = Color.White) }
                    IconButton(onClick = { /* Crop */ }) { Icon(Icons.Default.Crop, contentDescription = null, tint = Color.White) }
                    IconButton(onClick = { /* Brush */ }) { Icon(Icons.Default.Brush, contentDescription = null, tint = Color.White) }
                    IconButton(onClick = { /* AI */ }) { Icon(Icons.Default.AutoAwesome, contentDescription = null, tint = GoldPrimary) }
                }
            }
        },
        containerColor = Color.Black
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            // Canvas Area
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .background(Color.DarkGray),
                contentAlignment = Alignment.Center
            ) {
                Text("Image Preview Area", color = Color.White.copy(alpha = 0.3f))
            }
            
            // Adjustment Panel
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(WoodDark)
                    .padding(16.dp)
            ) {
                Text("Brightness", color = Color.White, style = MaterialTheme.typography.labelSmall)
                Slider(
                    value = brightness,
                    onValueChange = { brightness = it },
                    valueRange = -100f..100f,
                    colors = SliderDefaults.colors(thumbColor = GoldPrimary, activeTrackColor = GoldPrimary)
                )
                
                Text("Contrast", color = Color.White, style = MaterialTheme.typography.labelSmall)
                Slider(
                    value = contrast,
                    onValueChange = { contrast = it },
                    valueRange = 0.5f..2f,
                    colors = SliderDefaults.colors(thumbColor = GoldPrimary, activeTrackColor = GoldPrimary)
                )
            }
        }
    }
}
