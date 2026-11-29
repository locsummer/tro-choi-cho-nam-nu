package com.bimiboo.toddlergames.features.games

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.bimiboo.toddlergames.core.audio.SoundManager
import com.bimiboo.toddlergames.core.components.GameCelebrationDialog
import com.bimiboo.toddlergames.core.model.AnimalPuzzlePiece

@Composable
fun AnimalPuzzleScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    val soundManager = remember { SoundManager.getInstance(context) }
    val totalLevels = 12

    // 12 Levels with distinct animal groups
    val levelPuzzles = remember {
        listOf(
            // Level 1: Jungle
            listOf(AnimalPuzzlePiece(1, "Lion", "🦁"), AnimalPuzzlePiece(2, "Elephant", "🐘"), AnimalPuzzlePiece(3, "Giraffe", "🦒"), AnimalPuzzlePiece(4, "Monkey", "🐒")),
            // Level 2: Farm
            listOf(AnimalPuzzlePiece(1, "Cow", "🐄"), AnimalPuzzlePiece(2, "Pig", "🐖"), AnimalPuzzlePiece(3, "Sheep", "🐑"), AnimalPuzzlePiece(4, "Rooster", "🐓")),
            // Level 3: Ocean
            listOf(AnimalPuzzlePiece(1, "Whale", "🐳"), AnimalPuzzlePiece(2, "Dolphin", "🐬"), AnimalPuzzlePiece(3, "Octopus", "🐙"), AnimalPuzzlePiece(4, "Crab", "🦀")),
            // Level 4: Forest
            listOf(AnimalPuzzlePiece(1, "Bear", "🐻"), AnimalPuzzlePiece(2, "Fox", "🦊"), AnimalPuzzlePiece(3, "Rabbit", "🐇"), AnimalPuzzlePiece(4, "Squirrel", "🐿️")),
            // Level 5: Pets
            listOf(AnimalPuzzlePiece(1, "Puppy", "🐶"), AnimalPuzzlePiece(2, "Kitten", "🐱"), AnimalPuzzlePiece(3, "Hamster", "🐹"), AnimalPuzzlePiece(4, "Parrot", "🦜")),
            // Level 6: Birds
            listOf(AnimalPuzzlePiece(1, "Owl", "🦉"), AnimalPuzzlePiece(2, "Flamingo", "🦩"), AnimalPuzzlePiece(3, "Eagle", "🦅"), AnimalPuzzlePiece(4, "Duck", "🦆")),
            // Level 7: Insects
            listOf(AnimalPuzzlePiece(1, "Butterfly", "🦋"), AnimalPuzzlePiece(2, "Bee", "🐝"), AnimalPuzzlePiece(3, "Ladybug", "🐞"), AnimalPuzzlePiece(4, "Snail", "🐌")),
            // Level 8: Polar Cold
            listOf(AnimalPuzzlePiece(1, "Penguin", "🐧"), AnimalPuzzlePiece(2, "Polar Bear", "🐻‍❄️"), AnimalPuzzlePiece(3, "Seal", "🦭"), AnimalPuzzlePiece(4, "Reindeer", "🦌")),
            // Level 9: Safari
            listOf(AnimalPuzzlePiece(1, "Zebra", "🦓"), AnimalPuzzlePiece(2, "Hippo", "🦛"), AnimalPuzzlePiece(3, "Rhino", "🦏"), AnimalPuzzlePiece(4, "Leopard", "🐆")),
            // Level 10: Dinosaurs
            listOf(AnimalPuzzlePiece(1, "T-Rex", "🦖"), AnimalPuzzlePiece(2, "Brontosaurus", "🦕"), AnimalPuzzlePiece(3, "Dragon", "🐉"), AnimalPuzzlePiece(4, "Dino Egg", "🥚")),
            // Level 11: Cute Reptiles & Amphibians
            listOf(AnimalPuzzlePiece(1, "Frog", "🐸"), AnimalPuzzlePiece(2, "Turtle", "🐢"), AnimalPuzzlePiece(3, "Lizard", "🦎"), AnimalPuzzlePiece(4, "Crocodile", "🐊")),
            // Level 12: Fantasy & Magic
            listOf(AnimalPuzzlePiece(1, "Unicorn", "🦄"), AnimalPuzzlePiece(2, "Panda", "🐼"), AnimalPuzzlePiece(3, "Koala", "🐨"), AnimalPuzzlePiece(4, "Tiger", "🐯"))
        )
    }

    var currentLevel by remember { mutableIntStateOf(1) }
    val currentAnimalList = levelPuzzles[(currentLevel - 1) % levelPuzzles.size]

    var pieces by remember(currentLevel) { mutableStateOf(currentAnimalList.shuffled()) }
    var showCelebration by remember { mutableStateOf(false) }

    fun loadLevel(level: Int) {
        showCelebration = false
        currentLevel = level
        val list = levelPuzzles[(level - 1) % levelPuzzles.size]
        pieces = list.shuffled().map { it.copy(isPlaced = false) }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFFBEB))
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
                        text = "🧩 Animal Puzzle",
                        fontWeight = FontWeight.Black,
                        fontSize = 18.sp,
                        color = Color(0xFF78350F)
                    )
                    Text(
                        text = "Level $currentLevel / $totalLevels",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFD97706)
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

            Spacer(modifier = Modifier.weight(0.5f))

            // 2x2 Silhouette Board
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier
                    .background(Color.White, RoundedCornerShape(26.dp))
                    .padding(16.dp)
            ) {
                for (row in 0..1) {
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        for (col in 0..1) {
                            val animal = currentAnimalList[row * 2 + col]
                            val isPlaced = pieces.firstOrNull { it.id == animal.id }?.isPlaced == true

                            Box(
                                modifier = Modifier
                                    .size(115.dp, 95.dp)
                                    .background(
                                        if (isPlaced) Color(0xFFFEF3C7) else Color(0xFFF1F5F9),
                                        RoundedCornerShape(16.dp)
                                    )
                                    .border(
                                        2.dp,
                                        if (isPlaced) Color(0xFFF59E0B) else Color(0xFFCBD5E1),
                                        RoundedCornerShape(16.dp)
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    if (isPlaced) {
                                        Text(text = animal.emoji, fontSize = 40.sp)
                                    } else {
                                        Text(text = "❓", fontSize = 28.sp)
                                    }
                                    Text(
                                        text = animal.name,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (isPlaced) Color(0xFFD97706) else Color.Gray
                                    )
                                }
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            // Available Pieces to Match
            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.padding(bottom = 36.dp)
            ) {
                pieces.forEach { piece ->
                    if (!piece.isPlaced) {
                        Box(
                            modifier = Modifier
                                .size(64.dp)
                                .shadow(6.dp, CircleShape)
                                .background(Color.White, CircleShape)
                                .clickable {
                                    soundManager.playSuccess()
                                    pieces = pieces.map {
                                        if (it.id == piece.id) it.copy(isPlaced = true) else it
                                    }
                                    if (pieces.all { it.isPlaced }) {
                                        showCelebration = true
                                    }
                                },
                            contentAlignment = Alignment.Center
                        ) {
                            Text(text = piece.emoji, fontSize = 36.sp)
                        }
                    } else {
                        Spacer(modifier = Modifier.size(64.dp))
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
