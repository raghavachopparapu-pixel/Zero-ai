package com.example.ui

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.keyframes
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.random.Random

@Composable
fun ZeroBootSequence(onComplete: () -> Unit) {
    val glyphs = listOf("▲", "▰", "⧉", "⌽", "⧈", "⚙", "☄", "⚓", "⚔", "⁂", "⁜", "☋", "☌", "⏍", "⚿", "⛬", "⛶", "λ", "§", "Ø", "Æ", "Ψ")
    
    val capabilities = listOf(
        "Real-time language translation", "Smart home device control", "Fitness and wellness tracking",
        "Predictive text and email drafting", "Automated budget and expense tracking", "Personalized news and content aggregator",
        "Voice-controlled task manager", "AI-driven music composition", "Virtual interior design assistant",
        "Resume building and career advice", "Recipe generator from available ingredients", "Language learning conversational partner",
        "Automated travel itinerary planner", "Meditation and mindfulness guide", "Smart calendar scheduling assistant"
    )

    var phase by remember { mutableIntStateOf(0) }
    
    val yOffsets = List(4) { remember { Animatable(-1500f) } }
    val alphas = List(4) { remember { Animatable(0f) } }
    val xOffsets = List(4) { remember { Animatable(0f) } } // for the swap
    val glowAlphas = List(4) { remember { Animatable(0f) } }
    
    val currentChars = remember { mutableStateListOf(" ", " ", " ", " ") }
    val isLocked = remember { mutableStateListOf(false, false, false, false) }
    
    // Initial arrangement is Z, R, E, O
    val targetWord = listOf("Z", "R", "E", "O")
    
    var terminalText by remember { mutableStateOf("// SYSTEM_READY") }
    val terminalAlpha = remember { Animatable(0f) }
    
    val bgLinesAlpha = remember { Animatable(0f) }

    LaunchedEffect(Unit) {
        launch { bgLinesAlpha.animateTo(0.15f, tween(2000)) }
        launch { terminalAlpha.animateTo(1f, tween(1000)) }
        
        delay(400)
        terminalText = "// INITIALIZING MANIFESTATION..."
        
        // Phase 1: Cryptographic Drop
        val dropJobs = targetWord.indices.map { i ->
            launch {
                delay(listOf(250L, 650L, 150L, 450L)[i])
                launch { alphas[i].animateTo(1f, animationSpec = tween(500)) }
                yOffsets[i].animateTo(
                    targetValue = 0f, 
                    animationSpec = keyframes {
                        durationMillis = 900
                        -1500f at 0
                        80f at 600
                        -30f at 750
                        0f at 900
                    }
                )
            }
        }
        
        // Let them mutate
        delay(2300)
        
        // 1. 2nd symbol (index 1) stabilizes to 'R'
        isLocked[1] = true
        currentChars[1] = "R"
        launch { glowAlphas[1].animateTo(1f, tween(500)) }
        terminalText = "// DECRYPTING: NODE_02 -> [R]"
        launch { terminalAlpha.snapTo(0.5f); terminalAlpha.animateTo(1f, tween(200)) }
        delay(700)
        
        // 2. 1st symbol (index 0) stabilizes to 'Z'
        isLocked[0] = true
        currentChars[0] = "Z"
        launch { glowAlphas[0].animateTo(1f, tween(500)) }
        terminalText = "// DECRYPTING: NODE_01 -> [Z]"
        launch { terminalAlpha.snapTo(0.5f); terminalAlpha.animateTo(1f, tween(200)) }
        delay(700)
        
        // 3. 3rd symbol (index 2) stabilizes to 'E'
        isLocked[2] = true
        currentChars[2] = "E"
        launch { glowAlphas[2].animateTo(1f, tween(500)) }
        terminalText = "// DECRYPTING: NODE_03 -> [E]"
        launch { terminalAlpha.snapTo(0.5f); terminalAlpha.animateTo(1f, tween(200)) }
        delay(700)
        
        // 4. 4th symbol (index 3) stabilizes to 'O'
        isLocked[3] = true
        currentChars[3] = "O"
        launch { glowAlphas[3].animateTo(1f, tween(500)) }
        terminalText = "// DECRYPTING: NODE_04 -> [O]"
        launch { terminalAlpha.snapTo(0.5f); terminalAlpha.animateTo(1f, tween(200)) }
        delay(800)
        
        // Spatial Correction
        terminalText = "// CORRELATING DATA SEQUENCES..."
        launch { terminalAlpha.snapTo(0.5f); terminalAlpha.animateTo(1f, tween(200)) }
        
        // Swap 'R' (index 1) and 'E' (index 2)
        // We will move index 1 to the right by (width of char + gap), and index 2 to the left
        // Just approximate with dp offset. Let's say the swap distance is 80f
        val swapDistance = 84f
        launch { xOffsets[1].animateTo(swapDistance, tween(800, easing = LinearEasing)) }
        launch { xOffsets[2].animateTo(-swapDistance, tween(800, easing = LinearEasing)) }
        
        delay(1000)
        
        terminalText = "// ZERO MANIFESTATION RUNTIME: ACTIVE."
        launch { terminalAlpha.snapTo(0.5f); terminalAlpha.animateTo(1f, tween(200)) }
        
        // Rapid capability injection simulation
        launch {
            capabilities.forEach { cap ->
                delay(100)
                terminalText = "> INTEGRATING: ${cap.uppercase()}"
            }
            delay(300)
            terminalText = "// ALL SYSTEMS GO"
            delay(1000)
            phase = 10
            onComplete()
        }
    }
    
    // Mutation Loop
    LaunchedEffect(Unit) {
        while (phase < 10) {
            for (i in 0..3) {
                if (!isLocked[i]) {
                    currentChars[i] = glyphs.random()
                }
            }
            delay(50)
        }
    }
    
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .drawBehind {
                val gridSize = 40.dp.toPx()
                for (x in 0..size.width.toInt() step gridSize.toInt()) {
                    drawLine(
                        color = Color.White.copy(alpha = bgLinesAlpha.value * 0.3f),
                        start = Offset(x.toFloat(), 0f),
                        end = Offset(x.toFloat(), size.height),
                        strokeWidth = 1f
                    )
                }
                for (y in 0..size.height.toInt() step gridSize.toInt()) {
                    drawLine(
                        color = Color.White.copy(alpha = bgLinesAlpha.value * 0.3f),
                        start = Offset(0f, y.toFloat()),
                        end = Offset(size.width, y.toFloat()),
                        strokeWidth = 1f
                    )
                }
            }, 
        contentAlignment = Alignment.Center
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(24.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            for (i in 0..3) {
                Box(
                    modifier = Modifier
                        .offset(x = xOffsets[i].value.dp, y = yOffsets[i].value.dp)
                        .alpha(alphas[i].value),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = currentChars[i],
                        color = Color.Transparent, // Drawn via text-shadow effect
                        fontFamily = FontFamily.Monospace,
                        fontSize = 72.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.drawBehind {
                            val paint = Paint().asFrameworkPaint().apply {
                                isAntiAlias = true
                                textSize = 72.sp.toPx()
                                color = android.graphics.Color.WHITE
                                typeface = android.graphics.Typeface.MONOSPACE
                                // Aesthetic glow
                                setShadowLayer(
                                    30f * glowAlphas[i].value,
                                    0f,
                                    0f,
                                    android.graphics.Color.argb((255 * glowAlphas[i].value).toInt(), 255, 255, 255)
                                )
                            }
                            drawIntoCanvas { canvas ->
                                // Center text horizontally and vertically
                                val textWidth = paint.measureText(currentChars[i])
                                val x = (size.width - textWidth) / 2
                                val y = (size.height - (paint.descent() + paint.ascent())) / 2
                                canvas.nativeCanvas.drawText(currentChars[i], x, y, paint)
                            }
                        }
                    )
                    // We need a dummy text to maintain the layout size since we draw text on canvas
                    Text(
                        text = "Z", // max width char
                        color = Color.Transparent,
                        fontFamily = FontFamily.Monospace,
                        fontSize = 72.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
        
        // Terminal Stream
        Text(
            text = terminalText,
            color = Color.White.copy(alpha = 0.7f),
            fontFamily = FontFamily.Monospace,
            fontSize = 12.sp,
            letterSpacing = 2.sp,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 60.dp)
                .alpha(terminalAlpha.value)
        )
    }
}

