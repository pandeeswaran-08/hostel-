package com.example.ui.components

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
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Apartment
import androidx.compose.material.icons.filled.Bed
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.FactCheck
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Luggage
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Payments
import androidx.compose.material.icons.filled.ReportProblem
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.outlined.AccountBalanceWallet
import androidx.compose.material.icons.outlined.AccountCircle
import androidx.compose.material.icons.outlined.Bed
import androidx.compose.material.icons.outlined.Bolt
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.Dashboard
import androidx.compose.material.icons.outlined.FactCheck
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Luggage
import androidx.compose.material.icons.outlined.Payments
import androidx.compose.material.icons.outlined.ReportProblem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.local.OperationalExceptionEntity
import com.example.data.model.UserRole
import com.example.ui.theme.Brand100
import com.example.ui.theme.Brand200
import com.example.ui.theme.Brand50
import com.example.ui.theme.Brand500
import com.example.ui.theme.Brand600
import com.example.ui.theme.Brand700
import com.example.ui.theme.Brand900
import com.example.ui.theme.Brand950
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

object AppRoutes {
    const val SIGN_IN = "sign_in"
    const val WARDEN_COMMAND = "warden_command"
    const val LIVE_BED_MAP = "live_bed_map"
    const val ATTENDANCE_ROLL_CALL = "attendance_roll_call"
    const val STUDENT_DASHBOARD = "student_dashboard"
    const val STUDENT_ATTENDANCE = "student_attendance"
    const val STUDENT_FEES = "student_fees"
    const val PROFILE = "profile"
}

@Composable
fun HostelTopAppBar(
    title: String,
    unreadCount: Int,
    onMenuClick: () -> Unit,
    onNotificationsClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        color = Brand900,
        contentColor = Color.White,
        shadowElevation = 2.dp,
        modifier = modifier.fillMaxWidth()
    ) {
        Column {
            Spacer(modifier = Modifier.windowInsetsPadding(WindowInsets.statusBars))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .padding(horizontal = 16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(Brand700.copy(alpha = 0.65f))
                            .border(1.dp, Brand500.copy(alpha = 0.6f), RoundedCornerShape(10.dp))
                            .clickable(onClick = onMenuClick)
                            .testTag("open_sidebar_button"),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Menu,
                            contentDescription = "Open navigation sidebar",
                            tint = Brand100,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleMedium,
                        color = Color.White,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                Box(modifier = Modifier.size(48.dp), contentAlignment = Alignment.Center) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(Brand700.copy(alpha = 0.65f))
                            .border(1.dp, Brand500.copy(alpha = 0.6f), CircleShape)
                            .clickable(onClick = onNotificationsClick)
                            .testTag("notifications_button"),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Notifications,
                            contentDescription = "$unreadCount unread notifications",
                            tint = Brand100,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    if (unreadCount > 0) {
                        Box(
                            modifier = Modifier
                                .align(Alignment.TopEnd)
                                .offset(x = (-1).dp, y = 1.dp)
                                .size(20.dp)
                                .clip(CircleShape)
                                .background(Brand100)
                                .border(1.dp, Brand900, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = unreadCount.toString(),
                                style = MaterialTheme.typography.labelSmall,
                                color = Brand950
                            )
                        }
                    }
                }
            }
            HorizontalDivider(thickness = 1.dp, color = Brand700)
        }
    }
}

data class BottomNavItem(
    val route: String,
    val label: String,
    val activeIcon: ImageVector,
    val inactiveIcon: ImageVector
)

