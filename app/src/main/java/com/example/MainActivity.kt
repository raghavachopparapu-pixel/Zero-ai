package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.ui.DashboardScreen
import com.example.ui.ZeroBootSequence
import com.example.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      MyApplicationTheme {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
          var isBootComplete by remember { mutableStateOf(false) }
          
          Crossfade(
            targetState = isBootComplete, 
            animationSpec = tween(1000), 
            modifier = Modifier.padding(innerPadding)
          ) { complete ->
            if (complete) {
              DashboardScreen()
            } else {
              ZeroBootSequence(onComplete = { isBootComplete = true })
            }
          }
        }
      }
    }
  }
}

