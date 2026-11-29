package com.bimiboo.toddlergames.features.games

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.bimiboo.toddlergames.core.audio.SoundManager
import com.bimiboo.toddlergames.core.components.GameCelebrationDialog
import com.bimiboo.toddlergames.core.model.OddChoiceItem
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun OddOneOutScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    val soundManager = remember { SoundManager.getInstance(context) }
    val coroutineScope = rememberCoroutineScope()
    val totalLevels = 12

    val levelQuestions = remember {
        listOf(
            listOf(OddChoiceItem(1, "🍎", "Apple", false), OddChoiceItem(2, "🍎", "Apple", false), OddChoiceItem(3, "🍎", "Apple", false), OddChoiceItem(4, "🚗", "Car", true)),
            listOf(OddChoiceItem(1, "🐦", "Bird", false), OddChoiceItem(2, "🐟", "Fish", true), OddChoiceItem(3, "🐦", "Bird", false), OddChoiceItem(4, "🐦", "Bird", false)),
            listOf(OddChoiceItem(1, "🔴", "Red", false), OddChoiceItem(2, "🔴", "Red", false), OddChoiceItem(3, "🟡", "Yellow", true), OddChoiceItem(4, "🔴", "Red", false)),
            listOf(OddChoiceItem(1, "🐱", "Cat", false), OddChoiceItem(2, "🐱", "Cat", false), OddChoiceItem(3, "🍌", "Banana", true), OddChoiceItem(4, "🐱", "Cat", false)),
            listOf(OddChoiceItem(1, "🟦", "Square", false), OddChoiceItem(2, "⭐", "Star", true), OddChoiceItem(3, "🟦", "Square", false), OddChoiceItem(4, "🟦", "Square", false)),
            listOf(OddChoiceItem(1, "✈️", "Airplane", false), OddChoiceItem(2, "✈️", "Airplane", false), OddChoiceItem(3, "✈️", "Airplane", false), OddChoiceItem(4, "🚢", "Ship", true)),
            listOf(OddChoiceItem(1, "🐶", "Dog", false), OddChoiceItem(2, "🍦", "Ice Cream", true), OddChoiceItem(3, "🐶", "Dog", false), OddChoiceItem(4, "🐶", "Dog", false)),
            listOf(OddChoiceItem(1, "🌸", "Flower", false), OddChoiceItem(2, "🌸", "Flower", false), OddChoiceItem(3, "🐸", "Frog", true), OddChoiceItem(4, "🌸", "Flower", false)),
            listOf(OddChoiceItem(1, "🎈", "Balloon", false), OddChoiceItem(2, "🎈", "Balloon", false), OddChoiceItem(3, "🍕", "Pizza", true), OddChoiceItem(4, "🎈", "Balloon", false)),
            listOf(OddChoiceItem(1, "🎩", "Hat", false), OddChoiceItem(2, "🌲", "Tree", true), OddChoiceItem(3, "🎩", "Hat", false), OddChoiceItem(4, "🎩", "Hat", false)),
            listOf(OddChoiceItem(1, "🍬", "Candy", false), OddChoiceItem(2, "🔑", "Key", true), OddChoiceItem(3, "🍬", "Candy", false), OddChoiceItem(4, "🍬", "Candy", false)),
            listOf(OddChoiceItem(1, "⭐", "Star", false), OddChoiceItem(2, "⭐", "Star", false), OddChoiceItem(3, "⭐", "Star", false), OddChoiceItem(4, "💖", "Heart", true))
        )
    }

    var currentLevel by remember { mutableIntStateOf(1) }
    var currentChoices by remember(currentLevel) {
        mutableStateOf(levelQuestions[(currentLevel - 1) % levelQuestions.size].shuffled())
    }
    var errorItemId by remember { mutableStateOf<Int?>(null) }
    var showCelebration by remember { mutableStateOf(false) }

    fun loadLevel(level: Int) {
        showCelebration = false
        errorItemId = null
        currentLevel = level
        currentChoices = levelQuestions[(level - 1) % levelQuestions.size].shuffled()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFDF2F8))
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                IconButton(
                    onClick = {
                        soundManager.playPop()
                        onBack()
                    },
                    modifier = Modifier
                        .size(46.dp)
                        .background(Color(0xFFF97316), CircleShape)
                ) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
                }

                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "🔍 Odd One Out",
                        fontWeight = FontWeight.Black,
                        fontSize = 18.sp,
                        color = Color(0xFF9D174D)
                    )
                    Text(
                        text = "Level $currentLevel / $totalLevels",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFDB2777)
                    )
                }

                IconButton(
                    onClick = {
                        soundManager.playPop()
                        loadLevel(currentLevel)
                    },
                    modifier = Modifier
                        .size(46.dp)
                        .background(Color(0xFF3B82F6), CircleShape)
                ) {
                    Icon(Icons.Default.Refresh, contentDescription = "Reset", tint = Color.White)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Surface(
                color = Color.White,
                shape = RoundedCornerShape(20.dp),
                shadowElevation = 4.dp
            ) {
                Text(
                    text = "Which one is different from the rest? 🤔",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF831843),
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp)
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // 2x2 Grid of Choices
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.weight(1f)
            ) {
                items(currentChoices) { item ->
                    val isCurrentError = errorItemId == item.id

                    val cardColor by animateColorAsState(
                        targetValue = if (isCurrentError) Color(0xFFFFE4E6) else Color.White,
                        label = "cardColor"
                    )
                    val borderColor by animateColorAsState(
                        targetValue = if (isCurrentError) Color.Red else Color.Transparent,
                        label = "borderColor"
                    )

                    Card(
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(containerColor = cardColor),
                        elevation = CardDefaults.cardElevation(6.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(120.dp)
                            .border(3.dp, borderColor, RoundedCornerShape(24.dp))
                            .clickable {
                                if (item.isOdd) {
                                    soundManager.playSuccess()
                                    showCelebration = true
                                } else {
                                    // WRONG: Tapped a matching item -> highlight red, play error sound, vibrate, and let user retry
                                    soundManager.playError()
                                    errorItemId = item.id
                                    coroutineScope.launch {
                                        delay(600)
                                        if (errorItemId == item.id) {
                                            errorItemId = null
                                        }
                                    }
                                }
                            }
                    ) {
                        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            Text(text = item.emoji, fontSize = 52.sp)
                        }
                    }
                }
            }
        }

        if (showCelebration) {
            GameCelebrationDialog(
                currentLevel = currentLevel,
                totalLevels = totalLevels,
                onReplay = { loadLevel(currentLevel) },
                onNextLevel = {
                    if (currentLevel < totalLevels) {
                        loadLevel(currentLevel + 1)
                    } else {
                        loadLevel(1)
                    }
                },
                onMenu = onBack
            )
        }
    }
}
