package com.example.data.repository

import com.example.data.local.BedEntity
import com.example.data.local.FeeRecordEntity
import com.example.data.local.HostelDao
import com.example.data.local.OperationalExceptionEntity
import com.example.data.local.RollCallStudentEntity
import com.example.data.local.StudentRequestEntity
import com.example.data.local.UserPreferencesEntity
import com.example.data.model.AttendanceCode
import com.example.data.model.BedStatus
import com.example.data.model.ExceptionCategory
import com.example.data.model.UserRole
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class HostelRepository(private val dao: HostelDao) {

    val beds: Flow<List<BedEntity>> = dao.observeBeds()
    val rollCallStudents: Flow<List<RollCallStudentEntity>> = dao.observeRollCallStudents()
    val exceptions: Flow<List<OperationalExceptionEntity>> = dao.observeExceptions()
    val studentRequests: Flow<List<StudentRequestEntity>> = dao.observeStudentRequests()
    val feeRecords: Flow<List<FeeRecordEntity>> = dao.observeFeeRecords()
    val preferences: Flow<UserPreferencesEntity> = dao.observePreferences().map {
        it ?: UserPreferencesEntity()
    }

    suspend fun ensureSeeded() {
        if (dao.getBedCount() > 0) return

        dao.upsertPreferences(UserPreferencesEntity())

        dao.insertBeds(
            listOf(
                BedEntity("201-A", "201", "Wing A", "Block A", "Floor 2", "Double AC · Attached Bath", BedStatus.OCCUPIED.name, "Siddharth R.", "24EC042", "2nd Yr B.Tech ECE"),
                BedEntity("201-B", "201", "Wing A", "Block A", "Floor 2", "Double AC · Attached Bath", BedStatus.OCCUPIED.name, "Pranav M.", "24CS019", "2nd Yr B.Tech CSE"),
                BedEntity("202-A", "202", "Wing A", "Block A", "Floor 2", "Triple Non-AC · 1 Free", BedStatus.OCCUPIED.name, "Aarav K.", "25ME012", "1st Yr Mech"),
                BedEntity("202-B", "202", "Wing A", "Block A", "Floor 2", "Triple Non-AC · 1 Free", BedStatus.RESERVED.name, "Incoming Batch", "RES-018", "Waitlist Confirmed"),
                BedEntity("202-C", "202", "Wing A", "Block A", "Floor 2", "Triple Non-AC · 1 Free", BedStatus.AVAILABLE.name, null, null, null, "Sanitized & ready 13 Dec"),
                BedEntity("204-A", "204", "Wing B", "Block A", "Floor 2", "Double AC · Attached Bath", BedStatus.OCCUPIED.name, "Arjun Verma", "24CS081", "2nd Yr B.Tech CSE"),
                BedEntity("204-B", "204", "Wing B", "Block A", "Floor 2", "Double AC · Attached Bath", BedStatus.AVAILABLE.name, null, null, null, "Inspected & cleared 12 Dec"),
                BedEntity("205-A", "205", "Wing B", "Block A", "Floor 2", "Double AC · Balcony", BedStatus.MAINTENANCE.name, null, null, null, "AC compressor servicing"),
                BedEntity("205-B", "205", "Wing B", "Block A", "Floor 2", "Double AC · Balcony", BedStatus.BLOCKED.name, null, null, null, "Reserved for visiting scholar"),
                BedEntity("206-A", "206", "Wing A", "Block B", "Floor 2", "Double AC · Attached Bath", BedStatus.OCCUPIED.name, "Ananya S.", "24CS104", "2nd Yr B.Tech CSE"),
                BedEntity("206-B", "206", "Wing A", "Block B", "Floor 2", "Double AC · Attached Bath", BedStatus.AVAILABLE.name, null, null, null, "Inspected & cleared 14 Dec")
            )
        )

        dao.insertRollCallStudents(
            listOf(
                RollCallStudentEntity("rc_m_1", "Karthik Nair", "102-A", "2nd Yr ECE", "Morning", "Block A · Floor 1", AttendanceCode.PRESENT.code),
                RollCallStudentEntity("rc_m_2", "Rohan Deshmukh", "104-B", "3rd Yr Mech", "Morning", "Block A · Floor 1", AttendanceCode.ABSENT.code, "Not in room during 7:30 AM check; parent notified"),
                RollCallStudentEntity("rc_m_3", "Vikram Singh", "105-A", "1st Yr Civil", "Morning", "Block A · Floor 1", AttendanceCode.ON_LEAVE.code, "Approved home visit till 16 Dec"),
                RollCallStudentEntity("rc_m_4", "Aditya Joshi", "106-A", "2nd Yr CSE", "Morning", "Block A · Floor 1", AttendanceCode.PRESENT.code),
                RollCallStudentEntity("rc_m_5", "Devansh Patel", "107-B", "3rd Yr EEE", "Morning", "Block A · Floor 1", AttendanceCode.PRESENT.code),
                RollCallStudentEntity("rc_m_6", "Nikhil Menon", "108-A", "1st Yr CSE", "Morning", "Block A · Floor 1", AttendanceCode.LATE.code, "Reported at 7:45 AM"),
                RollCallStudentEntity("rc_e_1", "Karthik Nair", "102-A", "2nd Yr ECE", "Evening", "Block A · Floor 1", AttendanceCode.PRESENT.code),
                RollCallStudentEntity("rc_e_2", "Rohan Deshmukh", "104-B", "3rd Yr Mech", "Evening", "Block A · Floor 1", AttendanceCode.PRESENT.code),
                RollCallStudentEntity("rc_e_3", "Vikram Singh", "105-A", "1st Yr Civil", "Evening", "Block A · Floor 1", AttendanceCode.ON_LEAVE.code, "Approved home visit till 16 Dec"),
                RollCallStudentEntity("rc_e_4", "Aditya Joshi", "106-A", "2nd Yr CSE", "Evening", "Block A · Floor 1", AttendanceCode.OUTPASS.code, "Evening library pass"),
                RollCallStudentEntity("rc_e_5", "Devansh Patel", "107-B", "3rd Yr EEE", "Evening", "Block A · Floor 1", AttendanceCode.PRESENT.code),
                RollCallStudentEntity("rc_e_6", "Nikhil Menon", "108-A", "1st Yr CSE", "Evening", "Block A · Floor 1", AttendanceCode.PRESENT.code)
            )
        )

        dao.insertExceptions(
            listOf(
                OperationalExceptionEntity("ex_1", ExceptionCategory.SLA_BREACHED.name, "Plumbing leak — Room 312", "SLA breached by 4h 20m · Assigned to Maintenance Team B", "Block B", "28h open"),
                OperationalExceptionEntity("ex_2", ExceptionCategory.SLA_BREACHED.name, "Hot water geyser fault — Wing A", "SLA breached by 2h 10m · Floor 3 common bath", "Block A", "26h open"),
                OperationalExceptionEntity("ex_3", ExceptionCategory.SLA_BREACHED.name, "Wi-Fi AP offline — Floor 2", "SLA breached by 1h 45m · IT Ticket #442", "Block C", "25h open"),
                OperationalExceptionEntity("ex_4", ExceptionCategory.SLA_BREACHED.name, "Door lock latch broken — 109-B", "SLA breached by 50m · Security escalation", "Block A", "24h open"),
                OperationalExceptionEntity("ex_5", ExceptionCategory.OVERDUE_RETURNS.name, "Karan Malhotra (23ME044)", "Outpass expired 13 Dec 09:00 PM · 16h overdue", "Block A", "16h overdue"),
                OperationalExceptionEntity("ex_6", ExceptionCategory.OVERDUE_RETURNS.name, "Sneha Reddy (24CS112)", "Weekend pass expired 13 Dec 10:00 PM · Parent contacted", "Block B", "15h overdue"),
                OperationalExceptionEntity("ex_7", ExceptionCategory.OVERDUE_RETURNS.name, "Tarun Kulkarni (22EC018)", "Medical pass return overdue · Gate alert active", "Block C", "6h overdue"),
                OperationalExceptionEntity("ex_8", ExceptionCategory.ABSENT_TODAY.name, "Rohan Deshmukh (104-B)", "Absent in 7:30 AM Morning Roll Call · Parent notified", "Block A", "Today 07:35 AM"),
                OperationalExceptionEntity("ex_9", ExceptionCategory.OVERDUE_FEES.name, "19 Semester Fee Ledgers Overdue", "₹2.28L total pending past 10 Dec grace window", "All Blocks", "4 days past due"),
                OperationalExceptionEntity("ex_10", ExceptionCategory.NOT_MARKED.name, "Block D · Floor 3 Evening Sheet", "24 residents awaiting roll call submission", "Block D", "Due today"),
                OperationalExceptionEntity("ex_11", ExceptionCategory.MAINT_AGED.name, "Bed 205-A AC Compressor", "Parts awaited from vendor · 4 days in workshop", "Block A", "4 days"),
                OperationalExceptionEntity("ex_12", ExceptionCategory.MAINT_AGED.name, "Elevator #2 Sensor Calibration", "AMC engineer scheduled 15 Dec 10:00 AM", "Block B", "3.5 days")
            )
        )

        dao.insertStudentRequests(
            listOf(
                StudentRequestEntity(type = "LEAVE", title = "Weekend Home Outpass", detail = "Home visit to Pune · Gate pass #OP-884", dateLabel = "19 Dec – 21 Dec 2026", status = "APPROVED"),
                StudentRequestEntity(type = "COMPLAINT", title = "Study Lamp Switch Flickering", detail = "Room 204-A · Electrical SLA 24h", dateLabel = "Logged 12 Dec", status = "IN_PROGRESS"),
                StudentRequestEntity(type = "ACTIVITY", title = "Winter Coding Hackathon", detail = "Block A Common Hall · 6:00 PM", dateLabel = "16 Dec 2026", status = "OPEN"),
                StudentRequestEntity(type = "ACTIVITY", title = "Inter-Block Badminton Doubles", detail = "Campus Indoor Court · 5:30 PM", dateLabel = "18 Dec 2026", status = "OPEN")
            )
        )

        dao.insertFeeRecords(
            listOf(
                FeeRecordEntity("fee_1", "Semester Hostel & Mess — Term 1", "₹42,000", "Paid 14 Aug 2026", "PAID", "RCPT-2026-4412"),
                FeeRecordEntity("fee_2", "AC Room & Utility Installment 2", "₹12,000", "Due by 20 Dec 2026", "DUE", "INV-2026-8891")
            )
        )
    }

    suspend fun signIn(email: String, roleOverride: UserRole? = null): UserRole {
        val resolvedRole = roleOverride ?: UserRole.fromEmail(email)
        val current = dao.observePreferences()
        dao.upsertPreferences(
            UserPreferencesEntity(
                id = 1,
                isSignedIn = true,
                activeRole = resolvedRole.name,
                userEmail = email.ifBlank { resolvedRole.email },
                slaAlertsEnabled = true,
                dailyDigestEnabled = true,
                darkModeEnabled = false
            )
        )
        return resolvedRole
    }

    suspend fun signOut(currentPrefs: UserPreferencesEntity) {
        dao.upsertPreferences(currentPrefs.copy(isSignedIn = false))
    }

    suspend fun updateNotificationPrefs(currentPrefs: UserPreferencesEntity, sla: Boolean, digest: Boolean) {
        dao.upsertPreferences(currentPrefs.copy(slaAlertsEnabled = sla, dailyDigestEnabled = digest))
    }

    suspend fun updateDarkMode(currentPrefs: UserPreferencesEntity, darkMode: Boolean) {
        dao.upsertPreferences(currentPrefs.copy(darkModeEnabled = darkMode))
    }

    suspend fun updateAvatarUri(currentPrefs: UserPreferencesEntity, uri: String?) {
        dao.upsertPreferences(currentPrefs.copy(avatarUri = uri))
    }

    suspend fun toggleBlockBed(bed: BedEntity) {
        val nextStatus = if (bed.status == BedStatus.BLOCKED.name) {
            BedStatus.AVAILABLE.name
        } else {
            BedStatus.BLOCKED.name
        }
        val nextNote = if (nextStatus == BedStatus.BLOCKED.name) {
            "Blocked by Warden on 14 Dec"
        } else {
            "Cleared & available for allocation"
        }
        dao.upsertBed(
            bed.copy(
                status = nextStatus,
                occupantName = null,
                occupantRollNo = null,
                occupantCourse = null,
                note = nextNote
            )
        )
    }

    suspend fun allocateBed(bed: BedEntity, studentName: String, rollNo: String, course: String) {
        dao.upsertBed(
            bed.copy(
                status = BedStatus.OCCUPIED.name,
                occupantName = studentName.trim(),
                occupantRollNo = rollNo.trim().uppercase(),
                occupantCourse = course.trim(),
                note = "Allocated 14 Dec"
            )
        )
    }

    suspend fun releaseBed(bed: BedEntity) {
        dao.upsertBed(
            bed.copy(
                status = BedStatus.AVAILABLE.name,
                occupantName = null,
                occupantRollNo = null,
                occupantCourse = null,
                note = "Vacated & cleared 14 Dec"
            )
        )
    }

    suspend fun updateRollCallStatus(student: RollCallStudentEntity, code: AttendanceCode, remark: String = student.remark) {
        val cleanedRemark = if (code == AttendanceCode.PRESENT) "" else remark
        dao.upsertRollCallStudent(student.copy(statusCode = code.code, remark = cleanedRemark))
    }

    suspend fun updateRollCallRemark(student: RollCallStudentEntity, remark: String) {
        dao.upsertRollCallStudent(student.copy(remark = remark))
    }

    suspend fun markAllPresent(session: String) {
        dao.markAllPresentForSession(session)
    }

    suspend fun resolveException(id: String, resolved: Boolean = true) {
        dao.setExceptionResolved(id, resolved)
    }

    suspend fun refreshExceptions() {
        dao.resetDemoExceptions()
    }

    suspend fun submitStudentRequest(type: String, title: String, detail: String, dateLabel: String) {
        val status = when (type) {
            "ACTIVITY" -> "REGISTERED"
            "VISITOR" -> "APPROVED"
            else -> "PENDING"
        }
        dao.insertStudentRequest(
            StudentRequestEntity(
                type = type,
                title = title.trim(),
                detail = detail.trim(),
                dateLabel = dateLabel.trim(),
                status = status
            )
        )
    }

    suspend fun approveStudentRequest(id: Int, newStatus: String) {
        dao.updateStudentRequestStatus(id, newStatus)
    }

    suspend fun markFeePaid(id: String) {
        dao.markFeePaid(id, "Paid 14 Dec 2026")
    }
}
