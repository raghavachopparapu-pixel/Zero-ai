package com.example.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.PrecisionManufacturing
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Sync
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.ui.layout.LayoutCoordinates
import androidx.compose.ui.layout.onGloballyPositioned
import kotlin.math.cos
import kotlin.math.sin

data class NodeData(
    val id: String,
    val title: String,
    val subtitle: String,
    val icon: ImageVector,
    val description: String,
    val history: List<String>
)

val ecosystemNodes = listOf(
    NodeData("reasoning", "Top-Tier\nReasoning", "Deep analysis &\nmulti-step logic.", Icons.Default.Psychology, "Advanced cognitive engine capable of multi-layered deductive reasoning. Outperforms standard heuristic models by applying dynamic logical constraints to solve complex, unprecedented problems.", listOf("System initialized.", "Cognitive bounds expanded.", "Logic verification: PASSED")),
    NodeData("multimodal", "Multimodal\nIntegration", "Sees, hears, &\ngenerates media.", Icons.Default.Visibility, "Synthesizes parallel data streams including visual cortex feeds, auditory spectrum analysis, and spatial geometry to form a cohesive understanding of the environment.", listOf("Vision feed linked.", "Audio processors active.", "Cross-modal sync achieved.")),
    NodeData("context", "Massive\nContext", "Huge dataset\nretention.", Icons.Default.MenuBook, "Maintains near-infinite episodic memory. Capable of instant retrieval across billions of parameters, ensuring no critical data is lost during extended operational cycles.", listOf("Indexing complete.", "Retrieval latency: 0.04ms.", "Memory expansion successful.")),
    NodeData("autonomous", "Autonomous\nAgents", "Workflow\nmanagement.", Icons.Default.PrecisionManufacturing, "Self-directed execution routines. Manages sub-agents, allocates resources, and dynamically adjusts external tool utilization without human intervention.", listOf("Sub-routines active.", "Tool proxy configured.", "Execution loop stable.")),
    NodeData("adaptability", "Real-Time\nAdaptability", "Instant learning\n& habits.", Icons.Default.Sync, "Continuous feedback integration. Modifies underlying behavioral models on-the-fly based on immediate success/failure ratios and user interaction patterns.", listOf("Feedback loop online.", "Heuristics updated.", "Adaptation complete."))
)

