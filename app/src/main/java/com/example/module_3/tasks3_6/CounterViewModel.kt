package com.example.module_3.tasks3_6

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.lifecycle.ViewModel
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.State
import androidx.compose.ui.Alignment
import androidx.compose.ui.tooling.preview.Preview

//class MainActivity : ComponentActivity() {
//
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//
//        setContent {
//            val counterViewModel: CounterViewModel = viewModel()
//            CounterScreen(viewModel = counterViewModel)
//        }
//    }
//}

class CounterViewModel : ViewModel() {

    private val _count = mutableIntStateOf(0)
    val count: State<Int> = _count

    fun increment() {
        _count.intValue++
    }
}

@Composable
fun CounterScreen(viewModel: CounterViewModel) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Счётчик: ${viewModel.count.value}")

        Button(onClick = {
            viewModel.increment()
        }) {
            Text("Увеличить")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CounterScreenPreview() {
    CounterScreen(viewModel = CounterViewModel())
}