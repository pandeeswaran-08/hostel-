package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.data.model.ExceptionCategory
import com.example.data.model.UserRole
import com.example.ui.components.ActionCenterSheet
import com.example.ui.components.AppRoutes
import com.example.ui.components.FloatingCapsuleBottomNav
import com.example.ui.components.HostelDrawerContent
import com.example.ui.components.HostelTopAppBar
import com.example.ui.components.NotificationsSheet
import com.example.ui.screens.AttendanceRollCallScreen
import com.example.ui.screens.LiveBedMapScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.screens.SignInScreen
import com.example.ui.screens.StudentAttendanceScreen
import com.example.ui.screens.StudentFeesScreen
import com.example.ui.screens.StudentPortalDashboardScreen
import com.example.ui.screens.WardenCommandCenterScreen
import com.example.ui.theme.HostelErpTheme
import com.example.ui.viewmodel.HostelViewModel
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HostelErpApp()
        }
    }
}

@Composable
fun HostelErpApp(viewModel: HostelViewModel = viewModel()) {
    val prefs by viewModel.preferences.collectAsStateWithLifecycle()
    val beds by viewModel.beds.collectAsStateWithLifecycle()
    val bedTotals by viewModel.bedTotals.collectAsStateWithLifecycle()
    val rollCallStudents by viewModel.rollCallStudents.collectAsStateWithLifecycle()
    val exceptions by viewModel.exceptions.collectAsStateWithLifecycle()
    val exceptionCounts by viewModel.exceptionCounts.collectAsStateWithLifecycle()
    val studentRequests by viewModel.studentRequests.collectAsStateWithLifecycle()
    val feeRecords by viewModel.feeRecords.collectAsStateWithLifecycle()
    val selectedSession by viewModel.selectedSession.collectAsStateWithLifecycle()
    val activeBedFilter by viewModel.activeBedFilter.collectAsStateWithLifecycle()
    val selectedRoomNumber by viewModel.selectedRoomNumber.collectAsStateWithLifecycle()
    val statusBanner by viewModel.statusBanner.collectAsStateWithLifecycle()

    val activeRole = remember(prefs.activeRole) {
        UserRole.entries.firstOrNull { it.name == prefs.activeRole } ?: UserRole.WARDEN
    }

    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route ?: AppRoutes.SIGN_IN

    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val coroutineScope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }

    var showNotificationsSheet by remember { mutableStateOf(false) }
    var actionCenterFilter by remember { mutableStateOf<ExceptionCategory?>(null) }
    var showActionCenterSheet by remember { mutableStateOf(false) }

    LaunchedEffect(prefs.isSignedIn, prefs.activeRole) {
        if (prefs.isSignedIn && currentRoute == AppRoutes.SIGN_IN) {
            val dest = if (activeRole.isStudentPortal) {
                AppRoutes.STUDENT_DASHBOARD
            } else {
                AppRoutes.WARDEN_COMMAND
            }
            navController.navigate(dest) {
                popUpTo(AppRoutes.SIGN_IN) { inclusive = true }
            }
        }
    }

    LaunchedEffect(statusBanner) {
        val message = statusBanner
        if (message != null) {
            snackbarHostState.showSnackbar(message)
            viewModel.clearBanner()
        }
    }

    HostelErpTheme(darkTheme = prefs.darkModeEnabled) {
        val isAuthRoute = currentRoute == AppRoutes.SIGN_IN

        val topBarTitle = when (currentRoute) {
            AppRoutes.WARDEN_COMMAND -> "Command Center"
            AppRoutes.LIVE_BED_MAP -> "Live Bed Map"
            AppRoutes.ATTENDANCE_ROLL_CALL -> "Roll Call"
            AppRoutes.STUDENT_DASHBOARD -> "My Hostel"
            AppRoutes.STUDENT_ATTENDANCE -> "My Attendance"
            AppRoutes.STUDENT_FEES -> "My Fees"
            AppRoutes.PROFILE -> "Profile"
            else -> "Hostel ERP Ops"
        }

        val unreadCount = if (activeRole.isStudentPortal) 2 else {
            exceptions.count { !it.isResolved }.coerceAtMost(9)
        }

        ModalNavigationDrawer(
            drawerState = drawerState,
            gesturesEnabled = !isAuthRoute,
            drawerContent = {
                if (!isAuthRoute) {
                    HostelDrawerContent(
                        currentRoute = currentRoute,
                        role = activeRole,
                        onNavigate = { route ->
                            navController.navigate(route) {
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        onOpenActionCenter = {
                            actionCenterFilter = null
                            showActionCenterSheet = true
                        },
                        onClose = { coroutineScope.launch { drawerState.close() } }
                    )
                }
            }
        ) {
            Scaffold(
                snackbarHost = {
                    SnackbarHost(
                        hostState = snackbarHostState,
                        modifier = Modifier.padding(bottom = if (isAuthRoute) 16.dp else 88.dp)
                    )
                },
                topBar = {
                    if (!isAuthRoute) {
                        HostelTopAppBar(
                            title = topBarTitle,
                            unreadCount = unreadCount,
                            onMenuClick = { coroutineScope.launch { drawerState.open() } },
                            onNotificationsClick = { showNotificationsSheet = true }
                        )
                    }
                }
            ) { innerPadding ->
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    NavHost(
                        navController = navController,
                        startDestination = if (prefs.isSignedIn) {
                            if (activeRole.isStudentPortal) AppRoutes.STUDENT_DASHBOARD else AppRoutes.WARDEN_COMMAND
                        } else {
                            AppRoutes.SIGN_IN
                        },
                        modifier = Modifier.fillMaxSize()
                    ) {
                        composable(AppRoutes.SIGN_IN) {
                            SignInScreen(
                                bedTotals = bedTotals,
                                onSignIn = { email, password, roleOverride ->
                                    viewModel.signIn(email, password, roleOverride) { resolvedRole ->
                                        val dest = if (resolvedRole.isStudentPortal) {
                                            AppRoutes.STUDENT_DASHBOARD
                                        } else {
                                            AppRoutes.WARDEN_COMMAND
                                        }
                                        navController.navigate(dest) {
                                            popUpTo(AppRoutes.SIGN_IN) { inclusive = true }
                                        }
                                    }
                                }
                            )
                        }

                        composable(AppRoutes.WARDEN_COMMAND) {
                            WardenCommandCenterScreen(
                                bedTotals = bedTotals,
                                exceptionCounts = exceptionCounts,
                                onRefreshAlerts = { viewModel.refreshAlerts() },
                                onOpenActionCenter = { category ->
                                    actionCenterFilter = category
                                    showActionCenterSheet = true
                                },
                                onOpenRollCall = {
                                    navController.navigate(AppRoutes.ATTENDANCE_ROLL_CALL) {
                                        launchSingleTop = true
                                    }
                                },
                                onOpenBedMap = {
                                    navController.navigate(AppRoutes.LIVE_BED_MAP) {
                                        launchSingleTop = true
                                    }
                                }
                            )
                        }

                        composable(AppRoutes.LIVE_BED_MAP) {
                            LiveBedMapScreen(
                                beds = beds,
                                bedTotals = bedTotals,
                                activeFilter = activeBedFilter,
                                selectedRoomNumber = selectedRoomNumber,
                                onSelectFilter = viewModel::setBedFilter,
                                onSelectRoom = viewModel::selectRoom,
                                onToggleBlockBed = viewModel::toggleBlockBed,
                                onAllocateBed = viewModel::allocateBed,
                                onReleaseBed = viewModel::releaseBed
                            )
                        }

                        composable(AppRoutes.ATTENDANCE_ROLL_CALL) {
                            AttendanceRollCallScreen(
                                students = rollCallStudents,
                                selectedSession = selectedSession,
                                onSelectSession = viewModel::setSession,
                                onUpdateStatus = viewModel::updateRollCallStatus,
                                onUpdateRemark = viewModel::updateRollCallRemark,
                                onMarkAllPresent = viewModel::markAllPresent,
                                onSaveRollCall = viewModel::saveRollCall
                            )
                        }

                        composable(AppRoutes.STUDENT_DASHBOARD) {
                            StudentPortalDashboardScreen(
                                role = activeRole,
                                feeRecords = feeRecords,
                                studentRequests = studentRequests,
                                onViewReceipts = {
                                    navController.navigate(AppRoutes.STUDENT_FEES) {
                                        launchSingleTop = true
                                    }
                                },
                                onSubmitRequest = viewModel::submitStudentRequest,
                                onRegisterActivity = { id -> viewModel.approveRequest(id, "REGISTERED") }
                            )
                        }

                        composable(AppRoutes.STUDENT_ATTENDANCE) {
                            StudentAttendanceScreen()
                        }

                        composable(AppRoutes.STUDENT_FEES) {
                            StudentFeesScreen(
                                feeRecords = feeRecords,
                                onPayDueFee = viewModel::payDueFee
                            )
                        }

                        composable(AppRoutes.PROFILE) {
                            ProfileScreen(
                                role = activeRole,
                                prefs = prefs,
                                onUpdateAvatarUri = viewModel::updateAvatarUri,
                                onUpdateNotifications = viewModel::updateNotificationToggles,
                                onUpdateDarkMode = viewModel::updateDarkMode,
                                onPasswordChanged = { viewModel.showBanner("Password updated successfully.") },
                                onSignOut = {
                                    viewModel.signOut {
                                        navController.navigate(AppRoutes.SIGN_IN) {
                                            popUpTo(0) { inclusive = true }
                                        }
                                    }
                                }
                            )
                        }
                    }

                    if (!isAuthRoute) {
                        FloatingCapsuleBottomNav(
                            currentRoute = currentRoute,
                            isStudentPortal = activeRole.isStudentPortal,
                            onNavigate = { route ->
                                navController.navigate(route) {
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            modifier = Modifier.align(Alignment.BottomCenter)
                        )
                    }
                }
            }
        }
    }

    if (showNotificationsSheet) {
        NotificationsSheet(
            isStudentPortal = activeRole.isStudentPortal,
            exceptions = exceptions,
            onDismiss = { showNotificationsSheet = false }
        )
    }

    if (showActionCenterSheet) {
        val filtered = if (actionCenterFilter == null) {
            exceptions
        } else {
            exceptions.filter { it.category == actionCenterFilter!!.name }
        }
        ActionCenterSheet(
            title = actionCenterFilter?.label ?: "Action Center",
            exceptions = filtered,
            onResolve = viewModel::resolveException,
            onDismiss = { showActionCenterSheet = false }
        )
    }
}