@Composable
fun DashboardScreen() {
    val cyanGlow = Color(0xFF00FFFF)
    var selectedNode by remember { mutableStateOf<NodeData?>(null) }
    
    val infiniteTransition = rememberInfiniteTransition(label = "pulse")
    val pulseAlpha by infiniteTransition.animateFloat(
        initialValue = 0.3f,
        targetValue = 1.0f,
        animationSpec = infiniteRepeatable(
            animation = tween(1500, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulseAlpha"
    )
    
    val dataLineProgress by infiniteTransition.animateFloat(
        initialValue = -0.2f,
        targetValue = 1.2f,
        animationSpec = infiniteRepeatable(
            animation = tween(3000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "dataLineProgress"
    )
    
    val pulseProgress by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(2000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "pulseProgress"
    )

    var boxCoordinates by remember { mutableStateOf<LayoutCoordinates?>(null) }
    var hubCenter by remember { mutableStateOf(Offset.Unspecified) }
    val nodeCenters = remember { mutableStateMapOf<Int, Offset>() }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .drawBehind {
                val gridSize = 20.dp.toPx()
                val lineAlpha = 0.03f
                for (x in 0..size.width.toInt() step gridSize.toInt()) {
                    drawLine(
                        color = Color.White.copy(alpha = lineAlpha),
                        start = Offset(x.toFloat(), 0f),
                        end = Offset(x.toFloat(), size.height),
                        strokeWidth = 1f
                    )
                }
                for (y in 0..size.height.toInt() step gridSize.toInt()) {
                    drawLine(
                        color = Color.White.copy(alpha = lineAlpha),
                        start = Offset(0f, y.toFloat()),
                        end = Offset(size.width, y.toFloat()),
                        strokeWidth = 1f
                    )
                }
            }
    ) {
        Row(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier.weight(1f).fillMaxHeight(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Header Section
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                        .drawBehind {
                            drawLine(
                                color = Color.White.copy(alpha = 0.1f),
                                start = Offset(0f, size.height),
                                end = Offset(size.width, size.height),
                                strokeWidth = 1f
                            )
                        }
                        .padding(bottom = 16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "SYSTEM STATUS: OPTIMAL",
                        color = Color.White.copy(alpha = 0.4f),
                        fontFamily = FontFamily.Monospace,
                        fontWeight = FontWeight.Bold,
                        fontSize = 10.sp,
                        letterSpacing = 2.sp
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .drawBehind {
                                drawLine(
                                    color = Color.White.copy(alpha = 0.2f),
                                    start = Offset(0f, 0f),
                                    end = Offset(size.width, 0f),
                                    strokeWidth = 1f
                                )
                                drawLine(
                                    color = Color.White.copy(alpha = 0.2f),
                                    start = Offset(0f, size.height),
                                    end = Offset(size.width, size.height),
                                    strokeWidth = 1f
                                )
                            }
                            .padding(vertical = 12.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "ZERO",
                            color = Color.White,
                            fontFamily = FontFamily.Monospace,
                            fontWeight = FontWeight.Bold,
                            fontSize = 32.sp,
                            letterSpacing = 8.sp
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    
                    Text(
                        text = "THE MYTH OF THE 'PEAK' AI",
                        color = Color.White.copy(alpha = 0.6f),
                        fontFamily = FontFamily.Monospace,
                        fontSize = 10.sp,
                        letterSpacing = 2.sp,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "COLLABORATIVE INTELLIGENCE IS A COLLECTION OF SPECIALIZED AGENTS, NOT A SINGLE MONOLITHIC ENTITY.",
                        color = Color.White.copy(alpha = 0.4f),
                        fontFamily = FontFamily.Monospace,
                        fontSize = 9.sp,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(horizontal = 32.dp),
                        lineHeight = 12.sp
                    )
                }
                
                // Main Content Area: Responsive High-Density Grid
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .onGloballyPositioned { boxCoordinates = it },
                    contentAlignment = Alignment.Center
                ) {
                    // Background connections
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        if (hubCenter != Offset.Unspecified) {
                            drawCircle(
                                color = Color.White.copy(alpha = 0.05f),
                                radius = 120.dp.toPx(),
                                center = hubCenter,
                                style = Stroke(width = 1f)
                            )
                            drawCircle(
                                color = Color.White.copy(alpha = 0.05f),
                                radius = 180.dp.toPx(),
                                center = hubCenter,
                                style = Stroke(width = 1f)
                            )
                            
                            nodeCenters.forEach { (index, nodeCenter) ->
                                if (nodeCenter != Offset.Unspecified) {
                                    drawLine(
                                        color = Color.White.copy(alpha = 0.1f),
                                        start = nodeCenter,
                                        end = hubCenter,
                                        strokeWidth = 2f
                                    )
                                    
                                    val currentX = nodeCenter.x + (hubCenter.x - nodeCenter.x) * pulseProgress
                                    val currentY = nodeCenter.y + (hubCenter.y - nodeCenter.y) * pulseProgress
                                    
                                    val tailProgress = kotlin.math.max(0f, pulseProgress - 0.15f)
                                    val tailX = nodeCenter.x + (hubCenter.x - nodeCenter.x) * tailProgress
                                    val tailY = nodeCenter.y + (hubCenter.y - nodeCenter.y) * tailProgress
                                    
                                    drawLine(
                                        color = cyanGlow.copy(alpha = 0.5f),
                                        start = Offset(tailX, tailY),
                                        end = Offset(currentX, currentY),
                                        strokeWidth = 4f
                                    )
                                    
                                    drawCircle(
                                        color = cyanGlow,
                                        radius = 3.dp.toPx(),
                                        center = Offset(currentX, currentY)
                                    )
                                }
                            }
                        }
                    }
                    
                    // Grid Layout for Nodes
                    Column(
                        modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceEvenly
                        ) {
                            NodeItemVertical(
                                node = ecosystemNodes[0],
                                cyanGlow = cyanGlow,
                                onClick = { selectedNode = ecosystemNodes[0] },
                                modifier = Modifier.onGloballyPositioned {
                                    boxCoordinates?.let { parent ->
                                        val position = parent.localPositionOf(it, Offset.Zero)
                                        nodeCenters[0] = position + Offset(it.size.width / 2f, it.size.height / 2f)
                                    }
                                }
                            )
                            NodeItemVertical(
                                node = ecosystemNodes[1],
                                cyanGlow = cyanGlow,
                                onClick = { selectedNode = ecosystemNodes[1] },
                                modifier = Modifier.onGloballyPositioned {
                                    boxCoordinates?.let { parent ->
                                        val position = parent.localPositionOf(it, Offset.Zero)
                                        nodeCenters[1] = position + Offset(it.size.width / 2f, it.size.height / 2f)
                                    }
                                }
                            )
                        }
                        
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceEvenly,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            NodeItemVertical(
                                node = ecosystemNodes[2],
                                cyanGlow = cyanGlow,
                                onClick = { selectedNode = ecosystemNodes[2] },
                                modifier = Modifier.onGloballyPositioned {
                                    boxCoordinates?.let { parent ->
                                        val position = parent.localPositionOf(it, Offset.Zero)
                                        nodeCenters[2] = position + Offset(it.size.width / 2f, it.size.height / 2f)
                                    }
                                }
                            )
                            
                            CentralHub(
                                pulseAlpha = pulseAlpha, 
                                cyanGlow = cyanGlow,
                                modifier = Modifier.onGloballyPositioned {
                                    boxCoordinates?.let { parent ->
                                        val position = parent.localPositionOf(it, Offset.Zero)
                                        hubCenter = position + Offset(it.size.width / 2f, it.size.height / 2f)
                                    }
                                }
                            )
                            
                            NodeItemVertical(
                                node = ecosystemNodes[3],
                                cyanGlow = cyanGlow,
                                onClick = { selectedNode = ecosystemNodes[3] },
                                modifier = Modifier.onGloballyPositioned {
                                    boxCoordinates?.let { parent ->
                                        val position = parent.localPositionOf(it, Offset.Zero)
                                        nodeCenters[3] = position + Offset(it.size.width / 2f, it.size.height / 2f)
                                    }
                                }
                            )
                        }
                        
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.Center
                        ) {
                            NodeItemVertical(
                                node = ecosystemNodes[4],
                                cyanGlow = cyanGlow,
                                onClick = { selectedNode = ecosystemNodes[4] },
                                modifier = Modifier.onGloballyPositioned {
                                    boxCoordinates?.let { parent ->
                                        val position = parent.localPositionOf(it, Offset.Zero)
                                        nodeCenters[4] = position + Offset(it.size.width / 2f, it.size.height / 2f)
                                    }
                                }
                            )
                        }
                    }
                }
                
                // Terminal Overlay
                TerminalLogOverlay(cyanGlow = cyanGlow)
                
                // Footer Section
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.White.copy(alpha = 0.05f))
                        .drawBehind {
                            drawLine(
                                color = Color.White.copy(alpha = 0.1f),
                                start = Offset(0f, 0f),
                                end = Offset(size.width, 0f),
                                strokeWidth = 1f
                            )
                        }
                        .padding(16.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "INTEGRATED SYSTEM IN ACTION",
                            color = Color.White.copy(alpha = 0.6f),
                            fontFamily = FontFamily.Monospace,
                            fontSize = 10.sp,
                            letterSpacing = 2.sp
                        )
                        Text(
                            text = "ACTIVE_STREAM",
                            color = cyanGlow,
                            fontFamily = FontFamily.Monospace,
                            fontSize = 8.sp,
                            modifier = Modifier
                                .border(1.dp, cyanGlow.copy(alpha = 0.5f), RoundedCornerShape(4.dp))
                                .padding(horizontal = 8.dp, vertical = 2.dp)
                        )
                    }
                    
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    // Scrolling Data Line Component
                    WorkflowDataLine(dataLineProgress = dataLineProgress, cyanGlow = cyanGlow)
                    
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Bottom
                    ) {
                        Text(
                            text = "COORD: 51.5074 N, 0.1278 W\nTS: 172945200.00",
                            color = Color.White.copy(alpha = 0.2f),
                            fontFamily = FontFamily.Monospace,
                            fontSize = 8.sp,
                            lineHeight = 12.sp
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(16.dp), verticalAlignment = Alignment.Bottom) {
                            Box(modifier = Modifier.width(4.dp).height(16.dp).background(Color.White.copy(alpha = 0.1f)))
                            Box(modifier = Modifier.width(4.dp).height(24.dp).background(Color.White.copy(alpha = 0.4f)))
                            Box(modifier = Modifier.width(4.dp).height(12.dp).background(Color.White.copy(alpha = 0.1f)))
                        }
                    }
                }
            }
            
            // Performance Sidebar
            PerformanceSidebar(cyanGlow = cyanGlow, modifier = Modifier.width(80.dp).fillMaxHeight())
        }
        
        // Full-screen Modal Overlay
        AnimatedVisibility(visible = selectedNode != null) {
            selectedNode?.let { node ->
                NodeModal(node = node, onClose = { selectedNode = null }, cyanGlow = cyanGlow)
            }
        }
    }
}

