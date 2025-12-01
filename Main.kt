import androidx.compose.desktop.ui.tooling.preview.Preview
import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(onCloseRequest = ::exitApplication, title = "Counter App") {
        MaterialTheme {
            // This is the main screen layout
            Column(
                modifier = Modifier.fillMaxSize().padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp), // Adds space between the rows
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("Three Independent Counters", style = MaterialTheme.typography.h5)
                
                // We call our custom counter 3 times
                CounterControl("Counter 1")
                CounterControl("Counter 2")
                CounterControl("Counter 3")
            }
        }
    }
}

@Composable
fun CounterControl(label: String) {
    // This 'state' remembers the text inside the box. 
    // We start with "0".
    var countText by remember { mutableStateOf("0") }

    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = label, style = MaterialTheme.typography.subtitle1)
        
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // 1. The Minus Button
            Button(onClick = {
                // We convert the text to a number (Int), subtract 1, then turn it back to Text
                val currentNumber = countText.toIntOrNull() ?: 0
                countText = (currentNumber - 1).toString()
            }) {
                Text("-")
            }

            // 2. The Text Field (Editable)
            // We use OutlinedTextField so it looks like a box
            OutlinedTextField(
                value = countText,
                onValueChange = { newText ->
                    // This allows the user to type in a number directly
                    // We only allow numbers to be typed
                    if (newText.all { it.isDigit() || it == '-' }) {
                        countText = newText
                    }
                },
                modifier = Modifier.width(100.dp), // Fix the width so it looks neat
                singleLine = true
            )

            // 3. The Plus Button
            Button(onClick = {
                val currentNumber = countText.toIntOrNull() ?: 0
                countText = (currentNumber + 1).toString()
            }) {
                Text("+")
            }
        }
    }
}