package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Event
import androidx.compose.material.icons.filled.Luggage
import androidx.compose.material.icons.filled.ReportProblem
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.local.FeeRecordEntity
import com.example.data.local.StudentRequestEntity
import com.example.data.model.UserRole
import com.example.ui.components.StatusBadgePill
import com.example.ui.theme.Brand100
import com.example.ui.theme.Brand200
import com.example.ui.theme.Brand50
import com.example.ui.theme.Brand600
import com.example.ui.theme.Brand700
import com.example.ui.theme.Brand900
import com.example.ui.theme.MonoSmTextStyle
import com.example.ui.theme.StatusInfoBg
import com.example.ui.theme.StatusInfoBorder
import com.example.ui.theme.StatusInfoText
import com.example.ui.theme.StatusSuccessBg
import com.example.ui.theme.StatusSuccessBorder
import com.example.ui.theme.StatusSuccessText
import com.example.ui.theme.StatusTealBg
import com.example.ui.theme.StatusTealBorder
import com.example.ui.theme.StatusTealText
import com.example.ui.theme.StatusWarningBg
import com.example.ui.theme.StatusWarningBorder
import com.example.ui.theme.StatusWarningText

private enum class StudentActionModal {
    LEAVE, COMPLAINT, VISITOR, ACTIVITIES
}

