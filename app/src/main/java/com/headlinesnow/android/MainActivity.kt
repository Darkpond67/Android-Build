    package com.headlinesnow.android
    
    import android.os.Bundle
    import androidx.activity.ComponentActivity
    import androidx.activity.compose.setContent
    import androidx.compose.runtime.Composable
    import androidx.compose.ui.tooling.preview.Preview
    import androidx.navigation.compose.rememberNavController
    import com.headlinesnow.android.ui.navigation.HeadlinesNavHost
    import com.headlinesnow.android.ui.theme.HeadlinesNowTheme
    import dagger.hilt.android.AndroidEntryPoint
    
    @AndroidEntryPoint
    class MainActivity : ComponentActivity() {
        override fun onCreate(savedInstanceState: Bundle?) {
            super.onCreate(savedInstanceState)
            setContent {
                HeadlinesNowTheme {
                    // The Surface wrapper has been removed to fix the crash.
                    val navController = rememberNavController()
                    HeadlinesNavHost(navController = navController)
                }
            }
        }
    }
    
    @Preview(showBackground = true)
    @Composable
    fun DefaultPreview() {
        HeadlinesNowTheme {
            val navController = rememberNavController()
            HeadlinesNavHost(navController = navController)
        }
    }
    