@Composable
fun TerminalLogOverlay(cyanGlow: Color, modifier: Modifier = Modifier) {
    val logs = remember { mutableStateListOf(
        "Initializing core system...",
        "Establishing neural pathways...",
        "Connecting specialized agents..."
    ) }
    
    LaunchedEffect(Unit) {
        val messages = listOf(
            "Agent [Reasoning] computing logic...",
            "Agent [Context] indexing massive datasets...",
            "Agent [Multimodal] analyzing vision feed...",
            "Agent [Autonomous] managing external tools...",
            "Agent [Adaptability] syncing user habits..."
        )
        while(true) {
            delay(kotlin.random.Random.nextLong(1500, 3000))
            if (logs.size > 4) logs.removeAt(0)
            logs.add(messages.random())
        }
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(Color.Black.copy(alpha = 0.8f))
            .border(1.dp, Color.White.copy(alpha = 0.1f))
            .padding(12.dp)
    ) {
        logs.forEach { log ->
            Text(
                text = "> \$ $log",
                color = Color.White.copy(alpha = 0.5f),
                fontFamily = FontFamily.Monospace,
                fontSize = 8.sp
            )
        }
        Spacer(modifier = Modifier.height(4.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = "root@zero:~# ",
                color = cyanGlow,
                fontFamily = FontFamily.Monospace,
                fontSize = 9.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "INIT OVERRIDE: CREATE AI TO BEAT EVERY AI...",
                color = Color.White,
                fontFamily = FontFamily.Monospace,
                fontSize = 9.sp,
                fontWeight = FontWeight.Bold
            )
            val blinkAlpha by rememberInfiniteTransition(label = "").animateFloat(
                initialValue = 1f, targetValue = 0f, 
                animationSpec = infiniteRepeatable(tween(500), RepeatMode.Reverse), label = ""
            )
            Box(modifier = Modifier.width(6.dp).height(12.dp).alpha(blinkAlpha).background(Color.White))
        }
    }
}