@Composable
fun StudentPortalDashboardScreen(
    role: UserRole,
    feeRecords: List<FeeRecordEntity>,
    studentRequests: List<StudentRequestEntity>,
    onViewReceipts: () -> Unit,
    onSubmitRequest: (type: String, title: String, detail: String, dateLabel: String) -> Unit,
    onRegisterActivity: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    var activeModal by remember { mutableStateOf<StudentActionModal?>(null) }

    val dueFee = feeRecords.firstOrNull { it.status == "DUE" }
    val paidProgress = if (dueFee == null) 1f else 0.78f
    val paidLabel = if (dueFee == null) "₹54,000 paid of ₹54,000" else "₹42,000 paid of ₹54,000"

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
            // Resident Room & Attendance Hero Card
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = Brand900,
                border = BorderStroke(1.dp, Brand700),
                shadowElevation = 2.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Top
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = if (role == UserRole.PARENT) "Ward: Arjun Verma · 24CS081" else "Arjun Verma · 24CS081",
                                style = MaterialTheme.typography.labelSmall,
                                color = Brand200
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = "Block B · Room 204",
                                style = MaterialTheme.typography.headlineMedium,
                                color = Color.White
                            )
                            Text(
                                text = "204-A · Double AC · Attached Bath",
                                style = MaterialTheme.typography.bodySmall,
                                color = Brand100
                            )
                        }
                        StatusBadgePill(
                            text = "Present Today",
                            bgColor = StatusSuccessBg,
                            textColor = StatusSuccessText,
                            borderColor = StatusSuccessBorder
                        )
                    }

                    HorizontalDivider(color = Brand700)

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Monthly Attendance",
                            style = MaterialTheme.typography.bodySmall,
                            color = Brand100
                        )
                        Text(
                            text = "94.2% (24/25 days)",
                            style = MaterialTheme.typography.titleMedium,
                            color = Color.White
                        )
                    }
                }
            }

            // Fee Dues Summary Meter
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
                        Column {
                            Text(
                                text = "Semester Fee Ledger",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = paidLabel,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        if (dueFee != null) {
                            StatusBadgePill(
                                text = "${dueFee.amountLabel} Due",
                                bgColor = StatusWarningBg,
                                textColor = StatusWarningText,
                                borderColor = StatusWarningBorder
                            )
                        } else {
                            StatusBadgePill(
                                text = "Paid in Full",
                                bgColor = StatusSuccessBg,
                                textColor = StatusSuccessText,
                                borderColor = StatusSuccessBorder
                            )
                        }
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
                                .fillMaxWidth(paidProgress)
                                .fillMaxHeight()
                                .clip(CircleShape)
                                .background(Brand600)
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = dueFee?.dateLabel ?: "Next term starts Jan 2027",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = "View Receipts",
                            style = MaterialTheme.typography.labelMedium,
                            color = Brand600,
                            modifier = Modifier
                                .clip(RoundedCornerShape(6.dp))
                                .clickable(onClick = onViewReceipts)
                                .padding(horizontal = 6.dp, vertical = 4.dp)
                                .testTag("view_receipts_button")
                        )
                    }
                }
            }

            // Self-Service Actions (2x2 Grid)
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    text = "Self-Service Actions",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )

                val openActivitiesCount = studentRequests.count { it.type == "ACTIVITY" && it.status == "OPEN" }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    StudentQuickActionTile(
                        title = "Apply Leave",
                        subtitle = "Outpass & gate",
                        icon = Icons.Filled.Luggage,
                        iconBg = Brand50,
                        iconBorder = Brand100,
                        iconTint = Brand700,
                        onClick = { activeModal = StudentActionModal.LEAVE },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("action_apply_leave")
                    )
                    StudentQuickActionTile(
                        title = "Complaint",
                        subtitle = "Raise SLA ticket",
                        icon = Icons.Filled.ReportProblem,
                        iconBg = StatusWarningBg,
                        iconBorder = StatusWarningBorder,
                        iconTint = StatusWarningText,
                        onClick = { activeModal = StudentActionModal.COMPLAINT },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("action_complaint")
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    StudentQuickActionTile(
                        title = "Visitors",
                        subtitle = "Pre-register",
                        icon = Icons.Filled.Badge,
                        iconBg = StatusInfoBg,
                        iconBorder = StatusInfoBorder,
                        iconTint = StatusInfoText,
                        onClick = { activeModal = StudentActionModal.VISITOR },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("action_visitors")
                    )
                    StudentQuickActionTile(
                        title = "Activities",
                        subtitle = "$openActivitiesCount open events",
                        icon = Icons.Filled.Event,
                        iconBg = StatusTealBg,
                        iconBorder = StatusTealBorder,
                        iconTint = StatusTealText,
                        onClick = { activeModal = StudentActionModal.ACTIVITIES },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("action_activities")
                    )
                }
            }

            // Today's Mess Menu
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                shadowElevation = 1.dp,
                modifier = Modifier.fillMaxWidth()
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
                        Text(
                            text = "Today's Mess Menu",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        StatusBadgePill(
                            text = "Monday",
                            bgColor = Brand50,
                            textColor = Brand700,
                            borderColor = Brand100
                        )
                    }

                    MessMenuRow("Breakfast", "Idli, Sambar, Coconut Chutney, Tea/Coffee", showDivider = true)
                    MessMenuRow("Lunch", "Steamed Rice, Dal Tadka, Paneer Butter Masala, Curd", showDivider = true)
                    MessMenuRow("Snacks", "Samosa, Mint Chutney, Masala Chai", showDivider = true)
                    MessMenuRow("Dinner", "Chapati, Veg Pulao, Mixed Veg Curry, Gulab Jamun", showDivider = false)
                }
            }

            // Active Requests & Passes Summary
            val myPassesAndTickets = studentRequests.filter { it.type != "ACTIVITY" || it.status == "REGISTERED" }
            if (myPassesAndTickets.isNotEmpty()) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    shadowElevation = 1.dp,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = "Active Passes & Requests",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        myPassesAndTickets.take(4).forEach { req ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = req.title,
                                        style = MaterialTheme.typography.labelLarge,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = "${req.dateLabel} · ${req.detail}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                StatusBadgePill(
                                    text = req.status,
                                    bgColor = if (req.status == "APPROVED" || req.status == "REGISTERED") StatusSuccessBg else StatusWarningBg,
                                    textColor = if (req.status == "APPROVED" || req.status == "REGISTERED") StatusSuccessText else StatusWarningText,
                                    borderColor = if (req.status == "APPROVED" || req.status == "REGISTERED") StatusSuccessBorder else StatusWarningBorder
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    when (activeModal) {
        StudentActionModal.LEAVE -> {
            var reason by remember { mutableStateOf("") }
            var dates by remember { mutableStateOf("19 Dec – 21 Dec 2026") }
            AlertDialog(
                onDismissRequest = { activeModal = null },
                title = { Text("Apply Outpass / Leave") },
                text = {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        OutlinedTextField(
                            value = reason,
                            onValueChange = { reason = it },
                            label = { Text("Destination & Reason") },
                            modifier = Modifier.fillMaxWidth()
                        )
                        OutlinedTextField(
                            value = dates,
                            onValueChange = { dates = it },
                            label = { Text("Outpass Dates") },
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                },
                confirmButton = {
                    Button(onClick = {
                        onSubmitRequest("LEAVE", reason.ifBlank { "Home Leave Outpass" }, "Gate verification pending", dates)
                        activeModal = null
                    }) {
                        Text("Submit Request")
                    }
                },
                dismissButton = {
                    TextButton(onClick = { activeModal = null }) { Text("Cancel") }
                }
            )
        }

        StudentActionModal.COMPLAINT -> {
            var issue by remember { mutableStateOf("") }
            var location by remember { mutableStateOf("Room 204-A · Block B") }
            AlertDialog(
                onDismissRequest = { activeModal = null },
                title = { Text("Raise SLA Complaint Ticket") },
                text = {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        OutlinedTextField(
                            value = issue,
                            onValueChange = { issue = it },
                            label = { Text("Issue Title (e.g. AC Cooling)") },
                            modifier = Modifier.fillMaxWidth()
                        )
                        OutlinedTextField(
                            value = location,
                            onValueChange = { location = it },
                            label = { Text("Room / Area") },
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                },
                confirmButton = {
                    Button(onClick = {
                        onSubmitRequest("COMPLAINT", issue.ifBlank { "Room Maintenance Ticket" }, "$location · 24h SLA", "Logged 14 Dec")
                        activeModal = null
                    }) {
                        Text("Raise Ticket")
                    }
                },
                dismissButton = {
                    TextButton(onClick = { activeModal = null }) { Text("Cancel") }
                }
            )
        }

        StudentActionModal.VISITOR -> {
            var visitorName by remember { mutableStateOf("") }
            var relation by remember { mutableStateOf("Parent / Guardian") }
            AlertDialog(
                onDismissRequest = { activeModal = null },
                title = { Text("Pre-Register Campus Visitor") },
                text = {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        OutlinedTextField(
                            value = visitorName,
                            onValueChange = { visitorName = it },
                            label = { Text("Visitor Full Name") },
                            modifier = Modifier.fillMaxWidth()
                        )
                        OutlinedTextField(
                            value = relation,
                            onValueChange = { relation = it },
                            label = { Text("Relationship & Purpose") },
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                },
                confirmButton = {
                    Button(onClick = {
                        onSubmitRequest("VISITOR", visitorName.ifBlank { "Guest Visitor Pass" }, relation, "15 Dec · 10:00 AM")
                        activeModal = null
                    }) {
                        Text("Generate Gate Pass")
                    }
                },
                dismissButton = {
                    TextButton(onClick = { activeModal = null }) { Text("Cancel") }
                }
            )
        }

        StudentActionModal.ACTIVITIES -> {
            val events = studentRequests.filter { it.type == "ACTIVITY" }
            AlertDialog(
                onDismissRequest = { activeModal = null },
                title = { Text("Campus Hostel Activities") },
                text = {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        events.forEach { ev ->
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = MaterialTheme.colorScheme.surfaceContainerLow,
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.padding(10.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(ev.title, style = MaterialTheme.typography.labelLarge)
                                        Text("${ev.dateLabel} · ${ev.detail}", style = MaterialTheme.typography.bodySmall)
                                    }
                                    if (ev.status == "REGISTERED") {
                                        StatusBadgePill("Joined", StatusSuccessBg, StatusSuccessText, StatusSuccessBorder)
                                    } else {
                                        TextButton(onClick = { onRegisterActivity(ev.id) }) {
                                            Text("Join", color = Brand600)
                                        }
                                    }
                                }
                            }
                        }
                    }
                },
                confirmButton = {
                    TextButton(onClick = { activeModal = null }) { Text("Done") }
                }
            )
        }

        null -> Unit
    }
}

