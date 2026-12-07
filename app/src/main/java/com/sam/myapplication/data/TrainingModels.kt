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

    val fryerModules = listOf(
        TrainingModuleDefinition(
            title = "Fryer Sanitizing & Operating Procedure",
            categoryName = "Fryer Operations",
            items = listOf(
                TrainingModuleItem("Sanitizing Procedure", "1. Prepare cleaning tools and chemicals: Yellow Towel and Sanitizing Solution."),
                TrainingModuleItem("Sanitizing Procedure", "2. Ensure the unit is switched OFF and unplugged."),
                TrainingModuleItem("Sanitizing Procedure", "3. Wipe surface of Fryer with Yellow Towel dipped in Sanitizing Solution."),
                TrainingModuleItem("Sanitizing Procedure", "4. Unit is sanitized and ready to use."),
                TrainingModuleItem("Operating Procedure", "1. Ensure cooking oil is at the correct level marking."),
                TrainingModuleItem("Operating Procedure", "2. Open gas line and switch ON gas valve of Fryer."),
                TrainingModuleItem("Operating Procedure", "3. Plug in unit to power source and turn ON main power switch."),
                TrainingModuleItem("Operating Procedure", "4. Verify OFF is displayed on the control board."),
                TrainingModuleItem("Operating Procedure", "5. Press ON/OFF button to turn ON Fryer heater."),
                TrainingModuleItem("Operating Procedure", "6. Allow 30 minutes preheating time until oil reaches target temperature.")
            ),
            passingThresholdPercent = 70
        ),
        TrainingModuleDefinition(
            title = "Over Head Warmer (OHW)",
            categoryName = "Warmer Operations",
            items = listOf(
                TrainingModuleItem("Sanitizing Procedure", "1. Prepare cleaning tools and chemicals."),
                TrainingModuleItem("Sanitizing Procedure", "2. Ensure OHW unit is switched OFF."),
                TrainingModuleItem("Sanitizing Procedure", "3. Spray APC on overhead warmer shelves and stainless steel surfaces, wipe with Yellow Towel."),
                TrainingModuleItem("Sanitizing Procedure", "4. Unit is clean and ready for preheating."),
                TrainingModuleItem("Operating Procedure", "1. Switch ON the OHW unit."),
                TrainingModuleItem("Operating Procedure", "2. Turn temperature knob to #6 setting and preheat for 45 minutes."),
                TrainingModuleItem("Operating Procedure", "3. Unit is ready for holding fried products after 45 mins."),
                TrainingModuleItem("Closing Procedure", "1. Remove remaining Left Over (LO) products from warmer."),
                TrainingModuleItem("Closing Procedure", "2. Turn OFF switch and set knob to 0."),
                TrainingModuleItem("Closing Procedure", "3. Allow unit to cool down for at least 30 minutes."),
                TrainingModuleItem("Closing Procedure", "4. Clean stainless surface using Green Towel soaked in Klin 365 solution."),
                TrainingModuleItem("Closing Procedure", "5. Spray APS food contact sanitizer on shelves and wipe evenly with Yellow Towel.")
            ),
            passingThresholdPercent = 70
        ),
        TrainingModuleDefinition(
            title = "Cooking of Gravy Sauce",
            categoryName = "Gravy Preparation",
            items = listOf(
                TrainingModuleItem("Process", "1. Prepare tools and utensils needed (Weighing scale, Graduated pitcher, Wire whisk, Stock pot #20)."),
                TrainingModuleItem("Process", "2. Get gravy powder pack and check expiry date."),
                TrainingModuleItem("Process", "3. Partially cut foil pouch using clean kitchen shear."),
                TrainingModuleItem("Process", "4. Measure 100g Gravy powder per batch using weighing scale into 5x4 food keeper."),
                TrainingModuleItem("Process", "5. Portion 900g Filtered Water per batch using graduated pitcher."),
                TrainingModuleItem("Process", "6. Store open gravy powder in clean food keeper (Staging time: DO + 3 days)."),
                TrainingModuleItem("Process", "7. Transfer measured filtered water to stock pot #20, add gravy powder, mix thoroughly with wire whisk."),
                TrainingModuleItem("Process", "8. Transfer stock pot to Low Pressure Burner."),
                TrainingModuleItem("Process", "9. Set Kitchen Timer to 5 minutes."),
                TrainingModuleItem("Process", "10. Turn burner flame to High setting."),
                TrainingModuleItem("Process", "11. Stir consistently to achieve correct sauce consistency."),
                TrainingModuleItem("Process", "12. Turn off flame when timer rings. Transfer to gravy dispenser thermopot (Holding: 70°C, Serving: 60°C).")
            ),
            passingThresholdPercent = 100
        ),
        TrainingModuleDefinition(
            title = "Chinese-Style Fried Chicken (CSFC)",
            categoryName = "Chicken Breading & Frying",
            items = listOf(
                TrainingModuleItem("Equipment & Tools", "1. Prepare tools: Long halo spoon, 1/6x4 stainless food pan, mixing bowl, wire whisk, weighing scale, red food tongs, colander, thermometer."),
                TrainingModuleItem("Ingredient Prep", "1. Prepare Chickenbatter mix for Dry Coating (70g per 10 pcs batch, 350g for 50 pcs)."),
                TrainingModuleItem("Ingredient Prep", "2. Prepare Wet Coating mixture (Filtered water & Chickenbatter mix according to batch guide)."),
                TrainingModuleItem("Preparation Procedure", "1. Drain thawed chicken thoroughly in colander."),
                TrainingModuleItem("Preparation Procedure", "2. Dip chicken in wet coating mixture, drain excess."),
                TrainingModuleItem("Preparation Procedure", "3. Toss in dry coating mixture evenly for full coverage."),
                TrainingModuleItem("Preparation Procedure", "4. Carefully drop chicken into Fryer at 350°F (177°C)."),
                TrainingModuleItem("Preparation Procedure", "5. Set fryer timer according to batch size and stir gently."),
                TrainingModuleItem("Preparation Procedure", "6. Lift basket when timer rings, drain oil for 10 seconds, transfer to OHW warmer (Holding time: 45 mins).")
            ),
            passingThresholdPercent = 70
        )
    )

    val noodleModules = listOf(
        TrainingModuleDefinition(
            title = "Under Counter Ref (UCR)",
            categoryName = "UCR Operations",
            items = listOf(
                TrainingModuleItem("Sanitizing Procedure", "1. Prepare cleaning tools & chemicals (Sanitizing solution and Yellow Towel)."),
                TrainingModuleItem("Sanitizing Procedure", "2. Ensure unit is unplugged and remove shelves."),
                TrainingModuleItem("Sanitizing Procedure", "3. Spray sanitizing solution inside UCR and evaporator, wipe with Yellow Towel."),
                TrainingModuleItem("Sanitizing Procedure", "4. Spray shelves and door gasket, wipe clean and reinstall."),
                TrainingModuleItem("Sanitizing Procedure", "5. Spray exterior surface of UCR and wipe with Yellow Towel."),
                TrainingModuleItem("Operating Procedure", "1. Plug unit into power source."),
                TrainingModuleItem("Operating Procedure", "2. Digital control illuminates and displays actual temperature."),
                TrainingModuleItem("Operating Procedure", "3. Ensure pan rail and cabinet doors are closed properly."),
                TrainingModuleItem("Operating Procedure", "4. Verify holding temperature is within 1°C to 4°C range.")
            ),
            passingThresholdPercent = 70
        ),
        TrainingModuleDefinition(
            title = "Beef Warmer Operations",
            categoryName = "Beef Warmer",
            items = listOf(
                TrainingModuleItem("Sanitizing Procedure", "1. Prepare cleaning tools & chemicals."),
                TrainingModuleItem("Sanitizing Procedure", "2. Ensure unit is OFF and unplugged."),
                TrainingModuleItem("Sanitizing Procedure", "3. Spray sanitizing solution inside and outside, wipe with Yellow Towel."),
                TrainingModuleItem("Operating Procedure", "1. Fill Beef Warmer with clean water up to the water level marking."),
                TrainingModuleItem("Operating Procedure", "2. Plug unit into power source."),
                TrainingModuleItem("Operating Procedure", "3. Insert 1/3 Amber food pan, turn ON unit (Preheat: 30 mins, Water Temp: 93°C - 97°C)."),
                TrainingModuleItem("Operating Procedure", "4. Unit is ready for holding beef toppings.")
            ),
            passingThresholdPercent = 70
        ),
        TrainingModuleDefinition(
            title = "Soup & Noodle Cooking Procedure",
            categoryName = "Noodle Station SOP",
            items = listOf(
                TrainingModuleItem("Soup Boiler", "1. Fill Soup Boiler with clean water, turn ON burner, bring to boil."),
                TrainingModuleItem("Soup Boiler", "2. Prepare Beef Soup Base / Pork Soup Base according to standard recipe."),
                TrainingModuleItem("Soup Boiler", "3. Maintain soup temperature at 85°C - 90°C."),
                TrainingModuleItem("Noodle Preparation", "1. Prepare fresh Mami noodles and check expiration date."),
                TrainingModuleItem("Noodle Preparation", "2. Portion noodles accurately per order."),
                TrainingModuleItem("Noodle Preparation", "3. Blanch noodles in Noodle Boiler for exact required seconds."),
                TrainingModuleItem("Assembly & Serving", "1. Place cooked noodles in clean Mami bowl."),
                TrainingModuleItem("Assembly & Serving", "2. Add required toppings (Beef Cubes, Wonton balls, Pechay Baguio, Spring Onion, Leeks)."),
                TrainingModuleItem("Assembly & Serving", "3. Pour hot soup base to specified fill line."),
                TrainingModuleItem("Assembly & Serving", "4. Serve immediately hot and fresh.")
            ),
            passingThresholdPercent = 70
        )
    )

    fun getModulesForStation(stationName: String?): List<TrainingModuleDefinition> {
        val clean = stationName?.trim()?.lowercase() ?: "cashier"
        if (clean.contains("cashier") || clean == "ca") {
            return modules
        }
        if (clean.contains("fryer") || clean.contains("fry")) {
            return fryerModules
        }
        if (clean.contains("noodle") || clean.contains("mami")) {
            return noodleModules
        }

        val title = stationName?.trim()?.ifBlank { "Station" } ?: "Station"
        return listOf(
            TrainingModuleDefinition(
                title = "$title Equipment & Setup",
                categoryName = "$title Preparation",
                items = listOf(
                    TrainingModuleItem("$title Equipment", "1. Prepare and inspect all station equipment and tools."),
                    TrainingModuleItem("$title Equipment", "2. Clean and sanitize all working surfaces and utensils."),
                    TrainingModuleItem("$title Equipment", "3. Stock up required ingredients, supplies, and packaging."),
                    TrainingModuleItem("$title Equipment", "4. Verify equipment operating temperature and power settings."),
                    TrainingModuleItem("$title Equipment", "5. Station is ready for operation.")
                ),
                passingThresholdPercent = 70
            ),
            TrainingModuleDefinition(
                title = "$title Standard Operating Procedures",
                categoryName = "$title SOP",
                items = listOf(
                    TrainingModuleItem("$title Operations", "1. Receive and verify customer order / ticket accurately."),
                    TrainingModuleItem("$title Operations", "2. Prepare items according to standard recipe, portioning, and quality guidelines."),
                    TrainingModuleItem("$title Operations", "3. Follow food safety, FIFO, and holding time rules."),
                    TrainingModuleItem("$title Operations", "4. Assemble order neatly with complete condiments and utensils."),
                    TrainingModuleItem("$title Operations", "5. Hand over order promptly maintaining high speed of service.")
                ),
                passingThresholdPercent = 70
            ),
            TrainingModuleDefinition(
                title = "$title Sanitation & Maintenance",
                categoryName = "$title Closing & Hygiene",
                items = listOf(
                    TrainingModuleItem("Sanitation", "1. Maintain clean-as-you-go policy throughout shift."),
                    TrainingModuleItem("Sanitation", "2. Perform station mid-shift and closing cleaning procedures."),
                    TrainingModuleItem("Sanitation", "3. Properly store, cover, and label remaining ingredients."),
                    TrainingModuleItem("Sanitation", "4. Turn off and unplug non-essential station equipment."),
                    TrainingModuleItem("Sanitation", "5. Endorse station status to MOD or next shift cashier/crew.")
                ),
                passingThresholdPercent = 70
            )
        )
    }
}