@Composable
fun PerformanceSidebar(cyanGlow: Color, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .background(Color.Black)
            .border(1.dp, Color.White.copy(alpha = 0.1f))
            .padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "METRICS",
            color = Color.White.copy(alpha = 0.4f),
            fontFamily = FontFamily.Monospace,
            fontSize = 8.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 2.sp
        )
        Spacer(modifier = Modifier.height(8.dp))
        
        MetricChart(label = "CPU", cyanGlow = cyanGlow)
        MetricChart(label = "MEM", cyanGlow = cyanGlow)
        MetricChart(label = "LAT", cyanGlow = cyanGlow)
    }
}

@Composable
fun MetricChart(label: String, cyanGlow: Color) {
    var value by remember { mutableStateOf(50f) }
    LaunchedEffect(Unit) {
        while(true) {
            delay(1000)
            value = 30f + kotlin.random.Random.nextFloat() * (95f - 30f)
        }
    }
    
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = label,
            color = Color.White.copy(alpha = 0.6f),
            fontFamily = FontFamily.Monospace,
            fontSize = 8.sp
        )
        Spacer(modifier = Modifier.height(4.dp))
        Box(
            modifier = Modifier
                .width(40.dp)
                .height(40.dp)
                .drawBehind {
                    val progress = value / 100f
                    drawArc(
                        color = Color.White.copy(alpha = 0.2f),
                        startAngle = 135f,
                        sweepAngle = 270f,
                        useCenter = false,
                        style = Stroke(width = 2f)
                    )
                    drawArc(
                        color = if (value > 85f) Color.Red else cyanGlow,
                        startAngle = 135f,
                        sweepAngle = 270f * progress,
                        useCenter = false,
                        style = Stroke(width = 2f)
                    )
                },
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "${value.toInt()}%",
                color = Color.White,
                fontFamily = FontFamily.Monospace,
                fontSize = 8.sp
            )
        }
    }
}

