package com.knoux.artstudio.presentation.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.knoux.artstudio.presentation.theme.GoldPrimary
import com.knoux.artstudio.presentation.theme.WoodDark
import com.knoux.artstudio.presentation.theme.WoodMedium

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavController) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("KNOUX ART STUDIO", fontWeight = FontWeight.Bold, color = GoldPrimary) },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = WoodDark)
            )
        },
        containerColor = WoodDark
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            Text(
                "Welcome to your creative space",
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.Medium
            )
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                HomeCard(
                    title = "Photo Editor",
                    icon = Icons.Default.Image,
                    modifier = Modifier.weight(1f),
                    onClick = { navController.navigate("photo_editor") }
                )
                HomeCard(
                    title = "Video Editor",
                    icon = Icons.Default.Movie,
                    modifier = Modifier.weight(1f),
                    onClick = { navController.navigate("video_editor") }
                )
            }
            
            Spacer(modifier = Modifier.height(32.dp))
            
            Text("Recent Projects", color = GoldPrimary, fontWeight = FontWeight.Bold)
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Placeholder for project list
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(WoodMedium),
                contentAlignment = Alignment.Center
            ) {
                Text("No recent projects yet", color = Color.White.copy(alpha = 0.5f))
            }
        }
    }
}

@Composable
fun HomeCard(title: String, icon: ImageVector, modifier: Modifier = Modifier, onClick: () -> Unit) {
    Card(
        modifier = modifier
            .height(150.dp)
            .clickable { onClick() },
        colors = CardDefaults.cardColors(containerColor = WoodMedium),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(icon, contentDescription = null, tint = GoldPrimary, modifier = Modifier.size(48.dp))
            Spacer(modifier = Modifier.height(12.dp))
            Text(title, color = Color.White, fontWeight = FontWeight.Bold)
        }
    }
}
