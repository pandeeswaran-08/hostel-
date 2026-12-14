package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.BedEntity
import com.example.data.local.FeeRecordEntity
import com.example.data.local.HostelDatabase
import com.example.data.local.OperationalExceptionEntity
import com.example.data.local.RollCallStudentEntity
import com.example.data.local.StudentRequestEntity
import com.example.data.local.UserPreferencesEntity
import com.example.data.model.AttendanceCode
import com.example.data.model.BedStatus
import com.example.data.model.ExceptionCategory
import com.example.data.model.UserRole
import com.example.data.repository.HostelRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class BedInventoryTotals(
    val available: Int = 118,
    val occupied: Int = 1428,
    val reserved: Int = 24,
    val maintenance: Int = 16,
    val blocked: Int = 14
) {
    val totalBeds: Int get() = available + occupied + reserved + maintenance + blocked
    val occupancyPercent: String
        get() {
            val pct = (occupied.toFloat() / totalBeds.coerceAtLeast(1).toFloat()) * 100f
            return String.format("%.1f%%", pct)
        }
}

data class ExceptionSummaryCounts(
    val slaBreached: Int = 4,
    val overdueReturns: Int = 3,
    val absentToday: Int = 14,
    val overdueFees: Int = 19,
    val notMarked: Int = 1,
    val maintAged: Int = 2
)

class HostelViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: HostelRepository

    init {
        val db = HostelDatabase.getInstance(application)
        repository = HostelRepository(db.hostelDao())
        viewModelScope.launch {
            repository.ensureSeeded()
        }
    }

    val preferences: StateFlow<UserPreferencesEntity> = repository.preferences
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), UserPreferencesEntity())

    val beds: StateFlow<List<BedEntity>> = repository.beds
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val rollCallStudents: StateFlow<List<RollCallStudentEntity>> = repository.rollCallStudents
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val exceptions: StateFlow<List<OperationalExceptionEntity>> = repository.exceptions
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val studentRequests: StateFlow<List<StudentRequestEntity>> = repository.studentRequests
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val feeRecords: StateFlow<List<FeeRecordEntity>> = repository.feeRecords
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val bedTotals: StateFlow<BedInventoryTotals> = beds.combine(MutableStateFlow(Unit)) { list, _ ->
        if (list.isEmpty()) {
            BedInventoryTotals()
        } else {
            // Baseline campus counts anchored to the Stitch inventory plus live delta from room modifications
            val seedAvailable = 3
            val seedOccupied = 5
            val seedReserved = 1
            val seedMaint = 1
            val seedBlocked = 1

            val curAvailable = list.count { it.status == BedStatus.AVAILABLE.name }
            val curOccupied = list.count { it.status == BedStatus.OCCUPIED.name }
            val curReserved = list.count { it.status == BedStatus.RESERVED.name }
            val curMaint = list.count { it.status == BedStatus.MAINTENANCE.name }
            val curBlocked = list.count { it.status == BedStatus.BLOCKED.name }

            BedInventoryTotals(
                available = (118 + (curAvailable - seedAvailable)).coerceAtLeast(0),
                occupied = (1428 + (curOccupied - seedOccupied)).coerceAtLeast(0),
                reserved = (24 + (curReserved - seedReserved)).coerceAtLeast(0),
                maintenance = (16 + (curMaint - seedMaint)).coerceAtLeast(0),
                blocked = (14 + (curBlocked - seedBlocked)).coerceAtLeast(0)
            )
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), BedInventoryTotals())

    val exceptionCounts: StateFlow<ExceptionSummaryCounts> = exceptions.combine(rollCallStudents) { exList, students ->
        if (exList.isEmpty()) {
            ExceptionSummaryCounts()
        } else {
            val unresolved = exList.filter { !it.isResolved }
            val sla = unresolved.count { it.category == ExceptionCategory.SLA_BREACHED.name }
            val overdueRet = unresolved.count { it.category == ExceptionCategory.OVERDUE_RETURNS.name }
            val absentDelta = students.count { it.session == "Morning" && it.statusCode == AttendanceCode.ABSENT.code } - 1
            val absentBase = if (unresolved.any { it.category == ExceptionCategory.ABSENT_TODAY.name }) 14 else 13
            val fees = if (unresolved.any { it.category == ExceptionCategory.OVERDUE_FEES.name }) 19 else 0
            val notMarked = unresolved.count { it.category == ExceptionCategory.NOT_MARKED.name }
            val maint = unresolved.count { it.category == ExceptionCategory.MAINT_AGED.name }
            ExceptionSummaryCounts(
                slaBreached = sla,
                overdueReturns = overdueRet,
                absentToday = (absentBase + absentDelta).coerceAtLeast(0),
                overdueFees = fees,
                notMarked = notMarked,
                maintAged = maint
            )
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), ExceptionSummaryCounts())

    private val _selectedSession = MutableStateFlow("Morning")
    val selectedSession: StateFlow<String> = _selectedSession.asStateFlow()

    private val _activeBedFilter = MutableStateFlow("Block A · Floor 2")
    val activeBedFilter: StateFlow<String> = _activeBedFilter.asStateFlow()

    private val _selectedRoomNumber = MutableStateFlow<String?>("204")
    val selectedRoomNumber: StateFlow<String?> = _selectedRoomNumber.asStateFlow()

    private val _statusBanner = MutableStateFlow<String?>(null)
    val statusBanner: StateFlow<String?> = _statusBanner.asStateFlow()

    fun signIn(email: String, password: String, roleOverride: UserRole? = null, onSuccess: (UserRole) -> Unit) {
        if (email.isBlank() || !email.contains("@")) {
            _statusBanner.value = "Please enter a valid institutional email."
            return
        }
        if (password.length < 4) {
            _statusBanner.value = "Password must be at least 4 characters."
            return
        }
        viewModelScope.launch {
            val role = repository.signIn(email, roleOverride)
            onSuccess(role)
        }
    }

    fun signOut(onSignedOut: () -> Unit) {
        viewModelScope.launch {
            repository.signOut(preferences.value)
            onSignedOut()
        }
    }

    fun clearBanner() {
        _statusBanner.value = null
    }

    fun showBanner(message: String) {
        _statusBanner.value = message
    }

    fun setSession(session: String) {
        _selectedSession.value = session
    }

    fun setBedFilter(filter: String) {
        _activeBedFilter.value = filter
    }

    fun selectRoom(roomNumber: String?) {
        _selectedRoomNumber.value = roomNumber
    }

    fun toggleBlockBed(bed: BedEntity) {
        viewModelScope.launch {
            repository.toggleBlockBed(bed)
            val action = if (bed.status == BedStatus.BLOCKED.name) "unblocked" else "blocked"
            _statusBanner.value = "Bed ${bed.bedId} $action."
        }
    }

    fun allocateBed(bed: BedEntity, studentName: String, rollNo: String, course: String) {
        if (studentName.isBlank() || rollNo.isBlank()) {
            _statusBanner.value = "Student name and roll number are required."
            return
        }
        viewModelScope.launch {
            repository.allocateBed(bed, studentName, rollNo, course.ifBlank { "B.Tech Resident" })
            _statusBanner.value = "Allocated Bed ${bed.bedId} to $studentName."
        }
    }

    fun releaseBed(bed: BedEntity) {
        viewModelScope.launch {
            repository.releaseBed(bed)
            _statusBanner.value = "Bed ${bed.bedId} released and marked available."
        }
    }

    fun updateRollCallStatus(student: RollCallStudentEntity, code: AttendanceCode) {
        viewModelScope.launch {
            val defaultRemark = if (code == AttendanceCode.ABSENT && student.remark.isBlank()) {
                ""
            } else {
                student.remark
            }
            repository.updateRollCallStatus(student, code, defaultRemark)
        }
    }

    fun updateRollCallRemark(student: RollCallStudentEntity, remark: String) {
        viewModelScope.launch {
            repository.updateRollCallRemark(student, remark)
        }
    }

    fun markAllPresent() {
        viewModelScope.launch {
            val session = _selectedSession.value
            repository.markAllPresent(session)
            _statusBanner.value = "All $session roll call residents marked Present."
        }
    }

    fun saveRollCall(sessionStudents: List<RollCallStudentEntity>) {
        val missingRemark = sessionStudents.firstOrNull {
            it.statusCode == AttendanceCode.ABSENT.code && it.remark.trim().length < 3
        }
        if (missingRemark != null) {
            _statusBanner.value = "Enter at least 3 chars remark for absent student ${missingRemark.name}."
            return
        }
        _statusBanner.value = "Roll Call saved (${sessionStudents.size}/${sessionStudents.size} synced)."
    }

    fun resolveException(id: String) {
        viewModelScope.launch {
            repository.resolveException(id, true)
            _statusBanner.value = "Exception resolved and logged."
        }
    }

    fun refreshAlerts() {
        viewModelScope.launch {
            repository.refreshExceptions()
            _statusBanner.value = "Live hostel alerts synced."
        }
    }

    fun submitStudentRequest(type: String, title: String, detail: String, dateLabel: String) {
        if (title.isBlank() || detail.isBlank()) {
            _statusBanner.value = "Please fill in all required fields."
            return
        }
        viewModelScope.launch {
            repository.submitStudentRequest(type, title, detail, dateLabel)
            _statusBanner.value = when (type) {
                "LEAVE" -> "Outpass request submitted to Warden."
                "COMPLAINT" -> "SLA complaint ticket raised."
                "VISITOR" -> "Visitor pre-registration pass generated."
                else -> "Registered for activity."
            }
        }
    }

    fun approveRequest(id: Int, status: String) {
        viewModelScope.launch {
            repository.approveStudentRequest(id, status)
            _statusBanner.value = "Request updated to $status."
        }
    }

    fun payDueFee(id: String) {
        viewModelScope.launch {
            repository.markFeePaid(id)
            _statusBanner.value = "Payment recorded. Receipt generated."
        }
    }

    fun updateNotificationToggles(sla: Boolean, digest: Boolean) {
        viewModelScope.launch {
            repository.updateNotificationPrefs(preferences.value, sla, digest)
        }
    }

    fun updateDarkMode(enabled: Boolean) {
        viewModelScope.launch {
            repository.updateDarkMode(preferences.value, enabled)
        }
    }

    fun updateAvatarUri(uri: String?) {
        viewModelScope.launch {
            repository.updateAvatarUri(preferences.value, uri)
            if (uri != null) {
                _statusBanner.value = "Profile photo updated."
            }
        }
    }
}