@Composable
fun NodeModal(node: NodeData, onClose: () -> Unit, cyanGlow: Color) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.95f))
            .clickable(onClick = onClose),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .width(300.dp)
                .border(1.dp, Color.White.copy(alpha = 0.2f))
                .background(Color.Black)
                .padding(24.dp)
                .clickable(enabled = false, onClick = {}) // block clicks inside
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = node.icon,
                        contentDescription = null,
                        tint = cyanGlow,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = node.title.replace("\n", " ").uppercase(),
                        color = Color.White,
                        fontFamily = FontFamily.Monospace,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                IconButton(onClick = onClose, modifier = Modifier.size(24.dp)) {
                    Icon(imageVector = Icons.Default.Close, contentDescription = "Close", tint = Color.White)
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            Box(modifier = Modifier.fillMaxWidth().height(1.dp).background(Color.White.copy(alpha = 0.2f)))
            Spacer(modifier = Modifier.height(16.dp))
            
            Text(
                text = "DESCRIPTION",
                color = cyanGlow,
                fontFamily = FontFamily.Monospace,
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = node.description,
                color = Color.White.copy(alpha = 0.7f),
                fontFamily = FontFamily.Monospace,
                fontSize = 12.sp,
                lineHeight = 16.sp
            )
            
            Spacer(modifier = Modifier.height(24.dp))
            
            Text(
                text = "SYSTEM HISTORY",
                color = cyanGlow,
                fontFamily = FontFamily.Monospace,
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(8.dp))
            node.history.forEach { entry ->
                Row(modifier = Modifier.padding(vertical = 2.dp), verticalAlignment = Alignment.Top) {
                    Text(text = "> ", color = Color.White.copy(alpha = 0.4f), fontFamily = FontFamily.Monospace, fontSize = 10.sp)
                    Text(text = entry, color = Color.White.copy(alpha = 0.7f), fontFamily = FontFamily.Monospace, fontSize = 10.sp)
                }
            }
        }
    }
}

