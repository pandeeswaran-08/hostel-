package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "beds")
data class BedEntity(
    @PrimaryKey val bedId: String,
    val roomNumber: String,
    val wingLabel: String,
    val blockName: String,
    val floorLabel: String,
    val roomType: String,
    val status: String,
    val occupantName: String? = null,
    val occupantRollNo: String? = null,
    val occupantCourse: String? = null,
    val note: String? = null
)

@Entity(tableName = "roll_call_students")
data class RollCallStudentEntity(
    @PrimaryKey val id: String,
    val name: String,
    val bedCode: String,
    val academicDept: String,
    val session: String,
    val blockFloor: String,
    val statusCode: String,
    val remark: String = ""
)

@Entity(tableName = "operational_exceptions")
data class OperationalExceptionEntity(
    @PrimaryKey val id: String,
    val category: String,
    val title: String,
    val subtitle: String,
    val blockName: String,
    val ageLabel: String,
    val isResolved: Boolean = false
)

@Entity(tableName = "student_requests")
data class StudentRequestEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val type: String, // LEAVE, COMPLAINT, VISITOR, ACTIVITY
    val title: String,
    val detail: String,
    val dateLabel: String,
    val status: String,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "fee_ledger")
data class FeeRecordEntity(
    @PrimaryKey val id: String,
    val title: String,
    val amountLabel: String,
    val dateLabel: String,
    val status: String, // PAID, DUE
    val receiptCode: String
)

@Entity(tableName = "user_preferences")
data class UserPreferencesEntity(
    @PrimaryKey val id: Int = 1,
    val isSignedIn: Boolean = false,
    val activeRole: String = "WARDEN",
    val userEmail: String = "warden.boys@hostelops.edu.in",
    val slaAlertsEnabled: Boolean = true,
    val dailyDigestEnabled: Boolean = true,
    val darkModeEnabled: Boolean = false,
    val avatarUri: String? = null
)
