package com.sam.myapplication.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.Index
import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Entity(
    tableName = "employees",
    indices = [Index(value = ["employeeNo"], unique = true)]
)
@Serializable
data class Employee(
    @PrimaryKey val id: String = "", 
    @SerialName("first_name") val firstName: String? = "",
    @SerialName("middle_name") val middleName: String? = "",
    @SerialName("last_name") val lastName: String? = "",
    @SerialName("email") val email: String? = "",
    @SerialName("phone_number") val phoneNumber: String? = "",
    @SerialName("department") val department: String? = "",
    @SerialName("position") val position: String? = "",
    @SerialName("profile_image_uri") val profileImageUri: String? = null,
    @SerialName("employee_no") val employeeNo: String? = "",
    @SerialName("mall_id_no") val mallIdNo: String? = "",
    @SerialName("mall_id_expiration_date") val mallIdExpirationDate: String? = "",
    @SerialName("location") val location: String? = "",
    @SerialName("date_hired") val dateHired: String? = "",
    @SerialName("birthday") val birthday: String? = "",
    @SerialName("cp_number") val cpNumber: String? = "",
    @SerialName("tin_number") val tinNumber: String? = "",
    @SerialName("sss") val sss: String? = "",
    @SerialName("phil_health") val philHealth: String? = "",
    @SerialName("pagibig") val pagibig: String? = "",
    @SerialName("bank") val bank: String? = "",
    @SerialName("bank_account_number") val bankAccountNumber: String? = "",
    @SerialName("late_offence_level") val lateOffenceLevel: Int? = 0,
    @SerialName("absent_offence_level") val absentOffenceLevel: Int? = 0,
    @SerialName("hampering_offence_level") val hamperingOffenceLevel: Int? = 0,
    @SerialName("late_photo_uris") val latePhotoUris: List<String>? = emptyList(),
    @SerialName("absent_photo_uris") val absentPhotoUris: List<String>? = emptyList(),
    @SerialName("hampering_photo_uris") val hamperingPhotoUris: List<String>? = emptyList(),
    @SerialName("pending_suspension_days") val pendingSuspensionDays: Int? = 0,
    @SerialName("custom_offences") val customOffences: List<CustomOffence>? = emptyList(),
    @SerialName("uniform_cap") val uniformCap: Int? = 0,
    @SerialName("uniform_apron") val uniformApron: Int? = 0,
    @SerialName("uniform_shirt") val uniformShirt: Int? = 0,
    @SerialName("uniform_pants") val uniformPants: Int? = 0,
    @SerialName("shirt_size") val shirtSize: String? = "",
    @SerialName("pants_size") val pantsSize: String? = "",
    @SerialName("is_certified") val isCertified: Boolean? = false,
    @SerialName("certified_positions") val certifiedPositions: List<String>? = emptyList(),
    @SerialName("password_hash") val passwordHash: String? = null,
    @SerialName("is_admin") val isAdmin: Boolean? = false,
    @SerialName("is_resigned") val isResigned: Boolean? = false,
    @SerialName("resignation_date") val resignationDate: String? = null,
    @SerialName("marital_status") val maritalStatus: String? = "",
    @SerialName("emergency_contact_name") val emergencyContactName: String? = "",
    @SerialName("emergency_contact_relationship") val emergencyContactRelationship: String? = "",
    @SerialName("emergency_contact_phone") val emergencyContactPhone: String? = "",
    @SerialName("payroll_access_code") val payrollAccessCode: String? = "",
    @SerialName("payroll_username") val payrollUsername: String? = "",
    @SerialName("payroll_password") val payrollPassword: String? = "",
    @SerialName("health_id_expiration_date") val healthIdExpirationDate: String? = "",
    @SerialName("mall_id_status") val mallIdStatus: String? = null,
    @SerialName("portal_username") val portalUsername: String? = null,
    @SerialName("portal_password") val portalPassword: String? = null,
    @SerialName("row_color") val rowColor: Int? = null,
    @SerialName("font_color") val fontColor: Int? = null,
    @SerialName("is_hidden_from_scheduler") val isHiddenFromScheduler: Boolean = false,
    @SerialName("scheduler_position") val schedulerPosition: String? = null,
    @SerialName("scheduler_row_color") val schedulerRowColor: Int? = null,
    @SerialName("scheduler_font_color") val schedulerFontColor: Int? = null,
    @SerialName("scheduler_order") val schedulerOrder: Int = 0,
    @SerialName("performance_score") val performanceScore: Double? = null,
    @SerialName("performance_comments") val performanceComments: String? = null,
    @SerialName("rating1") val rating1: Int? = 0,
    @SerialName("rating2") val rating2: Int? = 0,
    @SerialName("rating3") val rating3: Int? = 0,
    @SerialName("rating4") val rating4: Int? = 0,
    @SerialName("rating5") val rating5: Int? = 0,
    @SerialName("appraisal_month") val appraisalMonth: String? = "",
    @SerialName("appraisal_qtr") val appraisalQtr: Int? = null,
    @SerialName("signature_uri") val signatureUri: String? = null
)

@Serializable
data class CustomOffence(
    val name: String,
    val level: Int = 0,
    @SerialName("photo_uris") val photoUris: List<String> = emptyList()
)

@Serializable
data class CoffeeBreakRecord(
    val id: String = "",
    val date: String = "",
    @SerialName("employee_id") val employeeId: String = "",
    @SerialName("employee_name") val employeeName: String? = "",
    @SerialName("time_out") val timeOut: String? = "",
    @SerialName("time_in") val timeIn: String? = "",
    @SerialName("duration_minutes") val durationMinutes: Int? = 0,
    val status: String? = "",
    @SerialName("start_time_ms") val startTimeMs: Long? = null
)