@Composable
fun FloatingCapsuleBottomNav(
    currentRoute: String,
    isStudentPortal: Boolean,
    onNavigate: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val items = if (isStudentPortal) {
        listOf(
            BottomNavItem(AppRoutes.STUDENT_DASHBOARD, "Home", Icons.Filled.Home, Icons.Outlined.Home),
            BottomNavItem(AppRoutes.STUDENT_ATTENDANCE, "Attendance", Icons.Filled.CalendarMonth, Icons.Outlined.CalendarMonth),
            BottomNavItem(AppRoutes.STUDENT_FEES, "Fees", Icons.Filled.Payments, Icons.Outlined.Payments),
            BottomNavItem(AppRoutes.PROFILE, "Profile", Icons.Filled.AccountCircle, Icons.Outlined.AccountCircle)
        )
    } else {
        listOf(
            BottomNavItem(AppRoutes.WARDEN_COMMAND, "Command", Icons.Filled.Dashboard, Icons.Outlined.Dashboard),
            BottomNavItem(AppRoutes.LIVE_BED_MAP, "Bed Map", Icons.Filled.Bed, Icons.Outlined.Bed),
            BottomNavItem(AppRoutes.ATTENDANCE_ROLL_CALL, "Roll Call", Icons.Filled.FactCheck, Icons.Outlined.FactCheck),
            BottomNavItem(AppRoutes.PROFILE, "Profile", Icons.Filled.AccountCircle, Icons.Outlined.AccountCircle)
        )
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        contentAlignment = Alignment.Center
    ) {
        Surface(
            modifier = Modifier
                .widthIn(max = 448.dp)
                .fillMaxWidth()
                .height(64.dp),
            shape = CircleShape,
            color = MaterialTheme.colorScheme.surface,
            shadowElevation = 8.dp,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                items.forEach { item ->
                    val selected = currentRoute == item.route
                    val pillBg = if (selected) Brand600 else Color.Transparent
                    val contentColor = if (selected) Color.White else MaterialTheme.colorScheme.onSurfaceVariant

                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .height(50.dp)
                            .clip(CircleShape)
                            .background(pillBg)
                            .clickable { onNavigate(item.route) }
                            .testTag("bottom_nav_${item.route}"),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            imageVector = if (selected) item.activeIcon else item.inactiveIcon,
                            contentDescription = item.label,
                            tint = contentColor,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = item.label,
                            style = MaterialTheme.typography.labelSmall,
                            color = contentColor,
                            maxLines = 1
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun HostelDrawerContent(
    currentRoute: String,
    role: UserRole,
    onNavigate: (String) -> Unit,
    onOpenActionCenter: () -> Unit,
    onClose: () -> Unit
) {
    ModalDrawerSheet(
        drawerContainerColor = Brand900,
        drawerContentColor = Color.White,
        modifier = Modifier.width(288.dp)
    ) {
        Column(modifier = Modifier.fillMaxHeight()) {
            Spacer(modifier = Modifier.windowInsetsPadding(WindowInsets.statusBars))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .padding(horizontal = 16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(Brand700)
                            .border(1.dp, Brand500.copy(alpha = 0.6f), RoundedCornerShape(10.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = if (role.isStudentPortal) Icons.Filled.School else Icons.Filled.Apartment,
                            contentDescription = null,
                            tint = Brand100,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                    Text(
                        text = if (role.isStudentPortal) "My Hostel" else "Hostel ERP Ops",
                        style = MaterialTheme.typography.titleMedium,
                        color = Color.White
                    )
                }

                IconButton(onClick = onClose) {
                    Icon(
                        imageVector = Icons.Filled.Close,
                        contentDescription = "Close navigation sidebar",
                        tint = Brand100
                    )
                }
            }
            HorizontalDivider(color = Brand700)

            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 12.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                if (role.isStudentPortal) {
                    Text(
                        text = "My Hostel",
                        style = MaterialTheme.typography.labelSmall,
                        color = Brand200,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                    )
                    DrawerNavItem(
                        label = "Dashboard",
                        icon = Icons.Outlined.Home,
                        selected = currentRoute == AppRoutes.STUDENT_DASHBOARD,
                        onClick = { onNavigate(AppRoutes.STUDENT_DASHBOARD); onClose() }
                    )
                    DrawerNavItem(
                        label = "My Attendance",
                        icon = Icons.Outlined.CalendarMonth,
                        selected = currentRoute == AppRoutes.STUDENT_ATTENDANCE,
                        onClick = { onNavigate(AppRoutes.STUDENT_ATTENDANCE); onClose() }
                    )
                    DrawerNavItem(
                        label = "My Fees",
                        icon = Icons.Outlined.Payments,
                        selected = currentRoute == AppRoutes.STUDENT_FEES,
                        onClick = { onNavigate(AppRoutes.STUDENT_FEES); onClose() }
                    )
                    DrawerNavItem(
                        label = "Profile & Settings",
                        icon = Icons.Outlined.AccountCircle,
                        selected = currentRoute == AppRoutes.PROFILE,
                        onClick = { onNavigate(AppRoutes.PROFILE); onClose() }
                    )
                } else {
                    Text(
                        text = "Overview",
                        style = MaterialTheme.typography.labelSmall,
                        color = Brand200,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                    )
                    DrawerNavItem(
                        label = "Command Center",
                        icon = Icons.Outlined.Dashboard,
                        selected = currentRoute == AppRoutes.WARDEN_COMMAND,
                        onClick = { onNavigate(AppRoutes.WARDEN_COMMAND); onClose() }
                    )
                    DrawerNavItem(
                        label = "Action Center",
                        icon = Icons.Outlined.Bolt,
                        selected = false,
                        onClick = { onClose(); onOpenActionCenter() }
                    )

                    Text(
                        text = "Hostel & Operations",
                        style = MaterialTheme.typography.labelSmall,
                        color = Brand200,
                        modifier = Modifier.padding(start = 12.dp, end = 12.dp, top = 12.dp, bottom = 4.dp)
                    )
                    DrawerNavItem(
                        label = "Live Bed Map",
                        icon = Icons.Outlined.Bed,
                        selected = currentRoute == AppRoutes.LIVE_BED_MAP,
                        onClick = { onNavigate(AppRoutes.LIVE_BED_MAP); onClose() }
                    )
                    DrawerNavItem(
                        label = "Attendance Roll Call",
                        icon = Icons.Outlined.FactCheck,
                        selected = currentRoute == AppRoutes.ATTENDANCE_ROLL_CALL,
                        onClick = { onNavigate(AppRoutes.ATTENDANCE_ROLL_CALL); onClose() }
                    )
                    DrawerNavItem(
                        label = "Leave & Gate",
                        icon = Icons.Outlined.Luggage,
                        selected = false,
                        onClick = { onClose(); onOpenActionCenter() }
                    )
                    DrawerNavItem(
                        label = "Complaints SLA",
                        icon = Icons.Outlined.ReportProblem,
                        selected = false,
                        onClick = { onClose(); onOpenActionCenter() }
                    )
                    DrawerNavItem(
                        label = "Fees & Mess",
                        icon = Icons.Outlined.AccountBalanceWallet,
                        selected = false,
                        onClick = { onClose(); onOpenActionCenter() }
                    )
                }
            }

            Surface(
                color = Brand700.copy(alpha = 0.6f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .navigationBarsPadding()
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .background(Brand100),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = role.initials,
                            style = MaterialTheme.typography.labelLarge,
                            color = Brand950
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = role.fullName,
                            style = MaterialTheme.typography.labelLarge,
                            color = Color.White,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Text(
                            text = role.badgeTitle,
                            style = MaterialTheme.typography.bodySmall,
                            color = Brand200
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun DrawerNavItem(
    label: String,
    icon: ImageVector,
    selected: Boolean,
    onClick: () -> Unit
) {
    val bg = if (selected) Brand100 else Color.Transparent
    val fg = if (selected) Brand950 else Brand100

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(46.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(bg)
            .clickable(onClick = onClick)
            .padding(horizontal = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = fg,
            modifier = Modifier.size(20.dp)
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge,
            color = fg
        )
    }
}

@Composable
fun StatusBadgePill(
    text: String,
    bgColor: Color,
    textColor: Color,
    borderColor: Color,
    modifier: Modifier = Modifier,
    leadingIcon: ImageVector? = null
) {
    Surface(
        modifier = modifier,
        shape = CircleShape,
        color = bgColor,
        border = BorderStroke(1.dp, borderColor)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            if (leadingIcon != null) {
                Icon(
                    imageVector = leadingIcon,
                    contentDescription = null,
                    tint = textColor,
                    modifier = Modifier.size(14.dp)
                )
            }
            Text(
                text = text,
                style = MaterialTheme.typography.labelSmall,
                color = textColor,
                maxLines = 1
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotificationsSheet(
    isStudentPortal: Boolean,
    exceptions: List<OperationalExceptionEntity>,
    onDismiss: () -> Unit
) {
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        containerColor = MaterialTheme.colorScheme.surface
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .padding(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "Notifications",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface
            )

            if (isStudentPortal) {
                NotificationCard(
                    title = "Semester Installment 2 Due",
                    subtitle = "₹12,000 utility & AC installment due by 20 Dec 2026.",
                    badge = "Fee Due",
                    bg = StatusWarningBg,
                    fg = StatusWarningText,
                    border = StatusWarningBorder
                )
                NotificationCard(
                    title = "Weekend Outpass Approved",
                    subtitle = "Gate pass #OP-884 cleared for 19 Dec – 21 Dec 2026.",
                    badge = "Outpass",
                    bg = StatusSuccessBg,
                    fg = StatusSuccessText,
                    border = StatusSuccessBorder
                )
            } else {
                val active = exceptions.filter { !it.isResolved }.take(3)
                if (active.isEmpty()) {
                    Text(
                        text = "All operational alerts have been cleared.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                } else {
                    active.forEach { ex ->
                        NotificationCard(
                            title = ex.title,
                            subtitle = "${ex.blockName} · ${ex.subtitle}",
                            badge = ex.ageLabel,
                            bg = StatusErrorBg,
                            fg = StatusErrorText,
                            border = StatusErrorBorder
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun NotificationCard(
    title: String,
    subtitle: String,
    badge: String,
    bg: Color,
    fg: Color,
    border: Color
) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.weight(1f)
                )
                Spacer(modifier = Modifier.width(8.dp))
                StatusBadgePill(text = badge, bgColor = bg, textColor = fg, borderColor = border)
            }
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ActionCenterSheet(
    title: String,
    exceptions: List<OperationalExceptionEntity>,
    onResolve: (String) -> Unit,
    onDismiss: () -> Unit
) {
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        containerColor = MaterialTheme.colorScheme.surface
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp)
                .padding(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = "Tap Resolve to acknowledge and clear an active operational exception.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            val active = exceptions.filter { !it.isResolved }
            if (active.isEmpty()) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = StatusSuccessBg,
                    border = BorderStroke(1.dp, StatusSuccessBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(Icons.Filled.CheckCircle, contentDescription = null, tint = StatusSuccessText)
                        Text(
                            text = "No open exceptions in this queue.",
                            style = MaterialTheme.typography.labelLarge,
                            color = StatusSuccessText
                        )
                    }
                }
            } else {
                active.forEach { ex ->
                    val (bg, fg, border) = when (ex.category) {
                        "SLA_BREACHED", "OVERDUE_RETURNS" -> Triple(StatusErrorBg, StatusErrorText, StatusErrorBorder)
                        "ABSENT_TODAY", "OVERDUE_FEES" -> Triple(StatusOrangeBg, StatusOrangeText, StatusOrangeBorder)
                        else -> Triple(StatusWarningBg, StatusWarningText, StatusWarningBorder)
                    }
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = ex.title,
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.weight(1f)
                                )
                                StatusBadgePill(text = ex.blockName, bgColor = bg, textColor = fg, borderColor = border)
                            }
                            Text(
                                text = ex.subtitle,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = ex.ageLabel,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = fg
                                )
                                TextButton(
                                    onClick = { onResolve(ex.id) },
                                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp)
                                ) {
                                    Text("Resolve", color = Brand600)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
