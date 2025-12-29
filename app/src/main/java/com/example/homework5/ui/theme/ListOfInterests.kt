package com.example.homework5.ui.theme

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListOfInterests() {
    val listOfInterests = listOf(
        "User Interface",
        "User Experience",
        "User Research",
        "UX Writing",
        "User Testing",
        "Service Design",
        "Strategy",
        "Design Systems",
    )
    var selectedInterests by remember { mutableStateOf(listOf<String>()) }
    Scaffold(
        containerColor = Color.White,
        bottomBar = {
            Button(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp)
                    .navigationBarsPadding(),
                onClick = {},
                contentPadding = PaddingValues(15.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(Color.Blue.copy(alpha = 0.7f))
            ) {
                Text(
                    text = "Next"
                )
            }
        },
        topBar = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .padding(20.dp)
            ) {
                Text(
                    text = "Personalise your experience",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(
                    modifier = Modifier.height(10.dp)
                )
                Text(
                    text = "Choose your interests",
                    fontSize = 16.sp,
                    color = Color.Gray
                )
            }
        }
    ) {
        LazyColumn(
            contentPadding = PaddingValues(20.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier
                .fillMaxSize()
                .padding(it)
        ) {
            items(
                listOfInterests
            ) {

                val isSelected = selectedInterests.contains(it)
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(
                            width = 1.dp,
                            color = Color.LightGray,
                            shape = RoundedCornerShape(14.dp)
                        )
                        .clip(shape = RoundedCornerShape(14.dp))
                        .background(
                            animateColorAsState(
                                animationSpec = tween(durationMillis = 600),
                                targetValue = if (isSelected) {
                                    Color.Blue.copy(alpha = 0.3f)
                                } else {
                                    Color.White
                                }
                            ).value
                        )
                        .clickable {
                            selectedInterests = if (isSelected) {
                                selectedInterests - it
                            } else {
                                selectedInterests + it
                            }
                        }
                        .padding(15.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        color = Color.DarkGray,
                        fontSize = 16.sp,
                        text = it
                    )
                    AnimatedVisibility(isSelected) {
                        Icon(
                            imageVector = Icons.Default.Check,
                            contentDescription = "Selected",
                            tint = Color.Blue
                        )
                    }
                }

            }
        }
    }
}
@Preview
@Composable
private fun ListOfInterestsPreview() {
    ListOfInterests()
}