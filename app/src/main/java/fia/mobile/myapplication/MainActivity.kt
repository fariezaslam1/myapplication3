package fia.mobile.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import fia.mobile.myapplication.ui.FormScreen
import fia.mobile.myapplication.ui.theme.MyapplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyapplicationTheme {
                FormScreen()
            }
        }
    }
}
