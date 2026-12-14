package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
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
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.Bed
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.FactCheck
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.Insights
import androidx.compose.material.icons.filled.Payments
import androidx.compose.material.icons.filled.PersonOff
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.data.model.ExceptionCategory
import com.example.ui.components.StatusBadgePill
import com.example.ui.theme.Brand100
import com.example.ui.theme.Brand50
import com.example.ui.theme.Brand600
import com.example.ui.theme.StatusErrorBg
import com.example.ui.theme.StatusErrorBorder
import com.example.ui.theme.StatusErrorText
import com.example.ui.theme.StatusOrangeBg
import com.example.ui.theme.StatusOrangeBorder
import com.example.ui.theme.StatusOrangeText
import com.example.ui.theme.StatusSuccessBg
import com.example.ui.theme.StatusSuccessBorder
import com.example.ui.theme.StatusSuccessText
import com.example.ui.theme.StatusWarningBg
import com.example.ui.theme.StatusWarningBorder
import com.example.ui.theme.StatusWarningText
import com.example.ui.viewmodel.BedInventoryTotals
import com.example.ui.viewmodel.ExceptionSummaryCounts

@Composable
fun WardenCommandCenterScreen(
    bedTotals: BedInventoryTotals,
    exceptionCounts: ExceptionSummaryCounts,
    onRefreshAlerts: () -> Unit,
    onOpenActionCenter: (ExceptionCategory?) -> Unit,
    onOpenRollCall: () -> Unit,
    onOpenBedMap: () -> Unit,
    modifier: Modifier = Modifier
) {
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
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Context & Scope Bar
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Mon, 14 Dec 2026",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = "All Hostels (4)",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }

                Button(
                    onClick = onRefreshAlerts,
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.surface,
                        contentColor = MaterialTheme.colorScheme.primary
                    ),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    contentPadding = PaddingValues(horizontal = 14.dp, vertical = 10.dp),
                    modifier = Modifier
                        .heightIn(min = 48.dp)
                        .testTag("refresh_alerts_button")
                ) {
                    Icon(
                        imageVector = Icons.Filled.Refresh,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.size(6.dp))
                    Text(
                        text = "Refresh Alerts",
                        style = MaterialTheme.typography.labelMedium
                    )
                }
            }

            // Exceptions Requiring Action (6 Clickable Tiles)
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Exceptions Requiring Action",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "Action Center",
                        style = MaterialTheme.typography.labelMedium,
                        color = Brand600,
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .clickable { onOpenActionCenter(null) }
                            .padding(horizontal = 6.dp, vertical = 4.dp)
                            .testTag("action_center_link")
                    )
                }

                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        ExceptionTile(
                            count = exceptionCounts.slaBreached.toString(),
                            label = "SLA Breached",
                            icon = Icons.Filled.Warning,
                            badgeBg = StatusErrorBg,
                            badgeBorder = StatusErrorBorder,
                            accentColor = StatusErrorText,
                            onClick = { onOpenActionCenter(ExceptionCategory.SLA_BREACHED) },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("exception_tile_sla")
                        )
                        ExceptionTile(
                            count = exceptionCounts.overdueReturns.toString(),
                            label = "Overdue Returns",
                            icon = Icons.Filled.Schedule,
                            badgeBg = StatusErrorBg,
                            badgeBorder = StatusErrorBorder,
                            accentColor = StatusErrorText,
                            onClick = { onOpenActionCenter(ExceptionCategory.OVERDUE_RETURNS) },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("exception_tile_overdue")
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        ExceptionTile(
                            count = exceptionCounts.absentToday.toString(),
                            label = "Absent Today",
                            icon = Icons.Filled.PersonOff,
                            badgeBg = StatusOrangeBg,
                            badgeBorder = StatusOrangeBorder,
                            accentColor = StatusOrangeText,
                            onClick = onOpenRollCall,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("exception_tile_absent")
                        )
                        ExceptionTile(
                            count = exceptionCounts.overdueFees.toString(),
                            label = "Overdue Fees",
                            icon = Icons.Filled.Payments,
                            badgeBg = StatusOrangeBg,
                            badgeBorder = StatusOrangeBorder,
                            accentColor = StatusOrangeText,
                            onClick = { onOpenActionCenter(ExceptionCategory.OVERDUE_FEES) },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("exception_tile_fees")
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        ExceptionTile(
                            count = exceptionCounts.notMarked.toString(),
                            label = "Not Marked",
                            icon = Icons.Filled.FactCheck,
                            badgeBg = StatusWarningBg,
                            badgeBorder = StatusWarningBorder,
                            accentColor = StatusWarningText,
                            onClick = onOpenRollCall,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("exception_tile_not_marked")
                        )
                        ExceptionTile(
                            count = exceptionCounts.maintAged.toString(),
                            label = "Maint > 3 Days",
                            icon = Icons.Filled.Build,
                            badgeBg = StatusWarningBg,
                            badgeBorder = StatusWarningBorder,
                            accentColor = StatusWarningText,
                            onClick = { onOpenActionCenter(ExceptionCategory.MAINT_AGED) },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("exception_tile_maint")
                        )
                    }
                }
            }

            // Core Operational KPIs (2x2 Grid)
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "Core Operational KPIs",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    KpiCard(
                        title = "Residents",
                        value = formatNumber(bedTotals.occupied),
                        subtext = "+12 this week",
                        subtextColor = StatusSuccessText,
                        icon = Icons.Filled.Groups,
                        iconBg = Brand50,
                        iconBorder = Brand100,
                        iconTint = Brand600,
                        onClick = onOpenRollCall,
                        modifier = Modifier.weight(1f)
                    )
                    KpiCard(
                        title = "Occupancy",
                        value = bedTotals.occupancyPercent,
                        subtext = "${formatNumber(bedTotals.totalBeds)} total beds",
                        subtextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                        icon = Icons.Filled.Bed,
                        iconBg = Brand50,
                        iconBorder = Brand100,
                        iconTint = Brand600,
                        onClick = onOpenBedMap,
                        modifier = Modifier.weight(1f)
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    KpiCard(
                        title = "Available Beds",
                        value = bedTotals.available.toString(),
                        subtext = "Across 4 blocks",
                        subtextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                        icon = Icons.Filled.CheckCircle,
                        iconBg = StatusSuccessBg,
                        iconBorder = StatusSuccessBorder,
                        iconTint = StatusSuccessText,
                        onClick = onOpenBedMap,
                        modifier = Modifier.weight(1f)
                    )
                    KpiCard(
                        title = "Fee Collection",
                        value = "86.5%",
                        subtext = "₹68.4L collected",
                        subtextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                        icon = Icons.Filled.AccountBalanceWallet,
                        iconBg = Brand50,
                        iconBorder = Brand100,
                        iconTint = Brand600,
                        onClick = { onOpenActionCenter(ExceptionCategory.OVERDUE_FEES) },
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            // Hostel Health Scores
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(
                    text = "Hostel Health Scores",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )

                HealthScoreCard(
                    title = "Block A — Boys Hostel",
                    subtitle = "382 / 400 occupied · 18 free",
                    score = 94,
                    badgeBg = StatusSuccessBg,
                    badgeText = StatusSuccessText,
                    badgeBorder = StatusSuccessBorder,
                    onClick = onOpenBedMap
                )

                HealthScoreCard(
                    title = "Block B — Girls Hostel",
                    subtitle = "410 / 450 occupied · 40 free",
                    score = 78,
                    badgeBg = StatusWarningBg,
                    badgeText = StatusWarningText,
                    badgeBorder = StatusWarningBorder,
                    onClick = onOpenBedMap
                )
            }

            // Today at a Glance
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                shadowElevation = 1.dp,
                modifier = Modifier.fillMaxWidth()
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
                        Text(
                            text = "Today at a Glance",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(Brand50)
                                .border(1.dp, Brand100, RoundedCornerShape(8.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Insights,
                                contentDescription = null,
                                tint = Brand600,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        GlanceStatBox("1,342", "Present", Modifier.weight(1f))
                        GlanceStatBox("62", "On Leave", Modifier.weight(1f))
                        GlanceStatBox("18", "Visitors In", Modifier.weight(1f))
                    }
                }
            }
        }
    }
}

