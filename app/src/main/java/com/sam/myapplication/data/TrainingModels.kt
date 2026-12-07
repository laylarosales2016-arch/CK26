package com.sam.myapplication.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Entity(tableName = "training_records")
@Serializable
data class TrainingRecord(
    @PrimaryKey val id: String = java.util.UUID.randomUUID().toString(),
    @SerialName("employee_id") val employeeId: String,
    @SerialName("employee_name") val employeeName: String? = null,
    val position: String? = "Cashier",
    val agency: String? = null,
    @SerialName("date_hired") val dateHired: String? = null,
    @SerialName("training_start_date") val trainingStartDate: String? = null,
    @SerialName("training_end_date") val trainingEndDate: String? = null,
    @SerialName("trainer_name") val trainerName: String? = null,
    @SerialName("trainer_position") val trainerPosition: String? = "Trainer / MOD",
    @SerialName("module_name") val moduleName: String, // e.g. "Counter Cleaning & Preparation", "Receiving of Funds", etc.
    @SerialName("checked_items_take1") val checkedItemsTake1: String = "", // Comma-separated indices, e.g. "0,1,2"
    @SerialName("score_take1") val scoreTake1: Int = 0,
    @SerialName("total_items") val totalItems: Int = 0,
    @SerialName("percentage_take1") val percentageTake1: Int = 0,
    @SerialName("date_take1") val dateTake1: String? = null,
    @SerialName("remarks_take1") val remarksTake1: String? = null,
    @SerialName("checked_items_take2") val checkedItemsTake2: String = "",
    @SerialName("score_take2") val scoreTake2: Int = 0,
    @SerialName("percentage_take2") val percentageTake2: Int = 0,
    @SerialName("date_take2") val dateTake2: String? = null,
    @SerialName("remarks_take2") val remarksTake2: String? = null,
    @SerialName("is_certified") val isCertified: Boolean = false,
    val timestamp: Long = System.currentTimeMillis()
)

data class TrainingModuleItem(
    val category: String,
    val description: String
)

data class TrainingModuleDefinition(
    val title: String,
    val categoryName: String,
    val items: List<TrainingModuleItem>,
    val passingThresholdPercent: Int = 70
)

