package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Block
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.data.local.BedEntity
import com.example.data.model.BedStatus
import com.example.ui.components.StatusBadgePill
import com.example.ui.theme.Brand600
import com.example.ui.theme.MonoSmTextStyle
import com.example.ui.theme.StatusErrorBg
import com.example.ui.theme.StatusErrorBorder
import com.example.ui.theme.StatusErrorText
import com.example.ui.theme.StatusInfoBg
import com.example.ui.theme.StatusInfoBorder
import com.example.ui.theme.StatusInfoText
import com.example.ui.theme.StatusNeutralBg
import com.example.ui.theme.StatusNeutralBorder
import com.example.ui.theme.StatusNeutralText
import com.example.ui.theme.StatusSuccessBg
import com.example.ui.theme.StatusSuccessBorder
import com.example.ui.theme.StatusSuccessText
import com.example.ui.theme.StatusWarningBg
import com.example.ui.theme.StatusWarningBorder
import com.example.ui.theme.StatusWarningText
import com.example.ui.viewmodel.BedInventoryTotals

@Composable
fun LiveBedMapScreen(
    beds: List<BedEntity>,
    bedTotals: BedInventoryTotals,
    activeFilter: String,
    selectedRoomNumber: String?,
    onSelectFilter: (String) -> Unit,
    onSelectRoom: (String?) -> Unit,
    onToggleBlockBed: (BedEntity) -> Unit,
    onAllocateBed: (BedEntity, String, String, String) -> Unit,
    onReleaseBed: (BedEntity) -> Unit,
    modifier: Modifier = Modifier
) {
    var bedToAllocate by remember { mutableStateOf<BedEntity?>(null) }

    val filteredBeds = remember(beds, activeFilter) {
        when (activeFilter) {
            "Only Free Beds" -> beds.filter { it.status == BedStatus.AVAILABLE.name }
            "Double AC" -> beds.filter { it.roomType.contains("Double AC", ignoreCase = true) }
            "Block A · Floor 2" -> beds.filter { it.blockName == "Block A" }
            else -> beds
        }
    }

    val groupedRooms = remember(filteredBeds) {
        filteredBeds.groupBy { it.roomNumber }.toList()
    }

    val selectedRoomBeds = remember(beds, selectedRoomNumber) {
        if (selectedRoomNumber == null) emptyList()
        else beds.filter { it.roomNumber == selectedRoomNumber }
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 16.dp)
            .padding(bottom = 88.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 600.dp)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Live Status Summary Pill Bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                StatusBadgePill(
                    text = "Available: ${bedTotals.available}",
                    bgColor = StatusSuccessBg,
                    textColor = StatusSuccessText,
                    borderColor = StatusSuccessBorder,
                    leadingIcon = Icons.Filled.CheckCircle
                )
                StatusBadgePill(
                    text = "Occupied: ${String.format("%,d", bedTotals.occupied)}",
                    bgColor = StatusErrorBg,
                    textColor = StatusErrorText,
                    borderColor = StatusErrorBorder,
                    leadingIcon = Icons.Filled.Person
                )
                StatusBadgePill(
                    text = "Reserved: ${bedTotals.reserved}",
                    bgColor = StatusInfoBg,
                    textColor = StatusInfoText,
                    borderColor = StatusInfoBorder,
                    leadingIcon = Icons.Filled.Bookmark
                )
                StatusBadgePill(
                    text = "Maint: ${bedTotals.maintenance}",
                    bgColor = StatusWarningBg,
                    textColor = StatusWarningText,
                    borderColor = StatusWarningBorder,
                    leadingIcon = Icons.Filled.Build
                )
                StatusBadgePill(
                    text = "Blocked: ${bedTotals.blocked}",
                    bgColor = StatusNeutralBg,
                    textColor = StatusNeutralText,
                    borderColor = StatusNeutralBorder,
                    leadingIcon = Icons.Filled.Block
                )
            }

            // Filter Chips
            val filters = listOf("Block A · Floor 2", "Only Free Beds", "Double AC", "All Blocks")
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                filters.forEach { label ->
                    val selected = activeFilter == label
                    Surface(
                        shape = CircleShape,
                        color = if (selected) Brand600 else MaterialTheme.colorScheme.surface,
                        border = if (selected) null else BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        modifier = Modifier
                            .heightIn(min = 38.dp)
                            .clip(CircleShape)
                            .clickable { onSelectFilter(label) }
                            .testTag("bed_filter_$label")
                    ) {
                        Box(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = label,
                                style = MaterialTheme.typography.labelSmall,
                                color = if (selected) Color.White else MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }

            // Room Cards
            groupedRooms.forEach { (roomNumber, roomBeds) ->
                if (roomNumber == selectedRoomNumber) {
                    // Rendered in the active Selected Room Drawer below or inline
                }
                val first = roomBeds.first()
                val freeCount = roomBeds.count { it.status == BedStatus.AVAILABLE.name }
                val totalCount = roomBeds.size
                val isFull = freeCount == 0

                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(
                        width = if (roomNumber == selectedRoomNumber) 1.5.dp else 1.dp,
                        color = if (roomNumber == selectedRoomNumber) Brand600 else MaterialTheme.colorScheme.outlineVariant
                    ),
                    shadowElevation = 1.dp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .clickable { onSelectRoom(roomNumber) }
                        .testTag("room_card_$roomNumber")
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = "Room $roomNumber",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = first.roomType,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            if (isFull) {
                                StatusBadgePill(
                                    text = "Full ($totalCount/$totalCount)",
                                    bgColor = StatusErrorBg,
                                    textColor = StatusErrorText,
                                    borderColor = StatusErrorBorder
                                )
                            } else {
                                StatusBadgePill(
                                    text = if (freeCount == 1) "1 Bed Free" else "$freeCount Beds Free",
                                    bgColor = StatusSuccessBg,
                                    textColor = StatusSuccessText,
                                    borderColor = StatusSuccessBorder
                                )
                            }
                        }

                        if (roomBeds.size >= 3) {
                            // 3-column compact bed layout (like Room 202)
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                roomBeds.forEach { bed ->
                                    CompactBedCell(bed = bed, modifier = Modifier.weight(1f))
                                }
                            }
                        } else {
                            // 2-column bed layout (like Room 201 / 204)
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                roomBeds.forEach { bed ->
                                    DetailedBedCell(bed = bed, modifier = Modifier.weight(1f))
                                }
                            }
                        }
                    }
                }
            }

            // Active Selected Room Drawer Card
            AnimatedVisibility(visible = selectedRoomBeds.isNotEmpty()) {
                val roomHeader = selectedRoomBeds.firstOrNull()
                if (roomHeader != null) {
                    val actionBed = selectedRoomBeds.firstOrNull { it.status == BedStatus.AVAILABLE.name }
                        ?: selectedRoomBeds.firstOrNull { it.status == BedStatus.BLOCKED.name }
                        ?: selectedRoomBeds.last()

                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        shadowElevation = 2.dp,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("selected_room_drawer")
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column {
                                    Text(
                                        text = "Selected Room Drawer",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = Brand600
                                    )
                                    Text(
                                        text = "Room ${roomHeader.roomNumber} — ${roomHeader.wingLabel}",
                                        style = MaterialTheme.typography.titleLarge,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                                Box(
                                    modifier = Modifier
                                        .size(36.dp)
                                        .clip(CircleShape)
                                        .background(MaterialTheme.colorScheme.surfaceContainer)
                                        .clickable { onSelectRoom(null) }
                                        .testTag("close_room_drawer"),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.Close,
                                        contentDescription = "Close room drawer",
                                        tint = MaterialTheme.colorScheme.onSurface,
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            }

                            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                selectedRoomBeds.forEach { bed ->
                                    val statusSpec = bedStatusVisuals(bed.status)
                                    Surface(
                                        shape = RoundedCornerShape(8.dp),
                                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Row(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(12.dp),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Column(modifier = Modifier.weight(1f)) {
                                                val headline = if (bed.occupantName != null) {
                                                    "${bed.bedId} · ${bed.occupantName}"
                                                } else if (bed.status == BedStatus.AVAILABLE.name) {
                                                    "${bed.bedId} · Ready for Allocation"
                                                } else {
                                                    "${bed.bedId} · ${statusSpec.label}"
                                                }
                                                Text(
                                                    text = headline,
                                                    style = MaterialTheme.typography.labelMedium,
                                                    color = MaterialTheme.colorScheme.onSurface
                                                )
                                                val sub = if (bed.occupantCourse != null && bed.occupantRollNo != null) {
                                                    "${bed.occupantCourse} · ${bed.occupantRollNo}"
                                                } else {
                                                    bed.note ?: "Tap actions below to update bed"
                                                }
                                                Text(
                                                    text = sub,
                                                    style = MaterialTheme.typography.bodySmall,
                                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                                )
                                            }
                                            Spacer(modifier = Modifier.size(8.dp))
                                            StatusBadgePill(
                                                text = statusSpec.label,
                                                bgColor = statusSpec.bg,
                                                textColor = statusSpec.fg,
                                                borderColor = statusSpec.border
                                            )
                                        }
                                    }
                                }
                            }

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                val isBlocked = actionBed.status == BedStatus.BLOCKED.name
                                val isOccupied = actionBed.status == BedStatus.OCCUPIED.name
                                OutlinedButton(
                                    onClick = {
                                        if (isOccupied) onReleaseBed(actionBed)
                                        else onToggleBlockBed(actionBed)
                                    },
                                    shape = RoundedCornerShape(8.dp),
                                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 12.dp),
                                    modifier = Modifier
                                        .weight(1f)
                                        .heightIn(min = 48.dp)
                                        .testTag("drawer_secondary_action")
                                ) {
                                    Text(
                                        text = when {
                                            isOccupied -> "Vacate ${actionBed.bedId}"
                                            isBlocked -> "Unblock ${actionBed.bedId}"
                                            else -> "Block Bed ${actionBed.bedId}"
                                        },
                                        style = MaterialTheme.typography.labelMedium,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }

                                Button(
                                    onClick = { bedToAllocate = actionBed },
                                    shape = RoundedCornerShape(8.dp),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = MaterialTheme.colorScheme.primary,
                                        contentColor = MaterialTheme.colorScheme.onPrimary
                                    ),
                                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 12.dp),
                                    modifier = Modifier
                                        .weight(1f)
                                        .heightIn(min = 48.dp)
                                        .testTag("drawer_allocate_button")
                                ) {
                                    Text(
                                        text = "Allocate Student",
                                        style = MaterialTheme.typography.labelMedium
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    val targetBed = bedToAllocate
    if (targetBed != null) {
        var studentName by remember { mutableStateOf("") }
        var rollNo by remember { mutableStateOf("") }
        var course by remember { mutableStateOf("2nd Yr B.Tech CSE") }

        AlertDialog(
            onDismissRequest = { bedToAllocate = null },
            title = { Text("Allocate Bed ${targetBed.bedId}") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(
                        value = studentName,
                        onValueChange = { studentName = it },
                        label = { Text("Student Full Name") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = rollNo,
                        onValueChange = { rollNo = it },
                        label = { Text("Roll Number (e.g. 24CS095)") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = course,
                        onValueChange = { course = it },
                        label = { Text("Program & Year") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                Button(onClick = {
                    onAllocateBed(targetBed, studentName, rollNo, course)
                    bedToAllocate = null
                }) {
                    Text("Confirm Allocation")
                }
            },
            dismissButton = {
                TextButton(onClick = { bedToAllocate = null }) {
                    Text("Cancel")
                }
            }
        )
    }
}

@Composable
private fun DetailedBedCell(bed: BedEntity, modifier: Modifier = Modifier) {
    val visual = bedStatusVisuals(bed.status)
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(8.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Row(
            modifier = Modifier.padding(10.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Bed ${bed.bedId}",
                    style = MonoSmTextStyle,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = bed.occupantName ?: visual.label,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1
                )
            }
            Icon(
                imageVector = visual.icon,
                contentDescription = visual.label,
                tint = visual.fg,
                modifier = Modifier.size(18.dp)
            )
        }
    }
}

@Composable
private fun CompactBedCell(bed: BedEntity, modifier: Modifier = Modifier) {
    val visual = bedStatusVisuals(bed.status)
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(8.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier.padding(10.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = bed.bedId,
                    style = MonoSmTextStyle,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Icon(
                    imageVector = visual.icon,
                    contentDescription = visual.label,
                    tint = visual.fg,
                    modifier = Modifier.size(14.dp)
                )
            }
            Text(
                text = visual.label,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1
            )
        }
    }
}

private data class BedVisualSpec(
    val label: String,
    val icon: ImageVector,
    val bg: Color,
    val fg: Color,
    val border: Color
)

private fun bedStatusVisuals(status: String): BedVisualSpec {
    return when (status) {
        BedStatus.AVAILABLE.name -> BedVisualSpec(
            "Available", Icons.Filled.CheckCircle, StatusSuccessBg, StatusSuccessText, StatusSuccessBorder
        )
        BedStatus.RESERVED.name -> BedVisualSpec(
            "Reserved", Icons.Filled.Bookmark, StatusInfoBg, StatusInfoText, StatusInfoBorder
        )
        BedStatus.MAINTENANCE.name -> BedVisualSpec(
            "Maint", Icons.Filled.Build, StatusWarningBg, StatusWarningText, StatusWarningBorder
        )
        BedStatus.BLOCKED.name -> BedVisualSpec(
            "Blocked", Icons.Filled.Block, StatusNeutralBg, StatusNeutralText, StatusNeutralBorder
        )
        else -> BedVisualSpec(
            "Occupied", Icons.Filled.Person, StatusErrorBg, StatusErrorText, StatusErrorBorder
        )
    }
}
