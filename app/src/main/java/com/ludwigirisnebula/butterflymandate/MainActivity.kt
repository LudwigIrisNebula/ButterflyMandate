package com.ludwigirisnebula.butterflymandate

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.ludwigirisnebula.butterflymandate.ui.theme.ButterflyMandateTheme
import com.ludwigirisnebula.butterflymandate.recorder.RecorderScreen
import com.ludwigirisnebula.butterflymandate.notes.NotesScreen
import com.ludwigirisnebula.butterflymandate.guide.GuideScreen
import com.ludwigirisnebula.butterflymandate.map.MapScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ButterflyMandateTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavHost()
                }
            }
        }
    }
}

@Composable
fun AppNavHost() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "home") {
        // 首页
        composable("home") { HomeScreen { route -> navController.navigate(route) } }

        // 模块页面占位
        composable("recorder") { RecorderScreen() }
        composable("notes") { NotesScreen() }
        composable("guide") { GuideScreen() }
        composable("map") { MapScreen() }
    }
}

@Composable
fun HomeScreen(onNavigate: (String) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "蝴蝶之令",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(onClick = { onNavigate("recorder") }) { Text("蝴蝶记录") }
        Spacer(modifier = Modifier.height(12.dp))
        Button(onClick = { onNavigate("notes") }) { Text("笔记") }
        Spacer(modifier = Modifier.height(12.dp))
        Button(onClick = { onNavigate("guide") }) { Text("图鉴") }
        Spacer(modifier = Modifier.height(12.dp))
        Button(onClick = { onNavigate("map") }) { Text("地理分布") }
    }
}
