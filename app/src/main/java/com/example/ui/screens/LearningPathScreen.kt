package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.CourseData
import com.example.data.CourseNode
import com.example.data.CourseSection
import com.example.data.NodeType
import com.example.ui.MainViewModel
import com.example.ui.components.GlassCard
import com.example.ui.theme.AccentOrange
import com.example.ui.theme.AccentYellow
import com.example.ui.theme.CardGlass
import com.example.ui.theme.CardGlassBorder
import com.example.ui.theme.Gold
import com.example.ui.theme.LockedGrey
import com.example.ui.theme.LockedText
import com.example.ui.theme.PrimaryBackground
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

@Composable
fun LearningPathScreen(
    viewModel: MainViewModel,
    onStartLesson: (CourseNode) -> Unit
) {
    val profile by viewModel.userProfile.collectAsState()
    val scrollState = rememberScrollState()

    val safeProfile = profile ?: return

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PrimaryBackground)
            .verticalScroll(scrollState)
            .testTag("learning_path_root")
    ) {
        // --- COURSE SUMMARY HEADER ---
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(CardGlass)
                .padding(20.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "ENGLISH SYLLABUS",
                        color = AccentOrange,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 2.sp
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Your Learning Path",
                        color = TextPrimary,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                // Total completed status bubble
                val completedCount = safeProfile.completedNodeIds.split(",").filter { it.isNotEmpty() }.size
                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(12.dp))
                        .background(Gold.copy(alpha = 0.15f))
                        .border(1.dp, Gold, RoundedCornerShape(12.dp))
                        .padding(horizontal = 10.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Star,
                        contentDescription = "Completed",
                        tint = Gold,
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "$completedCount Done",
                        color = Gold,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // --- SECTIONS PATH LIST ---
        CourseData.sections.forEachIndexed { sectionIdx, section ->
            val isSectionUnlocked = sectionIdx <= safeProfile.unlockedSectionIndex

            SectionBlock(
                section = section,
                isUnlocked = isSectionUnlocked,
                completedNodeIds = safeProfile.completedNodeIds.split(",").toSet(),
                onNodeClick = { node ->
                    if (isSectionUnlocked) {
                        if (node.nodeType == NodeType.TREASURE) {
                            if (!safeProfile.completedNodeIds.split(",").contains(node.id)) {
                                viewModel.claimTreasure(node)
                            }
                        } else {
                            viewModel.startLesson(node)
                            onStartLesson(node)
                        }
                    }
                }
            )
        }

        Spacer(modifier = Modifier.height(32.dp))
    }
}

@Composable
fun SectionBlock(
    section: CourseSection,
    isUnlocked: Boolean,
    completedNodeIds: Set<String>,
    onNodeClick: (CourseNode) -> Unit
) {
    val themeColor = Color(android.graphics.Color.parseColor(section.colorHex))

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp)
    ) {
        // --- Section Info Divider Card ---
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .clip(RoundedCornerShape(20.dp))
                .background(if (isUnlocked) CardGlass else Color(0x0A000000))
                .border(
                    1.dp,
                    if (isUnlocked) themeColor.copy(alpha = 0.3f) else Color(0x1A000000),
                    RoundedCornerShape(20.dp)
                )
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Section Indicator
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(if (isUnlocked) themeColor else LockedGrey),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "${section.index + 1}",
                        color = if (isUnlocked) Color.White else Color.Gray,
                        fontWeight = FontWeight.Bold,
                        fontSize = 18.sp
                    )
                }

                Spacer(modifier = Modifier.width(16.dp))

                Column {
                    Text(
                        text = section.title.uppercase(),
                        color = if (isUnlocked) TextPrimary else Color.Gray,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp,
                        letterSpacing = 1.sp
                    )
                    Text(
                        text = section.description,
                        color = if (isUnlocked) TextSecondary else LockedText,
                        fontSize = 12.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // --- Render curved path of nodes ---
        // To draw connecting line, we will use a drawBehind modifier on the column of nodes.
        val nodeCount = section.nodes.size
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .drawBehind {
                    // Draw a dashed path connecting nodes vertically
                    val pathEffect = PathEffect.dashPathEffect(floatArrayOf(15f, 15f), 0f)
                    val lineColor = if (isUnlocked) themeColor.copy(alpha = 0.4f) else Color(0x1A000000)

                    // Draw connecting lines between consecutive nodes
                    for (i in 0 until nodeCount - 1) {
                        // Alternate offsets: center (0), left (-40dp), right (+40dp)
                        val startXOffset = when (i % 3) {
                            0 -> 0f
                            1 -> -40.dp.toPx()
                            else -> 40.dp.toPx()
                        }
                        val endXOffset = when ((i + 1) % 3) {
                            0 -> 0f
                            1 -> -40.dp.toPx()
                            else -> 40.dp.toPx()
                        }

                        // Approximate relative coordinates of consecutive nodes:
                        // Each node occupies roughly 130.dp height
                        val startY = i * 140.dp.toPx() + 40.dp.toPx() // circle center approx
                        val endY = (i + 1) * 140.dp.toPx() + 40.dp.toPx()

                        drawLine(
                            color = lineColor,
                            start = Offset(size.width / 2 + startXOffset, startY),
                            end = Offset(size.width / 2 + endXOffset, endY),
                            strokeWidth = 3.dp.toPx(),
                            pathEffect = pathEffect
                        )
                    }
                },
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(60.dp)
        ) {
            section.nodes.forEachIndexed { idx, node ->
                val isNodeCompleted = completedNodeIds.contains(node.id)
                // Determine if this is the active/unlocked level
                val isNodeUnlocked = isUnlocked // Simplified for prototype: if section is unlocked, nodes are playable

                // Alternate offsets: center (idx%3 == 0), left (idx%3 == 1), right (idx%3 == 2)
                val xOffset = when (idx % 3) {
                    0 -> 0.dp
                    1 -> (-40).dp
                    else -> 40.dp
                }

                PathNodeItem(
                    node = node,
                    isUnlocked = isNodeUnlocked,
                    isCompleted = isNodeCompleted,
                    xOffset = xOffset,
                    themeColor = themeColor,
                    onClick = { onNodeClick(node) }
                )
            }
        }
    }
}

