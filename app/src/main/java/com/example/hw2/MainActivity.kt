package com.example.hw2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.hw2.ui.theme.Hw2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Hw2Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column(
                        modifier = Modifier
                            .padding(innerPadding)
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                    ) {
                        Spacer(modifier = Modifier.height(30.dp))

                        // Q1 ColorCard Function
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            horizontalArrangement = Arrangement.SpaceEvenly
                        ) {
                            ColorCard(color = Color(0xFF43705E), label = "Card 1")
                            ColorCard(color = Color(0xFF678564), label = "Card 2")
                            ColorCard(color = Color(0xFF9FBD8E), label = "Card 3")
                        }

                        // Q2 ToggleCard
                        Spacer(modifier = Modifier.height(30.dp))
                        ToggleCard()

                        // Q3 KotlinPracticeScreen
                        Spacer(modifier = Modifier.height(30.dp))
                        KotlinPracticeScreen()
                    }
                }
            }
        }
    }
}

// Q1 ColorCard
@Composable
fun ColorCard(color: Color, label: String) {
    val BorderColor = Color(0xFFDDDADD)
    val modifier = when (label) {
        // Combination 1: background → size → border → padding
        "Card 1" -> Modifier
            .background(color)
            .size(height = 170.dp, width = 100.dp)
            .border(0.dp, BorderColor)
            .padding(0.dp)
        // Combination 2: size → border → padding → background
        "Card 2" -> Modifier
            .size(height = 140.dp, width = 100.dp)
            .border(1.dp, BorderColor)
            .padding(5.dp)
            .background(color)
        // Combination 3: padding → border → size → background
        "Card 3" -> Modifier
            .padding(10.dp)
            .border(5.dp, BorderColor)
            .size(100.dp)
            .background(color)
        else -> Modifier
            .size(100.dp)
            .background(color)
    }
    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = label,
            color = Color.White
        )
    }
}

// Q2 ToggleCard
@Composable
fun ToggleCard() {
    var toggled by rememberSaveable { mutableStateOf(false) }
    val defaultMessage = "Tap to see a fun fact!"
    val changedMessage = "Kotlin was created by JetBrains!"
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(20.dp)
            .clickable { toggled = !toggled },
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = if (toggled) changedMessage
                else defaultMessage
            )
        }
    }
}

// Q3 KotlinPracticeScreen
@Composable
fun KotlinPracticeScreen() {
    var inputString by remember { mutableStateOf("cat") }
    var nullableString: String? by remember { mutableStateOf("The string is not null.") }
    var counter by remember { mutableStateOf(0) }
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(10.dp)
    ) {
        // Input
        Text(text = "Enter animal (cat, dog, fish):")
        OutlinedTextField(
            value = inputString,
            onValueChange = { inputString = it },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 5.dp, bottom = 10.dp),
            singleLine = true
        )

        // When expression
        val result = when (inputString.lowercase()) {
            "cat" -> "This is a cat."
            "dog" -> "This is a dog."
            "fish" -> "This is a fish."
            else -> "Unknown"
        }
        Text(text = result)

        // ?.let
        Spacer(modifier = Modifier.height(20.dp))
        nullableString?.let { notNullString ->
            Text(
                text = "$notNullString",
                modifier = Modifier.padding(bottom = 10.dp)
            )
        }

        Button(
            onClick = {
                nullableString = if (nullableString == null) {
                    "The string is not null."
                } else {
                    null
                }
            },
            modifier = Modifier.padding(bottom = 20.dp)
        ) {
            Text(
                if (nullableString == null) "Set string to not null"
                else "Set string to null"
            )
        }

        // Counter
        Spacer(modifier = Modifier.height(10.dp))
        Text(text = "Counter: $counter")
        Button(
            onClick = {
                if (counter < 5) {
                    counter++
                }
            },
            modifier = Modifier.padding(top = 10.dp)
        ) {
            Text("Counter")
        }
        if (counter >= 5) {
            Text(
                text = "Increment only if the value is below 5.",
                color = Color.Red,
                modifier = Modifier.padding(top = 5.dp)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun Preview() {
    Hw2Theme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp)
                .verticalScroll(rememberScrollState())
        ) {
            // Q1 ColorCard Function
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(12.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                ColorCard(color = Color(0xFF43705E), label = "Card 1")
                ColorCard(color = Color(0xFF678564), label = "Card 2")
                ColorCard(color = Color(0xFF9FBD8E), label = "Card 3")
            }

            // Q2 ToggleCard App
            ToggleCard()

            // Q3 KotlinPracticeScreen
            KotlinPracticeScreen()
        }
    }
}
