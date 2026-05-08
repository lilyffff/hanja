package com.hanja

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.rememberNavController
import com.hanja.ui.navigation.NavGraph
import com.hanja.ui.theme.HanjaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            HanjaTheme {
                val navController = rememberNavController()
                NavGraph(navController = navController)
            }
        }
    }
}