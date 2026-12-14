package com.example.data.model

enum class UserRole(
    val displayName: String,
    val badgeTitle: String,
    val email: String,
    val fullName: String,
    val initials: String,
    val employeeOrRollId: String,
    val assignedScope: String,
    val emergencyPhone: String,
    val dutyShift: String,
    val isStudentPortal: Boolean
) {
    SUPER_ADMIN(
        displayName = "Super Admin",
        badgeTitle = "Super Admin",
        email = "admin@hostelops.edu.in",
        fullName = "Vikramaditya Rao",
        initials = "VR",
        employeeOrRollId = "ID: EMP-A-001 · All Hostels (4)",
        assignedScope = "Campus-Wide Ops (4 Blocks)",
        emergencyPhone = "+91 98400 10001",
        dutyShift = "09:00 AM – 06:00 PM",
        isStudentPortal = false
    ),
    WARDEN(
        displayName = "Hostel Warden",
        badgeTitle = "Chief Warden",
        email = "warden.boys@hostelops.edu.in",
        fullName = "Dr. Rajesh Kumar",
        initials = "RK",
        employeeOrRollId = "ID: EMP-W-042 · All Hostels (4)",
        assignedScope = "Boys & Girls Blocks (4)",
        emergencyPhone = "+91 98400 12345",
        dutyShift = "08:00 AM – 06:00 PM",
        isStudentPortal = false
    ),
    STAFF(
        displayName = "Hostel Staff",
        badgeTitle = "Block Supervisor",
        email = "staff.blockb@hostelops.edu.in",
        fullName = "Suresh Menon",
        initials = "SM",
        employeeOrRollId = "ID: EMP-S-118 · Block B",
        assignedScope = "Block B — Girls Hostel",
        emergencyPhone = "+91 98400 23456",
        dutyShift = "07:00 AM – 03:00 PM",
        isStudentPortal = false
    ),
    SECURITY(
        displayName = "Security Desk",
        badgeTitle = "Gate Officer",
        email = "gate.security@hostelops.edu.in",
        fullName = "Mahesh Patil",
        initials = "MP",
        employeeOrRollId = "ID: EMP-G-009 · Main Gate",
        assignedScope = "Main Gate & Visitor Desk",
        emergencyPhone = "+91 98400 34567",
        dutyShift = "06:00 PM – 06:00 AM",
        isStudentPortal = false
    ),
    STUDENT(
        displayName = "Student",
        badgeTitle = "Resident",
        email = "arjun.verma@student.edu.in",
        fullName = "Arjun Verma",
        initials = "AV",
        employeeOrRollId = "ID: 24CS081 · Block B · 204-A",
        assignedScope = "Block B · Room 204-A",
        emergencyPhone = "+91 98111 45678",
        dutyShift = "2nd Yr B.Tech CSE",
        isStudentPortal = true
    ),
    PARENT(
        displayName = "Parent",
        badgeTitle = "Guardian",
        email = "ramesh.verma@parent.edu.in",
        fullName = "Ramesh Verma",
        initials = "RV",
        employeeOrRollId = "Ward: Arjun Verma (24CS081)",
        assignedScope = "Block B · Room 204-A",
        emergencyPhone = "+91 98111 99887",
        dutyShift = "Verified Guardian",
        isStudentPortal = true
    );

    companion object {
        fun fromEmail(email: String): UserRole {
            val normalized = email.trim().lowercase()
            return entries.firstOrNull { it.email.lowercase() == normalized }
                ?: if (normalized.contains("student")) STUDENT
                else if (normalized.contains("parent")) PARENT
                else if (normalized.contains("admin")) SUPER_ADMIN
                else if (normalized.contains("staff")) STAFF
                else if (normalized.contains("security") || normalized.contains("gate")) SECURITY
                else WARDEN
        }
    }
}

enum class BedStatus(val label: String) {
    AVAILABLE("Available"),
    OCCUPIED("Occupied"),
    RESERVED("Reserved"),
    MAINTENANCE("Maint"),
    BLOCKED("Blocked")
}

enum class AttendanceCode(val code: String, val fullLabel: String) {
    PRESENT("P", "Present"),
    ABSENT("A", "Absent"),
    LATE("L", "Late"),
    ON_LEAVE("OL", "On Leave"),
    MEDICAL_LEAVE("ML", "Medical Leave"),
    ON_DUTY("OD", "On Duty"),
    OUTPASS("OP", "Outpass")
}

enum class ExceptionCategory(val label: String) {
    SLA_BREACHED("SLA Breached"),
    OVERDUE_RETURNS("Overdue Returns"),
    ABSENT_TODAY("Absent Today"),
    OVERDUE_FEES("Overdue Fees"),
    NOT_MARKED("Not Marked"),
    MAINT_AGED("Maint > 3 Days")
}