@Composable
fun WorkflowDataLine(dataLineProgress: Float, cyanGlow: Color) {
    val steps = listOf("RESEARCH", "CODING", "CREATIVE", "SOLVED")
    
    Box(
        modifier = Modifier.fillMaxWidth().height(48.dp),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val startY = size.height / 2
            
            // Background line
            drawLine(
                color = Color.White.copy(alpha = 0.2f),
                start = Offset(0f, startY),
                end = Offset(size.width, startY),
                strokeWidth = 2f
            )
            
            // Moving packet
            val packetX = size.width * dataLineProgress
            drawLine(
                color = cyanGlow.copy(alpha = 0.5f),
                start = Offset(packetX - 100f, startY),
                end = Offset(packetX, startY),
                strokeWidth = 4f
            )
            drawCircle(
                color = cyanGlow,
                radius = 4.dp.toPx(),
                center = Offset(packetX, startY)
            )
        }
        
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            steps.forEachIndexed { index, label ->
                val stepFraction = index.toFloat() / (steps.size - 1)
                // Highlight when packet is near or has passed the final step
                val isHighlighted = kotlin.math.abs(dataLineProgress - stepFraction) < 0.15f || (index == 3 && dataLineProgress > 1.0f)
                
                val color by animateColorAsState(if (isHighlighted) cyanGlow else Color.White)
                
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Box(
                        modifier = Modifier
                            .size(16.dp)
                            .clip(CircleShape)
                            .background(if (isHighlighted) cyanGlow.copy(alpha = 0.2f) else Color.Black)
                            .border(1.dp, color, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        if (index == 3) {
                            Icon(
                                imageVector = Icons.Default.Check,
                                contentDescription = null,
                                tint = color,
                                modifier = Modifier.size(10.dp)
                            )
                        } else {
                            Box(modifier = Modifier.size(6.dp).clip(CircleShape).background(color))
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = label,
                        color = color,
                        fontFamily = FontFamily.Monospace,
                        fontSize = 8.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
fun CentralHub(pulseAlpha: Float, cyanGlow: Color, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .size(120.dp)
            .clip(CircleShape)
            .background(Color.Black.copy(alpha = 0.8f))
            .border(1.dp, Color.White.copy(alpha = 0.4f), CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .size(96.dp)
                .clip(CircleShape)
                .border(2.dp, Color.White, CircleShape)
                .padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .clip(CircleShape)
                    .background(cyanGlow)
                    .alpha(pulseAlpha)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "COLLABORATIVE\nINTELLIGENCE\nECOSYSTEM",
                color = Color.White,
                fontFamily = FontFamily.Monospace,
                fontSize = 7.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                lineHeight = 10.sp,
                letterSpacing = (-0.5).sp
            )
        }
    }
}

@Composable
fun NodeItemVertical(
    node: NodeData,
    cyanGlow: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    
    // Status indicator pulse
    val infiniteTransition = rememberInfiniteTransition(label = "")
    val statusPulse by infiniteTransition.animateFloat(
        initialValue = 0.2f, targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(kotlin.random.Random.nextInt(1000, 2000), easing = LinearEasing), RepeatMode.Reverse), label = ""
    )
    
    val color by animateColorAsState(if (isPressed) cyanGlow else Color.White)
    val textAlpha by animateFloatAsState(if (isPressed) 1f else 0f)
    val scale by animateFloatAsState(if (isPressed) 1.05f else 1f)

    Column(
        modifier = modifier
            .width(100.dp)
            .scale(scale)
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                onClick = onClick
            ),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(if (isPressed) cyanGlow.copy(alpha = 0.15f) else Color.Black)
                .border(1.dp, color, RoundedCornerShape(12.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = node.icon,
                contentDescription = null,
                tint = color,
                modifier = Modifier.size(20.dp)
            )
            // Real-time status indicator
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(4.dp)
                    .size(4.dp)
                    .clip(CircleShape)
                    .background(Color.White.copy(alpha = statusPulse))
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = node.title.uppercase(),
            color = color,
            fontFamily = FontFamily.Monospace,
            fontWeight = FontWeight.Bold,
            fontSize = 9.sp,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = node.subtitle,
            color = Color.White,
            fontFamily = FontFamily.Monospace,
            fontSize = 7.sp,
            lineHeight = 10.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier.alpha(textAlpha)
        )
    }
}