@Composable
private fun ExceptionTile(
    count: String,
    label: String,
    icon: ImageVector,
    badgeBg: Color,
    badgeBorder: Color,
    accentColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        shadowElevation = 1.dp,
        modifier = modifier
            .heightIn(min = 72.dp)
            .clip(RoundedCornerShape(12.dp))
            .clickable(onClick = onClick)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = count,
                    style = MaterialTheme.typography.headlineMedium,
                    color = accentColor
                )
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(badgeBg)
                    .border(1.dp, badgeBorder, RoundedCornerShape(8.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = label,
                    tint = accentColor,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
    }
}

@Composable
private fun KpiCard(
    title: String,
    value: String,
    subtext: String,
    subtextColor: Color,
    icon: ImageVector,
    iconBg: Color,
    iconBorder: Color,
    iconTint: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        shadowElevation = 1.dp,
        modifier = modifier
            .heightIn(min = 108.dp)
            .clip(RoundedCornerShape(12.dp))
            .clickable(onClick = onClick)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Box(
                    modifier = Modifier
                        .size(34.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(iconBg)
                        .border(1.dp, iconBorder, RoundedCornerShape(8.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = iconTint,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = subtext,
                style = MaterialTheme.typography.bodySmall,
                color = subtextColor
            )
        }
    }
}

@Composable
private fun HealthScoreCard(
    title: String,
    subtitle: String,
    score: Int,
    badgeBg: Color,
    badgeText: Color,
    badgeBorder: Color,
    onClick: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        shadowElevation = 1.dp,
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .clickable(onClick = onClick)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = subtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                StatusBadgePill(
                    text = "$score / 100",
                    bgColor = badgeBg,
                    textColor = badgeText,
                    borderColor = badgeBorder
                )
            }
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.surfaceContainer)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(score / 100f)
                        .fillMaxHeight()
                        .clip(CircleShape)
                        .background(badgeText)
                )
            }
        }
    }
}

@Composable
private fun GlanceStatBox(
    value: String,
    label: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(8.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = label,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

private fun formatNumber(value: Int): String = String.format("%,d", value)