object CashierTrainingData {
    val modules = listOf(
        TrainingModuleDefinition(
            title = "Counter Cleaning & Preparation",
            categoryName = "Equipment & Counter Items",
            items = listOf(
                TrainingModuleItem("Granite Counter", "1. Prepare cleaning tools and chemicals: White Towel, Pink Towel, Spray Bottle with light cleaning solution & Sanitizer."),
                TrainingModuleItem("Granite Counter", "2. Spray all purpose sanitizer on granite counter and spread evenly using white towel."),
                TrainingModuleItem("Granite Counter", "3. Air Dry granite counter completely."),
                TrainingModuleItem("POS System", "1. Prepare cleaning tools and chemicals."),
                TrainingModuleItem("POS System", "2. Spray small amount of APC/Lin 65 on pink towel."),
                TrainingModuleItem("POS System", "3. Wipe surface of the POS terminal."),
                TrainingModuleItem("POS System", "4. Air dry POS screen and keypad."),
                TrainingModuleItem("Station Display", "1. Turn on peripheral devices and server computer located at MOD office including counter POS."),
                TrainingModuleItem("Station Display", "2. Turn on all station display monitors as well as station printers."),
                TrainingModuleItem("Preparation", "1. Set-up and startup needed counter equipment."),
                TrainingModuleItem("Preparation", "2. Prepare needed tools & utensils (Round tray, Table Number, Straw Dispenser, Pboxes, Food pans, Tumblers, Thermopot, Ice Tongs, Sauce dish, Measuring spoon)."),
                TrainingModuleItem("Preparation", "3. Prepare condiments (Dimsum sauce, Chili Oil, Calamansi, Sweet & Sour, Vinegar, Ketchup) and utensils (Spoon, Fork, Spork, Chopsticks)."),
                TrainingModuleItem("Preparation", "4. Place secondary packaging on table (Paper bags #4, #12, #16, #20 and Plastic bags)."),
                TrainingModuleItem("Preparation", "5. Ensure counter station is fully operational and ready to use.")
            ),
            passingThresholdPercent = 70
        ),
        TrainingModuleDefinition(
            title = "Receiving of Funds",
            categoryName = "Cashiering Opening & Endorsement",
            items = listOf(
                TrainingModuleItem("Receiving Cash Funds", "1. Receive 'Add Loan' / Money Cash Fund (MCF) from MOD."),
                TrainingModuleItem("Receiving Cash Funds", "2. Sign Add Loan endorsement logbook."),
                TrainingModuleItem("Receiving Cash Funds", "3. Witness the amount entered by MOD in the POS."),
                TrainingModuleItem("Receiving Cash Funds", "4. Keep MOD's Add Loan receipt safely."),
                TrainingModuleItem("Receiving Cash Funds", "5. Place the cash funds inside Cash Register drawer."),
                TrainingModuleItem("POS Sign-In", "1. If POS is signed on, Cashier enters his/her employee code."),
                TrainingModuleItem("POS Sign-In", "2. Cashier uses swipe card or password to enter system."),
                TrainingModuleItem("POS Sign-In", "3. Start entering transactions by pressing DINE-IN button."),
                TrainingModuleItem("Endorsing Sales", "1. Perform CA Break and return cash fund & sales to MOD."),
                TrainingModuleItem("Endorsing Sales", "2. Accomplish sales breakdown form and endorse to MOD."),
                TrainingModuleItem("Endorsing Sales", "3. Witness dropping of sales in safe."),
                TrainingModuleItem("Endorsing Sales", "4. Sign Daily Cash Position Report (DCPR) prepared by MOD.")
            ),
            passingThresholdPercent = 100
        ),
        TrainingModuleDefinition(
            title = "Dine-In Order Processing",
            categoryName = "Counter Order Taking",
            items = listOf(
                TrainingModuleItem("Order Processing", "1. Smile, Greet & Wave to the customer sincerely upon arrival."),
                TrainingModuleItem("Order Processing", "2. Do active suggestive selling and take order accurately."),
                TrainingModuleItem("Order Processing", "3. Punch the order into POS correctly."),
                TrainingModuleItem("Order Processing", "4. Apply valid discount if applicable and state total amount clearly."),
                TrainingModuleItem("Order Processing", "5. Receive payment & punch transaction into POS."),
                TrainingModuleItem("Order Processing", "6. Issue receipt, table number, and exact change."),
                TrainingModuleItem("Order Processing", "7. Thank the customer warmly and advise them to wait for their order.")
            ),
            passingThresholdPercent = 100
        ),
        TrainingModuleDefinition(
            title = "Take Out Booth",
            categoryName = "Take Out Operations",
            items = listOf(
                TrainingModuleItem("Take Out Booth", "1. Greet the customer with smiling eyes & wear face mask."),
                TrainingModuleItem("Take Out Booth", "2. Ensure safety and sanitation requirements are met before operating booth."),
                TrainingModuleItem("Take Out Booth", "3. Suggest products & take order accurately."),
                TrainingModuleItem("Take Out Booth", "4. Calculate total amount & request payment in plastic container."),
                TrainingModuleItem("Take Out Booth", "5. Write down final order in manual Official Receipt (OR) with prices."),
                TrainingModuleItem("Take Out Booth", "6. Give change & issue white copy of manual OR."),
                TrainingModuleItem("Take Out Booth", "7. Thank customer & provide table number / order claim tag."),
                TrainingModuleItem("Take Out Booth", "8. Provide promise time & advise customer to claim at pickup table.")
            ),
            passingThresholdPercent = 100
        ),
        TrainingModuleDefinition(
            title = "Drive Thru Cashiering",
            categoryName = "Drive Thru Operations",
            items = listOf(
                TrainingModuleItem("Drive Thru", "1. Greet customer warmly through headset / window."),
                TrainingModuleItem("Drive Thru", "2. Take order accurately & repeat order to customer for verification."),
                TrainingModuleItem("Drive Thru", "3. Announce total bill clearly & request payment."),
                TrainingModuleItem("Drive Thru", "4. Process payment, issue official receipt & exact change."),
                TrainingModuleItem("Drive Thru", "5. Hand over complete food order with condiments and napkins."),
                TrainingModuleItem("Drive Thru", "6. Thank customer and invite them to return.")
            ),
            passingThresholdPercent = 100
        )
    )
}
