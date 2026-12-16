package com.example.module_3.tasks3_6

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.ui.tooling.preview.Preview

//class MainActivity : ComponentActivity() {
//
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//
//        setContent {
//            val windowSizeClass = calculateWindowSizeClass(this)
//
//            AdaptiveScreen(
//                windowSize = windowSizeClass.widthSizeClass
//            )
//        }
//    }
//}

@Composable
fun AdaptiveScreen(windowSize: WindowWidthSizeClass) {

    when (windowSize) {

        WindowWidthSizeClass.Compact -> {
            Column {
                Text("Список")
                Text("Подробная информация")
            }
        }

        WindowWidthSizeClass.Medium,
        WindowWidthSizeClass.Expanded -> {
            Row {
                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Список")
                }

                Column(
                    modifier = Modifier.weight(2f)
                ) {
                    Text("Подробная информация")
                }
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 350)
@Composable
fun CompactPreview() {
    AdaptiveScreen(
        windowSize = WindowWidthSizeClass.Compact
    )
}

@Preview(showBackground = true, widthDp = 700)
@Composable
fun MediumPreview() {
    AdaptiveScreen(
        windowSize = WindowWidthSizeClass.Medium
    )
}