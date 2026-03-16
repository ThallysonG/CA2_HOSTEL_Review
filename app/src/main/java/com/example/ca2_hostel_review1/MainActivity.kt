package com.example.ca2_hostel_review1

import android.os.Bundle
import android.util.Patterns
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                HostelReviewScreen()
            }
        }
    }
}

@Composable
fun HostelReviewScreen() {
    var email by remember { mutableStateOf("") }
    var selectedDays by remember { mutableStateOf("") }
    var expanded by remember { mutableStateOf(false) }

    var locationScore by remember { mutableFloatStateOf(5f) }
    var valueScore by remember { mutableFloatStateOf(5f) }
    var staffScore by remember { mutableFloatStateOf(5f) }

    var resultMessage by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf("") }

    val daysOptions = (1..14).map { it.toString() }

    fun resetFields() {
        email = ""
        selectedDays = ""
        locationScore = 5f
        valueScore = 5f
        staffScore = 5f
    }

    fun isValidEmail(text: String): Boolean {
        return Patterns.EMAIL_ADDRESS.matcher(text).matches()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFEFEFEF)),
        contentAlignment = Alignment.Center
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth(0.9f)
                .padding(16.dp),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(
                modifier = Modifier
                    .background(Color(0xFF0E5A78))
                    .padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(18.dp)
            ) {
                Text(
                    text = "Hostel Review",
                    style = MaterialTheme.typography.headlineSmall,
                    color = Color.White
                )

                OutlinedTextField(
                    value = email,
                    onValueChange = { email = it },
                    label = { Text("Email") },
                    modifier = Modifier.fillMaxWidth()
                )

                Column {
                    Text(
                        text = "No of Days Stay",
                        color = Color.White
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Box {
                        TextButton(onClick = { expanded = true }) {
                            Text(text = selectedDays.ifEmpty { "Select days" })
                        }

                        DropdownMenu(
                            expanded = expanded,
                            onDismissRequest = { expanded = false }
                        ) {
                            daysOptions.forEach { day ->
                                DropdownMenuItem(
                                    text = { Text(day) },
                                    onClick = {
                                        selectedDays = day
                                        expanded = false
                                    }
                                )
                            }
                        }
                    }
                }

                RatingSlider(
                    label = "Location",
                    value = locationScore,
                    onValueChange = { locationScore = it }
                )

                RatingSlider(
                    label = "Value for Money",
                    value = valueScore,
                    onValueChange = { valueScore = it }
                )

                RatingSlider(
                    label = "Staff",
                    value = staffScore,
                    onValueChange = { staffScore = it }
                )

                Button(
                    onClick = {
                        errorMessage = ""
                        resultMessage = ""

                        when {
                            email.isBlank() -> {
                                errorMessage = "Please enter your email."
                            }

                            !isValidEmail(email) -> {
                                errorMessage = "Please enter a valid email."
                            }

                            selectedDays.isBlank() -> {
                                errorMessage = "Please select the number of days stayed."
                            }

                            else -> {
                                val review = Review(
                                    email = email,
                                    daysStayed = selectedDays.toInt(),
                                    location = locationScore,
                                    valueForMoney = valueScore,
                                    staff = staffScore
                                )

                                val score = review.calculateScore()

                                resultMessage =
                                    "Review sent successfully! Final score: %.1f/10".format(score)

                                resetFields()
                            }
                        }
                    },
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                ) {
                    Text("Send Review")
                }

                if (errorMessage.isNotEmpty()) {
                    Text(
                        text = errorMessage,
                        color = Color.Red
                    )
                }

                if (resultMessage.isNotEmpty()) {
                    Text(
                        text = resultMessage,
                        color = Color.White
                    )
                }
            }
        }
    }
}

@Composable
fun RatingSlider(
    label: String,
    value: Float,
    onValueChange: (Float) -> Unit
) {
    Column {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = label,
                color = Color.White,
                modifier = Modifier.width(140.dp)
            )

            Slider(
                value = value,
                onValueChange = onValueChange,
                valueRange = 0f..10f,
                steps = 9,
                modifier = Modifier.weight(1f)
            )
        }

        Text(
            text = "Score: ${value.toInt()}",
            color = Color.White
        )
    }
}