@Composable
fun StudentAttendanceScreen(modifier: Modifier = Modifier) {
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
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = Brand900,
                border = BorderStroke(1.dp, Brand700),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text("December 2026 Roll Call", style = MaterialTheme.typography.labelSmall, color = Brand200)
                        Text("94.2% Present", style = MaterialTheme.typography.headlineMedium, color = Color.White)
                        Text("24 Present · 1 Approved Leave · 0 Absent", style = MaterialTheme.typography.bodySmall, color = Brand100)
                    }
                    StatusBadgePill("Good Standing", StatusSuccessBg, StatusSuccessText, StatusSuccessBorder)
                }
            }

            val logEntries = listOf(
                Triple("Mon, 14 Dec", "Morning & Evening · Marked 07:35 AM", "Present"),
                Triple("Sun, 13 Dec", "Morning & Evening · Marked 08:10 AM", "Present"),
                Triple("Sat, 12 Dec", "Weekend Outpass · Gate Verified", "On Leave"),
                Triple("Fri, 11 Dec", "Morning & Evening · Marked 07:32 AM", "Present"),
                Triple("Thu, 10 Dec", "Morning & Evening · Marked 07:30 AM", "Present")
            )

            logEntries.forEach { (date, detail, status) ->
                val isLeave = status == "On Leave"
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(date, style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.onSurface)
                            Text(detail, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        StatusBadgePill(
                            text = status,
                            bgColor = if (isLeave) StatusInfoBg else StatusSuccessBg,
                            textColor = if (isLeave) StatusInfoText else StatusSuccessText,
                            borderColor = if (isLeave) StatusInfoBorder else StatusSuccessBorder
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun StudentFeesScreen(
    feeRecords: List<FeeRecordEntity>,
    onPayDueFee: (String) -> Unit,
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
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Text(
                text = "Hostel Fee Ledger & Receipts",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onSurface
            )

            feeRecords.forEach { fee ->
                val isDue = fee.status == "DUE"
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    shadowElevation = 1.dp,
                    modifier = Modifier.fillMaxWidth()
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
                                Text(fee.title, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onSurface)
                                Text(fee.receiptCode, style = MonoSmTextStyle, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                            StatusBadgePill(
                                text = if (isDue) "Due" else "Paid",
                                bgColor = if (isDue) StatusWarningBg else StatusSuccessBg,
                                textColor = if (isDue) StatusWarningText else StatusSuccessText,
                                borderColor = if (isDue) StatusWarningBorder else StatusSuccessBorder
                            )
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(fee.amountLabel, style = MaterialTheme.typography.headlineMedium, color = MaterialTheme.colorScheme.onSurface)
                            Text(fee.dateLabel, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }

                        if (isDue) {
                            Button(
                                onClick = { onPayDueFee(fee.id) },
                                shape = RoundedCornerShape(8.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = Brand600, contentColor = Color.White),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .heightIn(min = 48.dp)
                                    .testTag("pay_fee_${fee.id}")
                            ) {
                                Icon(Icons.Filled.CheckCircle, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.size(6.dp))
                                Text("Pay ${fee.amountLabel} Now", style = MaterialTheme.typography.labelLarge)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun StudentQuickActionTile(
    title: String,
    subtitle: String,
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
            .heightIn(min = 68.dp)
            .clip(RoundedCornerShape(12.dp))
            .clickable(onClick = onClick)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(iconBg)
                    .border(1.dp, iconBorder, RoundedCornerShape(8.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = iconTint,
                    modifier = Modifier.size(18.dp)
                )
            }
            Column {
                Text(
                    text = title,
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1
                )
            }
        }
    }
}

@Composable
private fun MessMenuRow(
    meal: String,
    menu: String,
    showDivider: Boolean
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top
        ) {
            Text(
                text = meal,
                style = MaterialTheme.typography.labelMedium,
                color = Brand700
            )
            Spacer(modifier = Modifier.size(12.dp))
            Text(
                text = menu,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.End,
                modifier = Modifier.weight(1f)
            )
        }
        if (showDivider) {
            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
        }
    }
}