@Composable
fun PathNodeItem(
    node: CourseNode,
    isUnlocked: Boolean,
    isCompleted: Boolean,
    xOffset: androidx.compose.ui.unit.Dp,
    themeColor: Color,
    onClick: () -> Unit
) {
    val glowColor = if (isCompleted) Gold else if (isUnlocked) themeColor else Color.Transparent

    Column(
        modifier = Modifier
            .offset(x = xOffset)
            .testTag("node_${node.id}"),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Glowing Circle Button
        Box(
            modifier = Modifier
                .size(76.dp)
                .clip(CircleShape)
                .background(
                    if (isCompleted) {
                        Brush.radialGradient(listOf(Gold, Color(0xFFB8860B)))
                    } else if (isUnlocked) {
                        Brush.radialGradient(listOf(themeColor, themeColor.copy(alpha = 0.6f)))
                    } else {
                        Brush.radialGradient(listOf(Color(0xFFE5E7EB), Color(0xFFD1D5DB)))
                    }
                )
                .border(
                    if (isCompleted || isUnlocked) 3.dp else 1.dp,
                    if (isCompleted) Gold else if (isUnlocked) Color.White else Color(0xFFBDC3C7),
                    CircleShape
                )
                .clickable(enabled = isUnlocked, onClick = onClick),
            contentAlignment = Alignment.Center
        ) {
            // Node content/emojis or icons
            if (!isUnlocked) {
                Icon(
                    imageVector = Icons.Default.Lock,
                    contentDescription = "Locked",
                    tint = Color.Gray,
                    modifier = Modifier.size(24.dp)
                )
            } else {
                val icon = when (node.nodeType) {
                    NodeType.TREASURE -> Icons.Default.Star
                    NodeType.BOSS -> Icons.Default.Warning
                    NodeType.CHECKPOINT -> Icons.Default.CheckCircle
                    NodeType.REVIEW -> Icons.Default.Refresh
                    else -> when (node.iconName) {
                        "text_fields" -> Icons.Default.Add
                        "volume_up" -> Icons.Default.PlayArrow
                        "palette" -> Icons.Default.Star
                        "restaurant" -> Icons.Default.Star
                        "groups" -> Icons.Default.Person
                        "waving_hand" -> Icons.Default.Face
                        else -> Icons.Default.Info
                    }
                }
                Icon(
                    imageVector = icon,
                    contentDescription = node.title,
                    tint = Color.White,
                    modifier = Modifier.size(32.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Title Tag Card
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(8.dp))
                .background(if (isUnlocked) CardGlass else Color(0xFFE5E7EB))
                .border(
                    1.dp,
                    if (isCompleted) Gold.copy(alpha = 0.5f) else if (isUnlocked) themeColor.copy(alpha = 0.5f) else Color(0x1A000000),
                    RoundedCornerShape(8.dp)
                )
                .padding(horizontal = 10.dp, vertical = 4.dp)
        ) {
            Text(
                text = node.title,
                color = if (isCompleted) Gold else if (isUnlocked) TextPrimary else Color.Gray,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
        }
    }
}
