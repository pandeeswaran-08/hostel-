package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.data.local.RollCallStudentEntity
import com.example.data.model.AttendanceCode
import com.example.ui.components.StatusBadgePill
import com.example.ui.theme.Brand600
import com.example.ui.theme.LightError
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

@Composable
fun AttendanceRollCallScreen(
    students: List<RollCallStudentEntity>,
    selectedSession: String,
    onSelectSession: (String) -> Unit,
    onUpdateStatus: (RollCallStudentEntity, AttendanceCode) -> Unit,
    onUpdateRemark: (RollCallStudentEntity, String) -> Unit,
    onMarkAllPresent: () -> Unit,
    onSaveRollCall: (List<RollCallStudentEntity>) -> Unit,
    modifier: Modifier = Modifier
) {
    val sessionStudents = remember(students, selectedSession) {
        students.filter { it.session == selectedSession }
    }
    val absentCount = remember(sessionStudents) {
        sessionStudents.count { it.statusCode == AttendanceCode.ABSENT.code }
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
            // Session & Hostel Filter Card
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
                                text = "Block A · Floor 1",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = "Mon, 14 Dec 2026",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }

                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = MaterialTheme.colorScheme.surfaceContainer
                        ) {
                            Row(
                                modifier = Modifier.padding(4.dp),
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                listOf("Morning", "Evening").forEach { session ->
                                    val active = selectedSession == session
                                    Box(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(6.dp))
                                            .background(if (active) Brand600 else Color.Transparent)
                                            .clickable { onSelectSession(session) }
                                            .padding(horizontal = 12.dp, vertical = 7.dp)
                                            .testTag("session_tab_$session")
                                    ) {
                                        Text(
                                            text = session,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = if (active) Color.White else MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }
                        }
                    }

                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "${sessionStudents.size} residents · $absentCount absent",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )

                        Button(
                            onClick = onMarkAllPresent,
                            shape = RoundedCornerShape(8.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.primary,
                                contentColor = MaterialTheme.colorScheme.onPrimary
                            ),
                            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 10.dp),
                            modifier = Modifier
                                .heightIn(min = 48.dp)
                                .testTag("mark_all_present_button")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.CheckCircle,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.size(6.dp))
                            Text(
                                text = "Mark All Present",
                                style = MaterialTheme.typography.labelMedium
                            )
                        }
                    }
                }
            }

            // Resident Roll Call Cards
            sessionStudents.forEach { student ->
                val currentCode = AttendanceCode.entries.firstOrNull { it.code == student.statusCode }
                    ?: AttendanceCode.PRESENT
                val badgeColors = attendanceBadgeColors(currentCode)

                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    shadowElevation = 1.dp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("roll_call_card_${student.id}")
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
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = student.name,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Text(
                                        text = student.bedCode,
                                        style = MonoSmTextStyle,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    Text(
                                        text = "· ${student.academicDept}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                            StatusBadgePill(
                                text = currentCode.fullLabel,
                                bgColor = badgeColors.first,
                                textColor = badgeColors.second,
                                borderColor = badgeColors.third
                            )
                        }

                        // 7-Option Segmented Toggle
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            AttendanceCode.entries.forEach { code ->
                                val isSelected = code == currentCode
                                val activeBg = when {
                                    !isSelected -> MaterialTheme.colorScheme.surfaceContainer
                                    code == AttendanceCode.PRESENT -> StatusSuccessText
                                    code == AttendanceCode.ABSENT -> LightError
                                    code == AttendanceCode.ON_LEAVE -> StatusInfoText
                                    code == AttendanceCode.LATE || code == AttendanceCode.MEDICAL_LEAVE -> StatusWarningText
                                    else -> Brand600
                                }
                                val activeFg = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurfaceVariant

                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(42.dp)
                                        .clip(RoundedCornerShape(8.dp))
                                        .background(activeBg)
                                        .clickable { onUpdateStatus(student, code) }
                                        .testTag("toggle_${student.id}_${code.code}"),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = code.code,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = activeFg
                                    )
                                }
                            }
                        }

                        // Mandatory Absence Remark when Absent
                        AnimatedVisibility(visible = currentCode == AttendanceCode.ABSENT) {
                            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(
                                    text = "Mandatory Absence Remark (min 3 chars)",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = StatusErrorText
                                )
                                OutlinedTextField(
                                    value = student.remark,
                                    onValueChange = { onUpdateRemark(student, it) },
                                    placeholder = { Text("Enter reason & parent notification note") },
                                    singleLine = true,
                                    isError = student.remark.trim().length < 3,
                                    shape = RoundedCornerShape(12.dp),
                                    colors = OutlinedTextFieldDefaults.colors(
                                        focusedContainerColor = MaterialTheme.colorScheme.surface,
                                        unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                                        focusedBorderColor = Brand600,
                                        unfocusedBorderColor = StatusErrorBorder,
                                        errorBorderColor = LightError
                                    ),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("absence_remark_${student.id}")
                                )
                            }
                        }
                    }
                }
            }

            // Save Roll Call Primary CTA
            Button(
                onClick = { onSaveRollCall(sessionStudents) },
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .testTag("save_roll_call_button")
            ) {
                Text(
                    text = "Save Roll Call (${sessionStudents.size}/${sessionStudents.size})",
                    style = MaterialTheme.typography.labelLarge
                )
            }
        }
    }
}

private fun attendanceBadgeColors(code: AttendanceCode): Triple<Color, Color, Color> {
    return when (code) {
        AttendanceCode.PRESENT -> Triple(StatusSuccessBg, StatusSuccessText, StatusSuccessBorder)
        AttendanceCode.ABSENT -> Triple(StatusErrorBg, StatusErrorText, StatusErrorBorder)
        AttendanceCode.ON_LEAVE -> Triple(StatusInfoBg, StatusInfoText, StatusInfoBorder)
        AttendanceCode.LATE, AttendanceCode.MEDICAL_LEAVE -> Triple(StatusWarningBg, StatusWarningText, StatusWarningBorder)
        AttendanceCode.ON_DUTY, AttendanceCode.OUTPASS -> Triple(StatusNeutralBg, StatusNeutralText, StatusNeutralBorder)
    }
}
