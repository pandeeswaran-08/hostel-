package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface HostelDao {
    @Query("SELECT * FROM beds ORDER BY roomNumber ASC, bedId ASC")
    fun observeBeds(): Flow<List<BedEntity>>

    @Query("SELECT COUNT(*) FROM beds")
    suspend fun getBedCount(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBeds(beds: List<BedEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertBed(bed: BedEntity)

    @Query("SELECT * FROM roll_call_students ORDER BY bedCode ASC")
    fun observeRollCallStudents(): Flow<List<RollCallStudentEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRollCallStudents(students: List<RollCallStudentEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertRollCallStudent(student: RollCallStudentEntity)

    @Query("UPDATE roll_call_students SET statusCode = 'P', remark = '' WHERE session = :session")
    suspend fun markAllPresentForSession(session: String)

    @Query("SELECT * FROM operational_exceptions ORDER BY isResolved ASC, id ASC")
    fun observeExceptions(): Flow<List<OperationalExceptionEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertExceptions(exceptions: List<OperationalExceptionEntity>)

    @Query("UPDATE operational_exceptions SET isResolved = :resolved WHERE id = :id")
    suspend fun setExceptionResolved(id: String, resolved: Boolean)

    @Query("UPDATE operational_exceptions SET isResolved = 0")
    suspend fun resetDemoExceptions()

    @Query("SELECT * FROM student_requests ORDER BY createdAt DESC")
    fun observeStudentRequests(): Flow<List<StudentRequestEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertStudentRequest(request: StudentRequestEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertStudentRequests(requests: List<StudentRequestEntity>)

    @Query("UPDATE student_requests SET status = :status WHERE id = :id")
    suspend fun updateStudentRequestStatus(id: Int, status: String)

    @Query("SELECT * FROM fee_ledger ORDER BY id ASC")
    fun observeFeeRecords(): Flow<List<FeeRecordEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFeeRecords(records: List<FeeRecordEntity>)

    @Query("UPDATE fee_ledger SET status = 'PAID', dateLabel = :paidDate WHERE id = :id")
    suspend fun markFeePaid(id: String, paidDate: String)

    @Query("SELECT * FROM user_preferences WHERE id = 1")
    fun observePreferences(): Flow<UserPreferencesEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertPreferences(prefs: UserPreferencesEntity)
}
