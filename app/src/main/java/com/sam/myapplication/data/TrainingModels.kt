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
            categoryName = "Counter Cns",
            items = listOf(
                TrainingModuleItem("GRANITE COUNTER", "1. Prepare cleaning tools and chemicals: White Towel, Pink Towel, Spray Bottle with light cleaning solution and another bottle sanitizer red color."),
                TrainingModuleItem("GRANITE COUNTER", "2. Spray all purpose sanitizer on the granite counter and spread evenly using white towel."),
                TrainingModuleItem("GRANITE COUNTER", "3. Air Dry"),
                TrainingModuleItem("POS", "1. Prepare cleaning tools and chemicals."),
                TrainingModuleItem("POS", "2. Spray small amount of Lin 65 on pink towel."),
                TrainingModuleItem("POS", "3. Wipe surface of the POS."),
                TrainingModuleItem("POS", "4. Wipe surface of the POS."),
                TrainingModuleItem("POS", "5. Air dry."),
                TrainingModuleItem("STATION DISPLAY SYSTEM", "1. Turn on the peripheral devices and the server computer located at the manager's office including POS at counter."),
                TrainingModuleItem("STATION DISPLAY SYSTEM", "2. Turn on all station display monitors as well as station printers."),
                TrainingModuleItem("PREPARATION OF T&U, CONDIMENTS & PACKAGING", "1. SET-UP and STARTUP needed equipment"),
                TrainingModuleItem("PREPARATION OF T&U, CONDIMENTS & PACKAGING", "2. PREPARE needed tools and utensils (Round tray, Table Number, Straw Dispenser, Pboxes for utensils & micellaneous items, Food pans for condiments, Tumbler Rack, Tumbler, Thermopot, Ice Tong, Ice tongs, Sauce dish, Shovel Type measuring spoon)."),
                TrainingModuleItem("PREPARATION OF T&U, CONDIMENTS & PACKAGING", "3. Prepare the condiments (Dimsum sauce, Chili Oil, Calamansi, Sweet and sour sauce, Vinegar, Ketchup) and micellaneous items on Pboxes (Disposable spoon, Disposable fork, Disposable Spork, Chopsticks)."),
                TrainingModuleItem("PREPARATION OF T&U, CONDIMENTS & PACKAGING", "4. PLACE secondary packaging on the table: Paper Bags (For Green Stores) Small, Medium, Large and Extra Large | Oxo Plastic Bags (For Non Green Stores) | Paper Bag # 4, # 12, # 16, # 20."),
                TrainingModuleItem("PREPARATION OF T&U, CONDIMENTS & PACKAGING", "5. The Counter Station is now ready to use.")
            ),
            passingThresholdPercent = 70
        ),
        TrainingModuleDefinition(
            title = "Receiving & Endorsing Funds (POS Operations)",
            categoryName = "Receiving of funds",
            items = listOf(
                TrainingModuleItem("Receiving Of Cash Funds", "1. Cashier (CA) to RECEIVE 'Add Loan' also known as Money Cash Fund (MCF) from MOD."),
                TrainingModuleItem("Receiving Of Cash Funds", "2. SIGN Add loan endorsement logbook."),
                TrainingModuleItem("Receiving Of Cash Funds", "3. WITNESS the amount entered by MOD in the POS."),
                TrainingModuleItem("Receiving Of Cash Funds", "4. KEEP MOD's Add loan receipt."),
                TrainingModuleItem("Receiving Of Cash Funds", "5. PLACE the funds inside the Cash Register."),
                TrainingModuleItem("SIGNING-IN ON THE POS", "1. If POS is signed on, CA to enter his/her code."),
                TrainingModuleItem("SIGNING-IN ON THE POS", "2. CA to use his/her own swipe card to enter password."),
                TrainingModuleItem("SIGNING-IN ON THE POS", "3. Start entering transaction by pressing the DINE-IN button."),
                TrainingModuleItem("ENDORSING CASH FUNDS AND SALES TO MOD", "1. PERFORM CA Break and RETURN cash fund and sales to MOD."),
                TrainingModuleItem("ENDORSING CASH FUNDS AND SALES TO MOD", "2. CA to ACCOMPLISH sales breakdown form and endorse it to MOD."),
                TrainingModuleItem("ENDORSING CASH FUNDS AND SALES TO MOD", "3. CA to witness dropping of sales."),
                TrainingModuleItem("ENDORSING CASH FUNDS AND SALES TO MOD", "4. CA to sign Daily Cash Position Report (DCPR) prepared by MOD"),
                TrainingModuleItem("CLEANING AND SANITIZING OF COUNTER AREA (GRANITE)", "1. Prepare cleaning tools and chemicals."),
                TrainingModuleItem("CLEANING AND SANITIZING OF COUNTER AREA (GRANITE)", "2. Remove tools and utensils found in counter except table top equipment (i.e. POS, Soda and Ice Tea Dispenser)."),
                TrainingModuleItem("CLEANING AND SANITIZING OF COUNTER AREA (GRANITE)", "3. Spray APC cleaning solution on the counter."),
                TrainingModuleItem("CLEANING AND SANITIZING OF COUNTER AREA (GRANITE)", "4. Wipe and clean the surface of the granite counter including the underneath surface using pink towel."),
                TrainingModuleItem("CLEANING AND SANITIZING OF COUNTER AREA (GRANITE)", "5. Spray Quat Non-Food contact Solution on the granite counter and spread evenly using white towel."),
                TrainingModuleItem("CLEANING AND SANITIZING OF COUNTER AREA (GRANITE)", "6. Air Dry"),
                TrainingModuleItem("CLEANING AND SANITIZING OF COUNTER AREA (POS AND PRINTER)", "1. Prepare cleaning tools and chemicals."),
                TrainingModuleItem("CLEANING AND SANITIZING OF COUNTER AREA (POS AND PRINTER)", "2. Spray small amount of APC light on Pink towel."),
                TrainingModuleItem("CLEANING AND SANITIZING OF COUNTER AREA (POS AND PRINTER)", "3. Wipe surface of POS"),
                TrainingModuleItem("CLEANING AND SANITIZING OF COUNTER AREA (POS AND PRINTER)", "4. Air Dry")
            ),
            passingThresholdPercent = 70
        ),
        TrainingModuleDefinition(
            title = "Dine -In Order Processing",
            categoryName = "Dine -In",
            items = listOf(
                TrainingModuleItem("ORDER PROCESSING", "1. Smile, Greet & Wave to the customer sincerely"),
                TrainingModuleItem("ORDER PROCESSING", "2. Do suggestive selling and take the order accurately"),
                TrainingModuleItem("ORDER PROCESSING", "3. Punch the order."),
                TrainingModuleItem("ORDER PROCESSING", "4. Apply discount and state the total amount."),
                TrainingModuleItem("ORDER PROCESSING", "5. Receive & punch the payment."),
                TrainingModuleItem("ORDER PROCESSING", "6. Give receipt, table number, and change, if applicable."),
                TrainingModuleItem("ORDER PROCESSING", "7. Thank the customer and ask to wait for their order")
            ),
            passingThresholdPercent = 70
        ),
        TrainingModuleDefinition(
            title = "Take out booth Order Taking",
            categoryName = "Take out booth",
            items = listOf(
                TrainingModuleItem("Order Taking", "1. Greet the customer with a 'smiling eyes' (Ensure that all safety and social distancing requirements are met before operating the takeout booth. Ordertaker should wear face mask while in the takeout booth)."),
                TrainingModuleItem("Order Taking", "2. Suggest products and take the order accurately"),
                TrainingModuleItem("Order Taking", "3. Calculate the total amount and request the customer to place the payment on the Plastic Container."),
                TrainingModuleItem("Order Taking", "4. Write down final orders in the manual OR with the price per product and total amount."),
                TrainingModuleItem("Order Taking", "5. Give change and issue the white copy of the manual OR."),
                TrainingModuleItem("Order Taking", "6. Thank the customer & give table number."),
                TrainingModuleItem("Order Taking", "7. Provide promise time and advise them to wait and claim their order at the pickup table beside the booth.")
            ),
            passingThresholdPercent = 70
        )
    )

    val fryerModules = listOf(
        TrainingModuleDefinition(
            title = "Fryer Sanitizing & Operating Procedure",
            categoryName = "Fryer SOP",
            items = listOf(
                TrainingModuleItem("Sanitizing Procedure", "1. I-handa ang Cleaning Tools at Chemicals na kailangan."),
                TrainingModuleItem("Sanitizing Procedure", "2. Make sure naka OFF ang unit."),
                TrainingModuleItem("Sanitizing Procedure", "3. Punasan ng Yellow Towel dipped in Sanitizing Solution ang surface ng fryer."),
                TrainingModuleItem("Sanitizing Procedure", "4. Ready to use"),
                TrainingModuleItem("Operating Procedure", "1. Siguraduhin na nasa tamang Level ang Cooking Oil."),
                TrainingModuleItem("Operating Procedure", "2. Buksan ang gas Line at switch ON ang gas valve ng Fryer"),
                TrainingModuleItem("Operating Procedure", "3. Plug-in ang unit sa power source at turn ON ang Main switch"),
                TrainingModuleItem("Operating Procedure", "4. Dapat makita ang OFF sa control board."),
                TrainingModuleItem("Operating Procedure", "5. Push ang ON/OFF button para mag Turn ON ang Fryer"),
                TrainingModuleItem("Operating Procedure", "6. After 30 mins, ready to use na ang Fryer")
            ),
            passingThresholdPercent = 70
        ),
        TrainingModuleDefinition(
            title = "Over Head Warmer (OHW)",
            categoryName = "OHW Operations & Closing",
            items = listOf(
                TrainingModuleItem("Sanitizing Procedure", "1. I-handa ang Cleaning Tools at Chemicals na kailangan."),
                TrainingModuleItem("Sanitizing Procedure", "2. Make sure naka OFF ang unit."),
                TrainingModuleItem("Sanitizing Procedure", "3. Magspray ng APS sa overhead warmer shelves and stainless steel at punasan gamit ang yellow towel."),
                TrainingModuleItem("Sanitizing Procedure", "4. Ang unit ay ready ng gamitin"),
                TrainingModuleItem("Operating Procedure", "1. I-switch ON ang unit."),
                TrainingModuleItem("Operating Procedure", "2. Turn ang knob sa #6 setting. I-Preheat ng 45 minutes."),
                TrainingModuleItem("Operating Procedure", "3. After 45 minutes pwede ng gamitin ang unit"),
                TrainingModuleItem("Closing Procedure", "1. Alisin ang mga product na LO sa warmer."),
                TrainingModuleItem("Closing Procedure", "2. Turn off ang switch at ilagay ang knob sa 0"),
                TrainingModuleItem("Closing Procedure", "3. Prepare ang cleaning tool at chemicals na gagamitin."),
                TrainingModuleItem("Closing Procedure", "4. Cool down ang unit for at least 30 minutes."),
                TrainingModuleItem("Closing Procedure", "5. Linis ang stainless steel surface gamit ang green towel at isoak sa Klin 365 light cleaning solution."),
                TrainingModuleItem("Closing Procedure", "6. Magspray ng APS food contact solution sa Overhead shelves and other stainless surface, i-wipe sa buong surface evenly."),
                TrainingModuleItem("Closing Procedure", "7. Ang unit ay ready ng gamitin.")
            ),
            passingThresholdPercent = 70
        ),
        TrainingModuleDefinition(
            title = "Cooking of Gravy Sauce",
            categoryName = "Gravy Sauce SOP",
            items = listOf(
                TrainingModuleItem("Process", "1. I-handa ang tool and utensils na gagamitin."),
                TrainingModuleItem("Process", "2. Kumuha ng gravy na gagamitin at i-check ang expiry date."),
                TrainingModuleItem("Process", "3. Partially cut ang foil gamit ang malinis na kitchen shear."),
                TrainingModuleItem("Process", "4. Magportion ng gravy gamit ang weighing scale. Gumamit ng malinis na 5x4 food keeper para sa paglalagyan."),
                TrainingModuleItem("Process", "5. Magportion ng filtered water gamit ang graduated pitcher."),
                TrainingModuleItem("Portioning Guide", "Gravy powder - 100g | Filtered water - 900g (Portioning for 1 batch)"),
                TrainingModuleItem("Process", "6. I-roll down ang open pack na gravy powder at ilagay sa clean and sanitized na food keeper. Staging time: DO + 3 days"),
                TrainingModuleItem("Process", "7. I-transfer ang na-measured na filtered water sa stock pot #20. Ilagay ang naka-portion na gravy powder at i-mix gamit ang wire whisk. Siguraduhin na-mix ng mabuti bago lutuin."),
                TrainingModuleItem("Process", "8. I-transfer ang stock pot #20 sa Low pressure burner."),
                TrainingModuleItem("Process", "9. Set Kitchen timer to 5 minutes."),
                TrainingModuleItem("Process", "10. Turn on sa high ang knob ng Low Pressure Burner."),
                TrainingModuleItem("Process", "11. Stir consistently para maachieve ang consistency."),
                TrainingModuleItem("Process", "12. Turn off ang flame when timer rings. Transfer sa gravy dispenser of thermopot. Ready for Holding (Staging: 2 hours, Holding Temp: 70°C, Serving Temp: 60°C)."),
                TrainingModuleItem("Process", "13. I-record sa staging time monitoring chart.")
            ),
            passingThresholdPercent = 70
        ),
        TrainingModuleDefinition(
            title = "Chinese-Style Fried Chicken (CSFC)",
            categoryName = "CSFC Preparation & Frying",
            items = listOf(
                TrainingModuleItem("Equipment & Tools", "1. Halo long spoon, 1/6x4 stainless food pan, stainless mixing bowl, wire whisk, digital weighing scale, red food tongs, colander, thermometer, 5x4 food keeper, 10x7 food keeper, stock pot #20, heavy duty stainless food turner, fryer, low pressure burner."),
                TrainingModuleItem("Dry Coating Portioning", "10 pcs: 70g battermix (1 batch) | 50 pcs: 350g (5 batches) | 100 pcs: 750g (10 batches) | 150 pcs: 1050g (15 batches) | 200 pcs: 1400g (20 batches)"),
                TrainingModuleItem("Wet Coating Portioning", "1-2 pcs: 65ml water, 40g battermix | 3-4 pcs: 105ml water, 65g battermix | 5-6 pcs: 140ml water, 90g battermix | 7-8 pcs: 125ml water, 115g battermix | 9-10 pcs: 225ml water, 140g battermix | 16 pcs: 350ml water, 230g battermix | 20 pcs: 450ml water, 280g battermix | 40 pcs: 900ml water, 560g battermix"),
                TrainingModuleItem("Dry Coating Prep", "1. Kumuha ng malinis at na-sanitize na tools at calibrated digital weighing scale (13x10 food keeper, 1/2 cup, stock pot #20)."),
                TrainingModuleItem("Dry Coating Prep", "2. Weigh required quantity during shift. Cover and stage at room temp (Secondary shelf life: Time Portion + 16 hours RT)."),
                TrainingModuleItem("Dry Coating Prep", "3. Lagay ang food keeper sa lower shelves ng marinating table."),
                TrainingModuleItem("Dry Coating Prep", "4. Indicate lapsing time ng Dry breading on monitoring chart sa station."),
                TrainingModuleItem("Shifting Procedure", "1. Shifting is done before peak or after, or after coating 50 pcs of marinated chicken."),
                TrainingModuleItem("Shifting Procedure", "2. Carefully pour used dry breading in a clean and sanitized Strainer. SHAKE sifter to separate lumps. COVER food keeper with lid."),
                TrainingModuleItem("Wet Coating Prep", "1. GET needed clean and sanitized tools (bouncer cup, stainless bowl, wire whisk, pre-portioned battermix). PLACE on marinating table."),
                TrainingModuleItem("Wet Coating Prep", "2. PORTION required filtered water using bouncer cup, POUR to stainless bowl, TRANSFER pre-portioned Chicken Batter Mix, STIR evenly using Wire Whisk. Immediately use wet Battermix (AVOID staging)."),
                TrainingModuleItem("Coating Procedure", "1. GET properly thawed Marinated Chicken inside chiller (Thawed temp: 2-4°C / 35-39°F). GET pre-portioned dry breading."),
                TrainingModuleItem("Coating Procedure", "2. LAY 4 pieces marinated chicken on dry breading. FOLD in dry breading twice or until each side is fully coated. ENSURE all parts are covered."),
                TrainingModuleItem("Coating Procedure", "3. SHAKE dry breaded chicken to remove excess Battermix. TRANSFER to 13x10 food keeper. Ready for wet battering."),
                TrainingModuleItem("Frying Procedure", "1. CHECK fryer condition if ready (Oil Temp: 177°C). GET dry breaded chicken, dip/coat in batter mix dilution, drip excess batter for 3-5 seconds."),
                TrainingModuleItem("Frying Procedure", "2. DROP battered chicken in fryer using BASKET-DOWN position (BACK-MID-FRONT method). SPLIT VAT: 10 PCS each basket; FULL VAT: 16 PCS each basket (32 PCS)."),
                TrainingModuleItem("Frying Procedure", "3. PRESS designated keypad. SHAKE basket when alarm sounds, CAREFULLY SEPARATE chicken using red food tong."),
                TrainingModuleItem("Frying Procedure", "4. Immediately LIFT fry basket and DRAIN excess oil for 30 seconds once timer rings. Check cooked Temp: At least 90°C."),
                TrainingModuleItem("Frying Procedure", "5. TRANSFER Chinese Style Fried Chicken to OHW/FSW (Ensure 1-layer loading, NO stacking). RECORD end of staging time in monitoring chart.")
            ),
            passingThresholdPercent = 70
        ),
        TrainingModuleDefinition(
            title = "Marinated Sliced Pork (SSP)",
            categoryName = "SSP Preparation & Frying",
            items = listOf(
                TrainingModuleItem("Thawing", "1. Kumuha ng frozen marinated pork slice sa chiller. Ilagay sa 10x7 food keeper at ilipat sa chiller."),
                TrainingModuleItem("Thawing", "2. I-thaw for 12 hours sa chiller (Secondary shelf life: DT + 1 day unopened thawed)."),
                TrainingModuleItem("Thawing", "3. After thawing pwede ng i-marinate."),
                TrainingModuleItem("Pre-portioning Crunchy Battermix", "1. Prepare all needed ETU. Kumuha ng crunchy battermix sa stockroom, i-check ang CU date."),
                TrainingModuleItem("Pre-portioning Crunchy Battermix", "2. Buksan gamit ang kitchen shear at ilagay sa stock #20. Kumuha ng square portioning cup, ilagay sa weighing scale at i-tare."),
                TrainingModuleItem("Pre-portioning Crunchy Battermix", "3. Magtimbang ng 35g na crunchy battermix. Cover at ilagay sa holding shelves (Staging: Date Portioned + 5 days)."),
                TrainingModuleItem("Dry Coating Portioning", "1. Prepare all needed ETU. Ilagay ang 13x10 food keeper sa weighing scale at i-tare."),
                TrainingModuleItem("Dry Coating Portioning", "2. Mag-weigh ng crunchy battermix na 200g para sa isang pack. Cover at i-stage (Staging time: 8 hours)."),
                TrainingModuleItem("Wet Battering", "1. Dilute crunchy battermix (35g) & filtered water (2 oz using bouncer cup) in 1/6x4 stainless food pan and set aside."),
                TrainingModuleItem("Wet Battering", "2. Get thawed marinated pork slice, transfer in 10x7 food keeper, pour diluted battermix on slice pork chunks and mix."),
                TrainingModuleItem("Wet Battering", "3. Place in chiller and stage for 3 hours."),
                TrainingModuleItem("Dry Coating", "1. Scoop 1 cup of crunchy battermix and place in 10x7 food keeper."),
                TrainingModuleItem("Dry Coating", "2. Get battered pork slice in chiller. Mix and lay each slice on dry battermix then coat and press."),
                TrainingModuleItem("Dry Coating", "3. Place in fry basket and shake to remove excess dry coating."),
                TrainingModuleItem("Frying Sliced Pork", "1. Drop fry basket in marinated vat."),
                TrainingModuleItem("Frying Sliced Pork", "2. Press designated keypad (5 min and 30 secs)."),
                TrainingModuleItem("Frying Sliced Pork", "3. Shake fry basket after 1 minute."),
                TrainingModuleItem("Frying Sliced Pork", "4. When timer rings, lift basket and drain. Check cooked temperature should be 65°C."),
                TrainingModuleItem("Frying Sliced Pork", "5. Transfer in OHW and stage for 20 minutes (Staging Temp: 65°C).")
            ),
            passingThresholdPercent = 70
        ),
        TrainingModuleDefinition(
            title = "Marinated Chicken Chunks (SSC)",
            categoryName = "SSC Preparation & Frying",
            items = listOf(
                TrainingModuleItem("Thawing", "1. Kumuha ng frozen marinated chicken chunks sa chiller. Ilagay sa 10x7 food keeper at ilipat sa chiller."),
                TrainingModuleItem("Thawing", "2. I-thaw for 12 hours sa chiller (Secondary shelf life: DT + 1 day unopened thawed)."),
                TrainingModuleItem("Thawing", "3. After thawing pwede ng i-marinate."),
                TrainingModuleItem("Wet Battering", "1. Dilute chicken battermix (35g) & filtered water (2 oz using bouncer cup) in 1/6x4 stainless food pan and set aside."),
                TrainingModuleItem("Wet Battering", "2. Get thawed chicken chunks and transfer in 10x7 food keeper, pour diluted battermix on chicken chunks and mix."),
                TrainingModuleItem("Wet Battering", "3. Place in chiller and stage for 3 hours."),
                TrainingModuleItem("Dry Coating", "1. Scoop 1 cup of chicken battermix and place in 10x7 food keeper."),
                TrainingModuleItem("Dry Coating", "2. Get battered chicken in chiller, mix and lay chicken chunks on dry battermix then coat and press."),
                TrainingModuleItem("Dry Coating", "3. Place in fry basket and shake to remove excess dry coating."),
                TrainingModuleItem("Frying Chicken Chunks", "1. Drop fry basket in marinated vat."),
                TrainingModuleItem("Frying Chicken Chunks", "2. Fry for 7 minutes. Shake fry basket after 1 minute."),
                TrainingModuleItem("Frying Chicken Chunks", "3. When timer rings, lift basket and drain."),
                TrainingModuleItem("Frying Chicken Chunks", "4. Transfer in OHW and stage for 20 minutes.")
            ),
            passingThresholdPercent = 70
        ),
        TrainingModuleDefinition(
            title = "Frying of Fish Fillet",
            categoryName = "Fish Fillet SOP",
            items = listOf(
                TrainingModuleItem("Frying Procedure", "1. Kumuha ng frozen fish fillet sa freezer at ilipat sa 10x7 food keeper."),
                TrainingModuleItem("Frying Procedure", "2. Ilagay ang Pre-fried fish fillet sa frying basket (Basket UP position, Oil temp: 177°C)."),
                TrainingModuleItem("Frying Procedure", "3. Ilubog sa marinated oil at i-press ang designated keypad button (Cooking time: 1 minute)."),
                TrainingModuleItem("Frying Procedure", "4. When timer rings, lift and hang the basket. I-check ang cooked temperature: At least 90°C."),
                TrainingModuleItem("Frying Procedure", "5. I-check ang internal temperature ng fish fillet: At least 90°C."),
                TrainingModuleItem("Frying Procedure", "6. Staging time: 10 minutes during peak only.")
            ),
            passingThresholdPercent = 70
        ),
        TrainingModuleDefinition(
            title = "Salt and Pepper Pork (SPP)",
            categoryName = "SPP Preparation & Frying",
            items = listOf(
                TrainingModuleItem("Battermix Prep", "1. Kumuha ng needed pre-portioned crunchy battermix (1 pack: 100g battermix, 70g water; 1 order: 15g battermix, 20g water)."),
                TrainingModuleItem("Battermix Prep", "2. Transfer sa 1/6x4 clear food pan, sumukat ng filtered water gamit ang bouncer cup, stir gamit ang halo spoon."),
                TrainingModuleItem("Battermix Prep", "3. Slightly tilt food pan para madaling mahalo, scrape corner to avoid lumps, store in chiller (Staging time: 20 mins)."),
                TrainingModuleItem("Coating Per Batch", "1. Kumuha ng required needed Salt and Pepper Pork meat, buksan gamit ang kitchen shears (properly thawed)."),
                TrainingModuleItem("Coating Per Batch", "2. Transfer content sa Food Keeper, squeeze out buong laman, discard packaging sa trash bin."),
                TrainingModuleItem("Coating Per Batch", "3. Wash & sanitize hands, mix well so every meat is coated properly. Ready for frying."),
                TrainingModuleItem("Coating Per Order", "1. Kumuha ng required quantity of meat from Food Keeper, place in 1/6x4 clear food pan, coat SPP meat pieces, ready for frying."),
                TrainingModuleItem("Frying Procedure", "1. When Marinated oil reaches 177°C, i-drop na ang Salt and Pepper Pork meat per piece (dapat freshly battered)."),
                TrainingModuleItem("Frying Procedure", "2. Press designated keypad, fry, drain, and transfer to station.")
            ),
            passingThresholdPercent = 70
        )
    )

    val noodleModules = listOf(
        TrainingModuleDefinition(
            title = "Under Counter Ref (UCR)",
            categoryName = "UCR Sanitizing, Operating & Closing",
            items = listOf(
                TrainingModuleItem("Sanitizing Procedure", "1. Ihanda ang Cleaning Tools at Chemicals na kailangan. Sanitizing Solution and Yellow Towel."),
                TrainingModuleItem("Sanitizing Procedure", "2. Make sure unplugged ang unit at alisin ang Shelves."),
                TrainingModuleItem("Sanitizing Procedure", "3. Mag spray ng sanitizing solution sa loob ng UCR, kasama ang evaporator at punasan ng Yellow Towel."),
                TrainingModuleItem("Sanitizing Procedure", "4. Spray sanitizing solution sa shelves at door gasket, punasan ng yellow towel at ibalik sa loob ng UCR."),
                TrainingModuleItem("Sanitizing Procedure", "5. Mag spray sa outer part ng UCR at punasan ng Yellow Towel."),
                TrainingModuleItem("Operating Procedure", "1. Plug ang unit sa power source."),
                TrainingModuleItem("Operating Procedure", "2. Mag i-illuminate ang digital control and will display actual temperature."),
                TrainingModuleItem("Operating Procedure", "3. Siguraduhin naka sara ang pan rail at cabinet door ng UCR."),
                TrainingModuleItem("Operating Procedure", "4. Ready to use. (Verify holding temp: 1°C to 4°C)"),
                TrainingModuleItem("Closing Procedure", "1. I-prepare ang mga tools pang linis ng UCR: Green and Yellow Towel, White Scrubbing Pad, APC Light Cleaning Solution, Sanitizing Solution."),
                TrainingModuleItem("Closing Procedure", "2. I-unplug ang unit sa power source. Iwasan i-off sa digital control."),
                TrainingModuleItem("Closing Procedure", "3. Alisin ang shelves at linisin sa dishwashing area."),
                TrainingModuleItem("Closing Procedure", "4. Pre-rinse gamit ang spray water, at linisin gamit ang white scrubbing pad at APC solution."),
                TrainingModuleItem("Closing Procedure", "5. Rinse at mag spray ng sanitizing solution, at punasan ng yellow towel."),
                TrainingModuleItem("Closing Procedure", "6. Linisin ang loob ng UCR gamit ang scrubbing pad with APC Solution, hanggang sa evaporator. Iwasang malagyan ng tubig ang evaporator."),
                TrainingModuleItem("Closing Procedure", "7. Isunod linisin ang door and door gaskets gamit ang scrubbing Pad with APC Light Cleaning Solution."),
                TrainingModuleItem("Closing Procedure", "8. Punasan ang interior surfaces kasama ang evaporator gamit ang Green Towel."),
                TrainingModuleItem("Closing Procedure", "9. Sanitize unit gamit ang Yellow towel with Sanitizing Solution."),
                TrainingModuleItem("Closing Procedure", "10. Linisin ang exterior part gamit ang white scrubbing Pad with APC Solution, at punasan ng Green Towel dipped in APC Light Cleaning Solution."),
                TrainingModuleItem("Closing Procedure", "11. Mag spray ng Sanitizing Solution at punasan ng Yellow Towel ang exterior surface ng UCR."),
                TrainingModuleItem("Closing Procedure", "12. I-assemble ang shelves, patuyuin ng 10 minutes, upang maalis ang cleaning odor."),
                TrainingModuleItem("Closing Procedure", "13. Ready to use.")
            ),
            passingThresholdPercent = 70
        ),
        TrainingModuleDefinition(
            title = "Beef Warmer Operations",
            categoryName = "Beef Warmer SOP",
            items = listOf(
                TrainingModuleItem("Sanitizing Procedure", "1. Ihanda ang Cleaning Tools at Chemicals na kailangan. Sanitizing Solution and Yellow Towel."),
                TrainingModuleItem("Sanitizing Procedure", "2. Make sure naka OFF unit at unplug sa power source."),
                TrainingModuleItem("Sanitizing Procedure", "3. Mag spray ng Sanitizing Solution sa loob at labas ng Beef Warmer at punasan ng yellow towel."),
                TrainingModuleItem("Sanitizing Procedure", "4. Ready to use."),
                TrainingModuleItem("Operating Procedure", "1. Lagyan ng water ang Beef Warmer hanggang sa water level marking."),
                TrainingModuleItem("Operating Procedure", "2. Plugged ang unit sa power source."),
                TrainingModuleItem("Operating Procedure", "3. Lagay ang 1/3 Amber Food pan at i-turn ON ang unit. Preheating Time: 30 mins, Water Temp: 93-97°C."),
                TrainingModuleItem("Operating Procedure", "4. Ready to use."),
                TrainingModuleItem("Closing Procedure", "1. I-switch Off at I-unplug sa power source."),
                TrainingModuleItem("Closing Procedure", "2. Alisin ang 1/3 food pan, palamigin ng 30 mins."),
                TrainingModuleItem("Closing Procedure", "3. Itapon ang laman ng beef warmer sa dishwashing Sink."),
                TrainingModuleItem("Closing Procedure", "4. Wipe using Green towel na may APC Light cleaning solution."),
                TrainingModuleItem("Closing Procedure", "5. Gamit ang sanitizer, magspray sa body ng warmer at punasan gamit ang yellow towel."),
                TrainingModuleItem("Closing Procedure", "6. Ready na uling gamitin ang unit.")
            ),
            passingThresholdPercent = 70
        ),
        TrainingModuleDefinition(
            title = "Soup Boiler Operations",
            categoryName = "Soup Boiler SOP",
            items = listOf(
                TrainingModuleItem("Sanitizing Procedure", "1. Ihanda ang Cleaning Tools at Chemicals na kailangan. Sanitizing Solution and Yellow Towel."),
                TrainingModuleItem("Sanitizing Procedure", "2. Make sure naka OFF unit at unplug."),
                TrainingModuleItem("Sanitizing Procedure", "3. Spray Soup Kettle at Boiler Base ng Sanitizing Solution, at punasan ng Yellow Towel."),
                TrainingModuleItem("Sanitizing Procedure", "4. Ready to use."),
                TrainingModuleItem("Operating Procedure", "1. Make sure na sa thermostat Zero ang Knob. I-plug sa power source."),
                TrainingModuleItem("Operating Procedure", "2. Ensure na ang Sight glass Cap at dispenser assembly ay properly installed at mahigpit."),
                TrainingModuleItem("Operating Procedure", "3. Ready to use."),
                TrainingModuleItem("Closing Procedure", "1. I-switch Off at I-unplug sa power source."),
                TrainingModuleItem("Closing Procedure", "2. I-dispose ang laman at palamigin (Cool down time: 30 mins)."),
                TrainingModuleItem("Closing Procedure", "3. Kalasin at linisin ang Soup Kettle sa Dishwashing sink."),
                TrainingModuleItem("Closing Procedure", "4. Maingat na i-loosen and remove ang mga parts: Level gauge, thermometer, dispenser assembly."),
                TrainingModuleItem("Closing Procedure", "5. Linisin gamit ng APC, scrubbing pad and standard tube brush. Iwasang mabasa ang thermometer."),
                TrainingModuleItem("Closing Procedure", "6. Linisin ang boiler base gamit ang APC at green towel."),
                TrainingModuleItem("Closing Procedure", "7. I-sanitize ang maliliit na parts sa food keeper."),
                TrainingModuleItem("Closing Procedure", "8. Spray sanitizer sa soup kettle, wipe with yellow towel."),
                TrainingModuleItem("Closing Procedure", "9. I-assemble ang dispenser parts at ibalik sa Soup Kettle."),
                TrainingModuleItem("Closing Procedure", "10. I-insert ang glass tube sa level gauge housing at I-screw."),
                TrainingModuleItem("Closing Procedure", "11. Ibalik ang cover at ilagay sa Boiler Base.")
            ),
            passingThresholdPercent = 70
        ),
        TrainingModuleDefinition(
            title = "Noodle Boiler Operations",
            categoryName = "Noodle Boiler SOP",
            items = listOf(
                TrainingModuleItem("Sanitizing Procedure", "1. Ihanda ang Cleaning Tools at Chemicals na kailangan. Sanitizing Solution and Yellow Towel."),
                TrainingModuleItem("Sanitizing Procedure", "2. Make sure naka OFF ang Gas Line."),
                TrainingModuleItem("Sanitizing Procedure", "3. Alisin ang Noodle Strainer Adaptor at mag spray ng sanitizing solution at punasan ng Yellow Towel."),
                TrainingModuleItem("Sanitizing Procedure", "4. Spray Boiler Tank at Stainless Steel Surfaces with Sanitizing Solution at punasan ng yellow towel."),
                TrainingModuleItem("Sanitizing Procedure", "5. Ready to use."),
                TrainingModuleItem("Operating Procedure", "1. Buksan ang Water Valve at lagyan ng sapat na dami ng tubig ang Boiler (35 liters or up to 'Max Level' mark)."),
                TrainingModuleItem("Operating Procedure", "2. Buksan ang Gas Line."),
                TrainingModuleItem("Operating Procedure", "3. Press power switch to ON. May auto ignition ang unit."),
                TrainingModuleItem("Operating Procedure", "4. When water boils, i-set sa holding mode."),
                TrainingModuleItem("Operating Procedure", "5. Ready to use."),
                TrainingModuleItem("Closing Procedure", "1. Close water valve, gas line, at I-OFF ang power switch."),
                TrainingModuleItem("Closing Procedure", "2. I-drain ang water sa stock pot #28."),
                TrainingModuleItem("Closing Procedure", "3. Alisin, hugasan at i-sanitize ang Strainer Adaptor."),
                TrainingModuleItem("Closing Procedure", "4. I-rinse ang boiler tank with water, then i-sanitize."),
                TrainingModuleItem("Closing Procedure", "5. Ibalik ang Strainer Adaptor, ready to use.")
            ),
            passingThresholdPercent = 70
        ),
        TrainingModuleDefinition(
            title = "Beef Soup Base & Beef Cubes Preparation",
            categoryName = "Beef Soup & Cubes SOP",
            items = listOf(
                TrainingModuleItem("Beef Soup Base Prep", "1. Prepare all needed TNU and materials (Weighing scale, 5x4 food keeper, Wire whisk, Camb square, 10x7 food keeper, Soup boiler, Kitchen timer)."),
                TrainingModuleItem("Beef Soup Base Prep", "2. Portioning: Filtered Water: 5.35 kg | Beef Stock: 1 pack | Mami Premix: 100g (Per 1 batch)."),
                TrainingModuleItem("Beef Soup Base Prep", "3. Measure and pour required Filtered water in soup boiler, add required beef stock."),
                TrainingModuleItem("Beef Soup Base Prep", "4. Turn setting to High setting temperature (Approximate boiling time: 20 minutes)."),
                TrainingModuleItem("Beef Soup Base Prep", "5. Gradually add Mami Premix while stirring with wire whisk. Let it boil, start countdown timer for 2 minutes."),
                TrainingModuleItem("Beef Soup Base Prep", "6. Switch soup boiler knob to setting #2 (Staging time: 5 hours, Holding Temp: At least 90°C)."),
                TrainingModuleItem("Beef Cubes Thawing & Boiling", "1. Kumuha ng beef cubes sa freezer, ilagay sa 13x10 food keeper (Max stacking height: 3 packs)."),
                TrainingModuleItem("Beef Cubes Thawing & Boiling", "2. Ilipat sa chiller at i-thaw for 15 hours (Secondary Shelf life: Date open + 24 hours)."),
                TrainingModuleItem("Beef Cubes Thawing & Boiling", "3. Prepare ETU (Hard casserole #13, Heavy Duty food turner, Timer, 1/2 x 4 amber food pan, Kitchen shears)."),
                TrainingModuleItem("Beef Cubes Thawing & Boiling", "4. Kumuha ng casserole #13, ilagay sa low-pressure burner, buksan ang thawed beef cubes gamit kitchen shears, isalin at open burner high flame."),
                TrainingModuleItem("Beef Cubes Thawing & Boiling", "5. When mixture boils, start timer for 2 minutes. When timer rings, stir and turn off flame."),
                TrainingModuleItem("Beef Cubes Thawing & Boiling", "6. Transfer in food pan at ilagay sa beef warmer (Staging time: 4 hours).")
            ),
            passingThresholdPercent = 70
        ),
        TrainingModuleDefinition(
            title = "Pork Soup Base (Non-ASF & ASF)",
            categoryName = "Pork Soup Base SOP",
            items = listOf(
                TrainingModuleItem("Pork Soup Base Prep", "1. Prepare all needed ingredients: Filtered Water (2.5 kg for Non-ASF / 2.75 kg for ASF), Pork/Beef Stock (1 pack), Mami Premix (70g)."),
                TrainingModuleItem("Pork Soup Base Prep", "2. Weigh required ingredients to be used."),
                TrainingModuleItem("Pork Soup Base Prep", "3. Paghaluin ang ingredients sa soup boiler at pakuluin (Knob sa High setting or #6)."),
                TrainingModuleItem("Pork Soup Base Prep", "4. Boiling time: 10 mins (1/2 pack), 20 mins (1 pack), 30 mins (3-4 packs)."),
                TrainingModuleItem("Pork Soup Base Prep", "5. Pagboil ng mixture, add Mami premix habang hinahalo ng wire whisk for 30 seconds. Cover. Let it boil for 2 minutes."),
                TrainingModuleItem("Pork Soup Base Prep", "6. I-lower ang setting ng soup boiler sa #2 (Staging Temperature: 90 to 95°C, Staging time: 4 hours in soup boiler).")
            ),
            passingThresholdPercent = 70
        ),
        TrainingModuleDefinition(
            title = "Noodles Preparation & Thawing",
            categoryName = "Noodles Preparation SOP",
            items = listOf(
                TrainingModuleItem("Fresh Noodles Thawing", "1. Get enough quantity of frozen fresh noodles from freezer."),
                TrainingModuleItem("Fresh Noodles Thawing", "2. Place frozen fresh noodles in 13x10 food keeper (2 packs capacity per food keeper)."),
                TrainingModuleItem("Fresh Noodles Thawing", "3. Place 13x10 food keeper in UCR or chiller to thaw."),
                TrainingModuleItem("Fresh Noodles Thawing", "4. Thawing time: 7 hours (Secondary shelf life: 19 hours including thawing time)."),
                TrainingModuleItem("Fresh Noodles Preportioning", "1. Prepare all noodles, tools and utensils (Fresh noodles, Stainless Tray, Round cup for large, Regular cup, 10x7 food keeper, Weighing scale, Kitchen Shear)."),
                TrainingModuleItem("Fresh Noodles Preportioning", "2. Open thawed fresh noodles, transfer to stainless tray and loosen."),
                TrainingModuleItem("Fresh Noodles Preportioning", "3. Place portioning cup in weighing scale and weigh fresh noodles: Regular = 55g | Large = 100g."),
                TrainingModuleItem("Fresh Noodles Preportioning", "4. Place portioned noodles in 10x7 food keeper (Capacity: 6 portioning cups or 6 orders)."),
                TrainingModuleItem("Fresh Noodles Preportioning", "5. Staging time: 8 hours in UCR.")
            ),
            passingThresholdPercent = 70
        )
    )

    val backupModules = listOf(
        TrainingModuleDefinition(
            title = "Steamed Rice & Chao Fan Rice",
            categoryName = "Backup - Rice Preparation",
            items = listOf(
                TrainingModuleItem("Steaming of Plain Rice", "1. Weigh rice grain. (1.5 kg)"),
                TrainingModuleItem("Steaming of Plain Rice", "2. Wash rice grains. (Once)"),
                TrainingModuleItem("Steaming of Plain Rice", "3. Strain rice grains. (Once)"),
                TrainingModuleItem("Steaming of Plain Rice", "4. Add filtered water. Total weight. Supplier (4.3 Kg for PR / 4.4 kg for NL)"),
                TrainingModuleItem("Steaming of Plain Rice", "5. Load in steamer. (100°C)"),
                TrainingModuleItem("Steaming of Plain Rice", "6. Steam for 40 mins. (90°C)"),
                TrainingModuleItem("Steaming of Plain Rice", "7. Unload rice in steamer."),
                TrainingModuleItem("Steaming of Plain Rice", "8. Loosen rice."),
                TrainingModuleItem("Steaming of Plain Rice", "9. Transfer in Warmer. Tiger warmer or rice warmer. (2 hours)"),
                TrainingModuleItem("Steaming of Chao Fan Rice", "1. Weigh rice grain. (2 kg)"),
                TrainingModuleItem("Steaming of Chao Fan Rice", "2. Wash rice grains. (Twice)"),
                TrainingModuleItem("Steaming of Chao Fan Rice", "3. Strain rice grains. (Twice)"),
                TrainingModuleItem("Steaming of Chao Fan Rice", "4. Add filtered water. Total weight. (4.6 Kg) and add 2 tsp diluted egg yellow food color"),
                TrainingModuleItem("Steaming of Chao Fan Rice", "5. Load in steamer. (100°C)"),
                TrainingModuleItem("Steaming of Chao Fan Rice", "6. Steam for 40 mins. (90°C)"),
                TrainingModuleItem("Steaming of Chao Fan Rice", "7. Unload rice in steamer."),
                TrainingModuleItem("Steaming of Chao Fan Rice", "8. Loosen rice."),
                TrainingModuleItem("Steaming of Chao Fan Rice", "9. Transfer in Warmer. Tiger warmer or rice warmer. (4 hours)")
            ),
            passingThresholdPercent = 70
        ),
        TrainingModuleDefinition(
            title = "Vegetable & Fresh Egg Sanitization",
            categoryName = "Backup - Sanitization SOP",
            items = listOf(
                TrainingModuleItem("Sanitizing Solution (Veg)", "1. Prepare all the tools and chemicals needed."),
                TrainingModuleItem("Sanitizing Solution (Veg)", "2. Measure 8 liters of water using camsquare and/or graduated pitcher then pour into white soaking container."),
                TrainingModuleItem("Sanitizing Solution (Veg)", "3. Dispense 4 full pumps of Chlorinex into white soaking container with water. Concentration: 50ppm."),
                TrainingModuleItem("Sanitizing Solution (Veg)", "4. Mix the diluted solution."),
                TrainingModuleItem("Sanitizing Solution (Veg)", "5. Take a chemical test strip and dip the end to the chemical solution."),
                TrainingModuleItem("Sanitizing Solution (Veg)", "6. Check if the resulting color of the test strip matches the chlorine concentration of 50ppm."),
                TrainingModuleItem("Sanitizing Solution (Veg)", "7. Chemical is now ready for use. Staging time of solution: 4 hours if covered."),
                TrainingModuleItem("Fresh Egg Sanitizing", "1. I-handa ang mga gagamitin sa pag sanitized ng fresh egg."),
                TrainingModuleItem("Fresh Egg Sanitizing", "2. Mag weigh ng 9.5 liters ng water at ilagay sa white plastic container."),
                TrainingModuleItem("Fresh Egg Sanitizing", "3. Magdispense ng 2 pull pumps of eco san. 23-27 ppm."),
                TrainingModuleItem("Fresh Egg Sanitizing", "4. Hugasan ang fresh egg sa running water at siguraduhin na alis ang mga dirt na kumapit sa fresh egg."),
                TrainingModuleItem("Fresh Egg Sanitizing", "5. I-set timer for 2 minutes."),
                TrainingModuleItem("Fresh Egg Sanitizing", "6. Carefully i-soak ang fresh egg at I start ang timer."),
                TrainingModuleItem("Fresh Egg Sanitizing", "7. When timer rings. Isa isahin alisin at idrain."),
                TrainingModuleItem("Fresh Egg Sanitizing", "8. Ilagay sa food keeper at ilagay sa tamang storage. Staging time: Chiller: DD + 3 days, Room temperature: DD + 2 days.")
            ),
            passingThresholdPercent = 70
        ),
        TrainingModuleDefinition(
            title = "Leafy Vegetables Preparation (Pechay, Spring Onion, Leeks)",
            categoryName = "Backup - Leafy Produce",
            items = listOf(
                TrainingModuleItem("Pechay Baguio", "1. Kumuha ng required quantity ng Baguio Pechay sa Chiller at timbanging, i-record sa Vegetable Sanitation Form."),
                TrainingModuleItem("Pechay Baguio", "2. Cut off end at alisin ang tough outer parts."),
                TrainingModuleItem("Pechay Baguio", "3. Check ang bawat leaves, dapat fresh green to light green ang color. Discard kung may mga part na infested."),
                TrainingModuleItem("Pechay Baguio", "4. Shake ang leaves upang maalis ang pest na naka singit sa dahon."),
                TrainingModuleItem("Pechay Baguio", "5. Isa-isang hugasan ang Baguio Pechay leave sa running water."),
                TrainingModuleItem("Pechay Baguio", "6. Shake-off excess water then ilagay sa colander for draining."),
                TrainingModuleItem("Pechay Baguio", "7. I-cut ang Baguio Pechay into Half, then across the grain, cut ng 3/4 inch semi slant."),
                TrainingModuleItem("Pechay Baguio", "8. Ilagay sa Colander at hugasan sa running water. Maalis ng washing ang sap or dagta galing sa vegetable."),
                TrainingModuleItem("Pechay Baguio", "9. Record ang final weight then sanitize."),
                TrainingModuleItem("Pechay Baguio", "10. Ilipat sa 13 x 10 food keeper then transfer sa Chiller. Staging time: 8 hours."),
                TrainingModuleItem("Taiwan Pechay", "1. Kumuha ng required quantity ng taiwan pechay sa Chiller at timbanging, i-record sa Vegetable Sanitation Form."),
                TrainingModuleItem("Taiwan Pechay", "2. Cut off end at alisin ang tough outer part."),
                TrainingModuleItem("Taiwan Pechay", "3. Check ang bawat leaves, dapat glossy dark green with light green stalks. Discard pag may infested part."),
                TrainingModuleItem("Taiwan Pechay", "4. Shake ang leaves upang maalis ang pest na naka singit sa dahon."),
                TrainingModuleItem("Taiwan Pechay", "5. Isa-isang hugasan ang Taiwan Pechay sa running water."),
                TrainingModuleItem("Taiwan Pechay", "6. Record ang final weight then sanitize."),
                TrainingModuleItem("Taiwan Pechay", "7. Transfer sa food keeper then ilagay sa chiller. Staging Time: 8 hours."),
                TrainingModuleItem("Spring Onion", "1. Kumuha ng required quantity ng spring onions sa Chiller at timbanging, i-record sa Vegetable Sanitation Form."),
                TrainingModuleItem("Spring Onion", "2. Cut-off roots then check quality ng Spring onion, Shake to remove possible pest."),
                TrainingModuleItem("Spring Onion", "3. Hugasan ang leaves hanggang sa stalks."),
                TrainingModuleItem("Spring Onion", "4. Record ang final weight then sanitize."),
                TrainingModuleItem("Spring Onion", "5. Transfer sa food keeper kung hindi pa gagamitin then ilagay sa Chiller. Staging time: 8 hours."),
                TrainingModuleItem("Spring Onion", "6. Mag cut ng required quantity for Pancit Canton, 1 inch in length."),
                TrainingModuleItem("Spring Onion", "7. For Egg Rice and Garnishing, cut into 3 to 4 mm then mix ang green and white cut spring onion."),
                TrainingModuleItem("Spring Onion", "8. Transfer sa 1/9 clear food pan. Staging Time: 8 hours."),
                TrainingModuleItem("Leeks", "1. Kumuha ng required quantity ng leeks sa Chiller at timbanging, i-record sa Vegetable Sanitation Form."),
                TrainingModuleItem("Leeks", "2. Cut-off roots then check quality, Shake to remove possible pest."),
                TrainingModuleItem("Leeks", "3. Hugasan ang leaves hanggang sa stalks. Record ang final weight then sanitize."),
                TrainingModuleItem("Leeks", "4. Kumuha ng required na gagamitin na onion leeks then ilagay sa Food keeper ang natira then transfer sa Chiller."),
                TrainingModuleItem("Leeks", "5. Cut leaves into 1 inch length."),
                TrainingModuleItem("Leeks", "6. Record ang final weight then sanitize."),
                TrainingModuleItem("Leeks", "7. Then slice thinly, approximately 1 mm."),
                TrainingModuleItem("Leeks", "8. Transfer sa 1/9 clear food pan with water then position sa designated station."),
                TrainingModuleItem("Leeks", "9. Staging time: 12 hours (use within the day).")
            ),
            passingThresholdPercent = 70
        ),
        TrainingModuleDefinition(
            title = "Kangkong & Kangkong for Chao Fan",
            categoryName = "Backup - Kangkong SOP",
            items = listOf(
                TrainingModuleItem("Kangkong Prep", "1. Kumuha ng required quantity ng kangkong sa Chiller at timbanging, i-record sa Vegetable Sanitation Form."),
                TrainingModuleItem("Kangkong Prep", "2. Check ang quality ng Kangkong, Shake off leave to remove pest. Itapon ang mga wilted leaves."),
                TrainingModuleItem("Kangkong Prep", "3. Isa-isang hugasan ang Kangkong leaves sa running water."),
                TrainingModuleItem("Kangkong Prep", "4. Kumuha ng loose handful of washed kangkong, shake off excess water."),
                TrainingModuleItem("Kangkong Prep", "5. Ayusin ang bundle ng Kangkong, aligned dapat ang buds or young leaves."),
                TrainingModuleItem("Kangkong Prep", "6. Sumukat ng 4 inches from the buds then cut off excess stalk ends."),
                TrainingModuleItem("Kangkong Prep", "7. Ilagay sa aluminum tray ang mga na cut na kangkong."),
                TrainingModuleItem("Kangkong Prep", "8. Mag weigh ng 75 grams at i-bundle."),
                TrainingModuleItem("Kangkong Prep", "9. Tie each bundle gamit ang Cotton thread then ilagay sa Colander at hugasan. Hugasan hanggang sa stalk."),
                TrainingModuleItem("Kangkong Prep", "10. Record ang final weight then sanitize."),
                TrainingModuleItem("Kangkong Prep", "11. Transfer sa food keeper then ilagay sa chiller. Staging Time: within the day."),
                TrainingModuleItem("Kangkong for PCF & SCF", "1. Kumuha ng portioned Kangkong sa chiller, then drop sa rapidly boiling water sa noodle boiler. Cooking time: 2 mins."),
                TrainingModuleItem("Kangkong for PCF & SCF", "2. Refresh in tap water to cool down ang Kangkong. Kung hindi pa gagamitin, pwedeng ilagay sa food keeper for back-up."),
                TrainingModuleItem("Kangkong for PCF & SCF", "3. Transfer to white chopping board, cut cotton thread gamit ang kitchen shear."),
                TrainingModuleItem("Kangkong for PCF & SCF", "4. Then cut into 5mm length."),
                TrainingModuleItem("Kangkong for PCF & SCF", "5. Transfer cut blanched Kangkong sa 1/6 x 4 clear foodpan."),
                TrainingModuleItem("Kangkong for PCF & SCF", "6. Pre-portion cut blanched Kangkong."),
                TrainingModuleItem("Kangkong for PCF & SCF", "7. Then ilagay sa 10 x7 food keeper, update. Staging time: 2 hours sa chiller, 30 mins sa room temp.")
            ),
            passingThresholdPercent = 70
        ),
        TrainingModuleDefinition(
            title = "Root & Fruit Vegetables Preparation (Cabbage, Bell Pepper, Red Onion, Carrots)",
            categoryName = "Backup - Root & Fruit Veggies",
            items = listOf(
                TrainingModuleItem("Cabbage", "1. Kumuha ng required quantity ng Cabbage sa Chiller at timbanging, i-record sa Vegetable Sanitation Form."),
                TrainingModuleItem("Cabbage", "2. Cut off end at alisin ang tough outer part ng cabbage."),
                TrainingModuleItem("Cabbage", "3. Wash in running water. Nakakatulong ito sa pag alis ng pest and dirt."),
                TrainingModuleItem("Cabbage", "4. Cut vertically at i-cut sa four parts. Make sure gumamit ng white chopping board to check if may contaminants na naiwan after washing."),
                TrainingModuleItem("Cabbage", "5. Cut off hard part at i-separate ang young leave. Check ang inner core for pest tulad ng worm. Itapon ang infested part."),
                TrainingModuleItem("Cabbage", "6. Cut cabbage sa semi slant, 2 inches length by ½ inch width."),
                TrainingModuleItem("Cabbage", "7. Mag allocate for Yang Chow and Beef Chao Fan application."),
                TrainingModuleItem("Cabbage", "8. I-cut ang slant cabbage at i-cut into square, ilagay sa separate container."),
                TrainingModuleItem("Cabbage", "9. Wash thoroughly under running water, upang maalis ang sap at possible pest."),
                TrainingModuleItem("Cabbage", "10. Timbangin ang cut vegetables bago i-sanitize then record ang final weight sa vegetable sanitation form."),
                TrainingModuleItem("Cabbage", "11. Sanitize then transfer sa food keeper sa chiller. Staging time: 8 hours."),
                TrainingModuleItem("Bell Pepper", "1. Kumuha ng required quantity ng Bell pepper sa Chiller at timbanging, i-record sa Vegetable Sanitation Form."),
                TrainingModuleItem("Bell Pepper", "2. Check ang quality bago hugasan."),
                TrainingModuleItem("Bell Pepper", "3. Wash in running water."),
                TrainingModuleItem("Bell Pepper", "4. I-record ang timbang at I-sanitized."),
                TrainingModuleItem("Bell Pepper", "5. Cut ang Bell Pepper sa apat na parts, cut vertically. Alisin ang core seeds."),
                TrainingModuleItem("Bell Pepper", "6. Make sure maalis ang “pith”, cause ito ng pagkasunog ng Bell Pepper."),
                TrainingModuleItem("Bell Pepper", "7. Cut sa triangular shape. Green and Red: 3.5 per piece."),
                TrainingModuleItem("Bell Pepper", "8. For cube cut, slice ang Bell Pepper sa strips, 10 mm."),
                TrainingModuleItem("Bell Pepper", "9. Then i-cut sa cube, 10 mm. Standard cut: 10 x 10 mm."),
                TrainingModuleItem("Bell Pepper", "10. Ilipat sa 1/9 x 4 clear food pan. Staging time: 8 hours in chiller, 1 hour at room temp."),
                TrainingModuleItem("Red Onion", "1. Kumuha ng required quantity ng Red Onion sa Chiller at timbanging, i-record sa Vegetable Sanitation Form."),
                TrainingModuleItem("Red Onion", "2. Check ang quality bago hugasan."),
                TrainingModuleItem("Red Onion", "3. Wash in running water at i-cut ang both end."),
                TrainingModuleItem("Red Onion", "4. Peel off skin, wash again in running water."),
                TrainingModuleItem("Red Onion", "5. Record ang final weight then sanitize."),
                TrainingModuleItem("Red Onion", "6. Ilagay sa food keeper then kumuha ng required na magagamit for operation."),
                TrainingModuleItem("Red Onion", "7. I-cut ang Red Onion into four, then separate ang core part."),
                TrainingModuleItem("Red Onion", "8. Separate each quarter into layer (1.25-1.5 x .5-.75 inch)."),
                TrainingModuleItem("Red Onion", "9. Ilipat sa food keeper at ilagay sa chiller. Staging time: 8 hours."),
                TrainingModuleItem("Carrots", "1. Kumuha ng required quantity ng carrots sa Chiller at timbanging, i-record sa Vegetable Sanitation Form."),
                TrainingModuleItem("Carrots", "2. Check ang quality bago hugasan."),
                TrainingModuleItem("Carrots", "3. Wash in running water at i-cut ang both end."),
                TrainingModuleItem("Carrots", "4. Peel off skin, wash again in running water."),
                TrainingModuleItem("Carrots", "5. Record ang final weight then sanitize."),
                TrainingModuleItem("Carrots", "6. Ilagay sa food keeper then kumuha ng required na magagamit for operation."),
                TrainingModuleItem("Carrots", "7. Sumukat ng 5cm starting sa biggest part then cut."),
                TrainingModuleItem("Carrots", "8. Kumuha ng isang part ng nahiwang Carrot then vertically cut at .3cm creating flat side."),
                TrainingModuleItem("Carrots", "9. Lay the longer side ng Carrot sa chopping board then slice lengthwise producing rectangular shape approx. .3 cm."),
                TrainingModuleItem("Carrots", "10. Slice ang rectangular pieces into strip approx. .3 cm then ilagay sa food keeper. Staging time: 2 days in chiller immerse in water in food keeper."),
                TrainingModuleItem("Carrots Bits", "1. For Carrot Bits, kumuha ng Carrot Strip then I-cut into bits approx. .3x.3x.3 cm."),
                TrainingModuleItem("Carrots Bits", "2. Then transfer to 1/9 x 4 clear food pan. Staging time: 8 hours.")
            ),
            passingThresholdPercent = 70
        )
    )

    val cicModules = listOf(
        TrainingModuleDefinition(
            title = "Preparation of Hand Soap, Pump Dispenser, Span Solo & APS",
            categoryName = "CIC - Hand Soap & Chemicals",
            items = listOf(
                TrainingModuleItem("Span H Gel (Wall Mounted)", "1. Get the container span H gel."),
                TrainingModuleItem("Span H Gel (Wall Mounted)", "2. Open the wall mounted hand sanitizer dispenser by inserting the supplied key on top of the dispenser."),
                TrainingModuleItem("Span H Gel (Wall Mounted)", "3. Pour Span H Gel to dispenser up to the 300-ml mark."),
                TrainingModuleItem("Span H Gel (Wall Mounted)", "4. Close dispenser and lock."),
                TrainingModuleItem("Span H Gel (Pump Dispenser)", "1. Get the container of Span H Gel."),
                TrainingModuleItem("Span H Gel (Pump Dispenser)", "2. Open the pump dispenser."),
                TrainingModuleItem("Span H Gel (Pump Dispenser)", "3. Pour Span H Gel to pump dispenser up to below the pump bottle neck."),
                TrainingModuleItem("Span H Gel (Pump Dispenser)", "4. Close the pump dispenser."),
                TrainingModuleItem("Span Solo (Wall Mounted)", "1. Get the container of Span H Gel."),
                TrainingModuleItem("Span Solo (Wall Mounted)", "2. Open the wall mounted hand sanitizer dispenser by inserting the supplied key on top of the dispenser."),
                TrainingModuleItem("Span Solo (Wall Mounted)", "3. Pour Span H Gel to dispenser up to the 1000-ml mark."),
                TrainingModuleItem("Span Solo (Wall Mounted)", "4. Close dispenser and lock."),
                TrainingModuleItem("Klin 365 Ratio & Dilution", "Light Cleaning Ratio: Water - 20 liters | Klin 365 - 1 sachet"),
                TrainingModuleItem("Klin 365 Ratio & Dilution", "Heavy Cleaning Ratio: Water - 10 liters | Klin 365 - 1 sachet"),
                TrainingModuleItem("Light Cleaning Dilution", "1. Fill the 20 liters jug with water."),
                TrainingModuleItem("Light Cleaning Dilution", "2. Add 1 sachet of Klin 365."),
                TrainingModuleItem("Light Cleaning Dilution", "3. Shake the container for the solution to mix."),
                TrainingModuleItem("Light Cleaning Dilution", "4. Transfer in red spray bottle (Red spray bottle for Dining Area / Blue spray bottle for Restroom)."),
                TrainingModuleItem("Heavy Cleaning Dilution", "1. Fill the 10 liters jug with water."),
                TrainingModuleItem("Heavy Cleaning Dilution", "2. Add 1 sachet of Klin 365."),
                TrainingModuleItem("Heavy Cleaning Dilution", "3. Shake the container for the solution to mix."),
                TrainingModuleItem("Heavy Cleaning Dilution", "4. Transfer in red spray bottle (Green spray bottle for Kitchen area).")
            ),
            passingThresholdPercent = 70
        ),
        TrainingModuleDefinition(
            title = "Preparation of APS, Glass Cleaner & Utility Bucket Cleaning",
            categoryName = "CIC - APS & Utility Bucket",
            items = listOf(
                TrainingModuleItem("APS Ratio", "Opening/Operating Ratio: Water - 20 Liters | All-purpose Sanitizer - 1 sachet"),
                TrainingModuleItem("APS Ratio", "Closing/End of Day Ratio: Water - 10 Liters | All-purpose Sanitizer - 5 sachets"),
                TrainingModuleItem("APS Dilution (Operating)", "1. Fill the 20 liters jug with water."),
                TrainingModuleItem("APS Dilution (Operating)", "2. Add 1 sachet of All-purpose Sanitizer."),
                TrainingModuleItem("APS Dilution (Operating)", "3. Shake the container for the solution to mix. Staging time: 8 hours."),
                TrainingModuleItem("APS Dilution (Operating)", "4. Transfer in red spray bottle (Red spray bottle for Dining Area)."),
                TrainingModuleItem("APS Dilution (Intensified)", "1. Fill the 10 liters jug with water."),
                TrainingModuleItem("APS Dilution (Intensified)", "2. Add 5 sachets of All-purpose Sanitizer."),
                TrainingModuleItem("APS Dilution (Intensified)", "3. Shake the container for the solution to mix. Staging time: 8 hours."),
                TrainingModuleItem("APS Dilution (Intensified)", "4. Transfer in red spray bottle (Red spray bottle for Dining Area)."),
                TrainingModuleItem("Glass Cleaner Ratio & Dilution", "Ratio: Glass Cleaner Chemicals - 6.5 oz | Water - 1 gallon of water"),
                TrainingModuleItem("Glass Cleaner Dilution", "1. Fill the dispensing jug provided for Glass cleaner with 2 gallons of water."),
                TrainingModuleItem("Glass Cleaner Dilution", "2. Add 13 full strokes (13 oz.) Glass Cleaner using gallon pump into dispensing jug. Shake or agitate to mix thoroughly."),
                TrainingModuleItem("Glass Cleaner Dilution", "3. Place jug back on rack inside Utility Room. Fill Blue Spray Bottle with Glass Cleaner Solution. Ready to use for Glass Cleaning."),
                TrainingModuleItem("Utility Bucket Cleaning", "1. Prepare all cleaning tools and chemicals: White Scrubbing Pad, Yellow Towel, Red Spray Bottle, All-purpose cleaner and all-purpose sanitizer."),
                TrainingModuleItem("Utility Bucket Cleaning", "2. Bring utility buckets in 3 compartment sink/slop sink in UR, discard contents and pre-rinse in running water."),
                TrainingModuleItem("Utility Bucket Cleaning", "3. Scrub utility buckets with white scrubbing pad dipped in APC Light Cleaning."),
                TrainingModuleItem("Utility Bucket Cleaning", "4. Rinse utility buckets with water."),
                TrainingModuleItem("Utility Bucket Cleaning", "5. Spray with sanitizing solution then wipe using yellow cleaning towel."),
                TrainingModuleItem("Utility Bucket Cleaning", "6. Ready to use or store in shelves in UR during closing.")
            ),
            passingThresholdPercent = 70
        ),
        TrainingModuleDefinition(
            title = "Cleaning of Trash Bin, Spray Bottle & Mop Head",
            categoryName = "CIC - Trash & Mop Sanitation",
            items = listOf(
                TrainingModuleItem("Trash Bin Cleaning", "1. Prepare cleaning tools and chemicals: 2 pcs Utility Buckets, Green Scrubbing Pad (Designated for Trash Bin Cleaning Only), APC Heavy, APS for intensify cussed."),
                TrainingModuleItem("Trash Bin Cleaning", "2. Remove garbage bags with waste from trash bin. Dispose of accordingly."),
                TrainingModuleItem("Trash Bin Cleaning", "3. Bring trash bins and cover to slop sink and pre-rinse in running water."),
                TrainingModuleItem("Trash Bin Cleaning", "4. Dip green scrubbing pad in APC light then scrub interior and exterior of trash bins using green scrubbing pad."),
                TrainingModuleItem("Trash Bin Cleaning", "5. Rinse trash bins and their covers."),
                TrainingModuleItem("Trash Bin Cleaning", "6. Spray All-purpose sanitizer using end of day dilution on interior and exterior of trash bins, covers, and bottom."),
                TrainingModuleItem("Trash Bin Cleaning", "7. Drip dry trash bins by placing them in upside-down position."),
                TrainingModuleItem("Spray Bottle Cleaning", "1. Prepare cleaning tools and chemicals: White Scrubbing Pad, APC Light."),
                TrainingModuleItem("Spray Bottle Cleaning", "2. Bring spray bottles to UR."),
                TrainingModuleItem("Spray Bottle Cleaning", "3. Clean plastic bottle and nozzle, wash and rinse thoroughly with running water."),
                TrainingModuleItem("Spray Bottle Cleaning", "4. Spray bottles with APC light and scrub using white scrubbing pad. For nozzle, spray with APC light."),
                TrainingModuleItem("Spray Bottle Cleaning", "5. Wash and rinse plastic bottle and spray nozzle with running water. Drip dry."),
                TrainingModuleItem("Mop Head Sanitizing", "1. Prepare cleaning tools and chemicals: Mop Wringer and Bucket, Mop Hanger / Cleaning Tools Organizer, Plastic Pails (Red and Black), APC Heavy, Quat Non-Food, Hot Water."),
                TrainingModuleItem("Mop Head Sanitizing", "2. Pre-rinse mop head under running water in slop sink (Utility Room)."),
                TrainingModuleItem("Mop Head Sanitizing", "3. Dip mop head in APC Heavy Cleaning Solution. Agitate to remove dirt. Repeat until clean."),
                TrainingModuleItem("Mop Head Sanitizing", "4. Rinse mop head under running water in slop sink and wring using mop wringer."),
                TrainingModuleItem("Mop Head Sanitizing", "5. Dip mop head into designated All purpose Solution and wring using mop wringer."),
                TrainingModuleItem("Mop Head Sanitizing", "6. Hang mop on mop hanger (Utility room) to air dry.")
            ),
            passingThresholdPercent = 70
        ),
        TrainingModuleDefinition(
            title = "Towel Washing & Sanitizing, Mop Bucket & Wringer, and Black Gloves Cleaning",
            categoryName = "CIC - Towels, Mop Bucket & Black Gloves",
            items = listOf(
                TrainingModuleItem("Towel Washing & Sanitizing", "1. Prepare cleaning tools and chemicals: Red/Green/Yellow Towels, Plastic Pails, Hot Water, Detergent, Sanitizer."),
                TrainingModuleItem("Towel Washing & Sanitizing", "2. Separate towels by color code (Red = Dining, Green = Kitchen, Yellow = Restroom/Sanitization)."),
                TrainingModuleItem("Towel Washing & Sanitizing", "3. Pre-rinse towels in slop sink with running water to remove heavy soils."),
                TrainingModuleItem("Towel Washing & Sanitizing", "4. Soak and scrub towels in detergent and hot water solution until clean."),
                TrainingModuleItem("Towel Washing & Sanitizing", "5. Rinse towels thoroughly with clean running water."),
                TrainingModuleItem("Towel Washing & Sanitizing", "6. Submerge towels in 200ppm sanitizing solution for 10 minutes."),
                TrainingModuleItem("Towel Washing & Sanitizing", "7. Wring out excess sanitizer, hang on designated color-coded towel rack to air dry."),
                TrainingModuleItem("Mop Bucket & Wringer Cleaning", "1. Transport mop bucket and wringer assembly to utility slop sink area."),
                TrainingModuleItem("Mop Bucket & Wringer Cleaning", "2. Drain soiled water into slop sink drain, rinse bucket interior with running water."),
                TrainingModuleItem("Mop Bucket & Wringer Cleaning", "3. Scrub bucket walls, wheels, and wringer mechanism using White Scrubbing Pad and APC Light solution."),
                TrainingModuleItem("Mop Bucket & Wringer Cleaning", "4. Rinse bucket and wringer thoroughly, spray interior and exterior with APS sanitizer."),
                TrainingModuleItem("Mop Bucket & Wringer Cleaning", "5. Store mop bucket and wringer in inverted or designated dry storage area."),
                TrainingModuleItem("Cleaning Black Gloves", "1. Wash exterior of black heavy-duty rubber gloves while wearing them using soap and running water."),
                TrainingModuleItem("Cleaning Black Gloves", "2. Remove gloves, turn inside out, scrub inner lining with mild detergent, and rinse."),
                TrainingModuleItem("Cleaning Black Gloves", "3. Spray gloves with APS sanitizer solution inside and outside."),
                TrainingModuleItem("Cleaning Black Gloves", "4. Hang black gloves by cuff on glove rack to air dry completely.")
            ),
            passingThresholdPercent = 70
        )
    )

    val buzzerModules = listOf(
        TrainingModuleDefinition(
            title = "Bussing & Sorting Procedure",
            categoryName = "Buzzer / Busser SOP",
            items = listOf(
                TrainingModuleItem("Pre-Bussing Procedure", "1. Busser/Server will do the PreBuss."),
                TrainingModuleItem("Pre-Bussing Procedure", "2. Politely ask customer if unused wares can be taken."),
                TrainingModuleItem("Pre-Bussing Procedure", "3. Collect and Arrange Wares, Leftovers & Waste."),
                TrainingModuleItem("Pre-Bussing Procedure", "4. Proceed to Dishwashing Area."),
                TrainingModuleItem("Bussing Procedure", "1. Position Buss Box/Tray."),
                TrainingModuleItem("Bussing Procedure", "2. Collect and Arrange Wares, Leftovers & Waste."),
                TrainingModuleItem("Bussing Procedure", "3. Clean and Sanitize Table."),
                TrainingModuleItem("Bussing Procedure", "4. Dry Table."),
                TrainingModuleItem("Bussing Procedure", "5. Arrange Table and Chairs."),
                TrainingModuleItem("Bussing Procedure", "6. Wipe Table/Chair where Box/Tray was placed."),
                TrainingModuleItem("Bussing Procedure", "7. Proceed to Dishwashing Area."),
                TrainingModuleItem("Sorting Procedure", "1. Place Buss Box/Tray on the Sink Ledge."),
                TrainingModuleItem("Sorting Procedure", "2. Soak sauce dish and cutleries."),
                TrainingModuleItem("Sorting Procedure", "3. Dispose Food Wastes Collected on Top of Wares."),
                TrainingModuleItem("Sorting Procedure", "4. Transfer Used Wares & Tumblers."),
                TrainingModuleItem("Sorting Procedure", "5. Dispose Non-Food Wastes."),
                TrainingModuleItem("Sorting Procedure", "6. Wash and Wipe Buss Box/Tray."),
                TrainingModuleItem("Sorting Procedure", "7. Wash and Sanitize Hands.")
            ),
            passingThresholdPercent = 70
        )
    )

    val soModules = listOf(
        TrainingModuleDefinition(
            title = "Under Counter Ref (UCR)",
            categoryName = "UCR Operations & Closing",
            items = listOf(
                TrainingModuleItem("Sanitizing Procedure", "1. Ihanda ang Cleaning Tools at Chemicals na kailangan. Sanitizing Solution and Yellow Towel."),
                TrainingModuleItem("Sanitizing Procedure", "2. Make sure unplugged ang unit at alisin ang Shelves."),
                TrainingModuleItem("Sanitizing Procedure", "3. Mag spray ng sanitizing solution sa loob ng UCR, kasama ang evaporator at punasan ng Yellow Towel."),
                TrainingModuleItem("Sanitizing Procedure", "4. Spray sanitizing solution sa shelves at door gasket, punasan ng yellow towel at ibalik sa loob ng UCR."),
                TrainingModuleItem("Sanitizing Procedure", "5. Mag spray sa outer part ng UCR at punasan ng Yellow Towel."),
                TrainingModuleItem("Operating Procedure", "1. Plug ang unit sa power source."),
                TrainingModuleItem("Operating Procedure", "2. Mag i-illuminate ang digital control and will display actual temperature."),
                TrainingModuleItem("Operating Procedure", "3. Siguraduhin naka sara ang pan rail at cabinet door ng UCR."),
                TrainingModuleItem("Operating Procedure", "4. Ready to use."),
                TrainingModuleItem("Closing Procedure", "1. I-prepare ang mga tools pang linis ng UCR (Green and Yellow Towel, White Scrubbing Pad, APC Light Cleaning Solution, Sanitizing Solution)."),
                TrainingModuleItem("Closing Procedure", "2. I-unplug ang unit sa power source. Iwasan i-off sa digital control."),
                TrainingModuleItem("Closing Procedure", "3. Alisin ang shelves at linisin sa dishwashing area."),
                TrainingModuleItem("Closing Procedure", "4. Pre-rinse gamit ang spray water, at linisin gamit ang white scrubbing pad at APC solution."),
                TrainingModuleItem("Closing Procedure", "5. Rinse at mag spray ng sanitizing solution, at punasan ng yellow towel."),
                TrainingModuleItem("Closing Procedure", "6. Linisin ang loob ng UCR gamit ang scrubbing pad with APC Solution, hanggang sa evaporator. Iwasang malagyan ng tubig ang evaporator."),
                TrainingModuleItem("Closing Procedure", "7. Isunod linisin ang door and door gaskets gamit ang scrubbing Pad with APC Light Cleaning Solution."),
                TrainingModuleItem("Closing Procedure", "8. Punasan ang interior surfaces kasama ang evaporator gamit ang Green Towel."),
                TrainingModuleItem("Closing Procedure", "9. Sanitize unit gamit ang Yellow towel with Sanitizing Solution."),
                TrainingModuleItem("Closing Procedure", "10. Linisin ang exterior part gamit ang white scrubbing Pad with APC Solution, at punasan ng Green Towel dipped in APC Light Cleaning Solution."),
                TrainingModuleItem("Closing Procedure", "11. Mag spray ng Sanitizing Solution at punasan ng Yellow Towel ang exterior surface ng UCR."),
                TrainingModuleItem("Closing Procedure", "12. I-assemble ang shelves, patuyuin ng 10 minutes, upang maalis ang cleaning odor."),
                TrainingModuleItem("Closing Procedure", "13. Ready to use.")
            ),
            passingThresholdPercent = 70
        ),
        TrainingModuleDefinition(
            title = "Induction Wok Operations",
            categoryName = "Induction Wok SOP",
            items = listOf(
                TrainingModuleItem("Sanitizing Procedure", "1. I-handa ang tools at chemicals na kailangan. Sanitizing Procedure and cleaning towel."),
                TrainingModuleItem("Sanitizing Procedure", "2. Make sure na sa Zero ang Knob."),
                TrainingModuleItem("Sanitizing Procedure", "3. Ensure na ang Switch ay naka OFF."),
                TrainingModuleItem("Sanitizing Procedure", "4. Spray Ceramic bowl and Steel parts ng sanitizing solution, then punasan ng yellow towel."),
                TrainingModuleItem("Sanitizing Procedure", "5. Ready to use."),
                TrainingModuleItem("Operating Procedure", "1. Turn ON ang unit."),
                TrainingModuleItem("Operating Procedure", "2. Make sure walang tubig ang ceramic bowl."),
                TrainingModuleItem("Operating Procedure", "3. Ilagay ang steel wok."),
                TrainingModuleItem("Operating Procedure", "4. Ready to use."),
                TrainingModuleItem("Sanitizing & Closing", "1. I-prepare ang tools pang linis ng UCR (Towel, Chemicals, White Scrubbing pad)."),
                TrainingModuleItem("Sanitizing & Closing", "2. Make sure naka zero ang knob. Ensure na ang switch ay naka OFF."),
                TrainingModuleItem("Sanitizing & Closing", "3. Punasan ang ceramic bowl and stainless steel parts ng Towel dipped in Klin 365 Cleaning Solution."),
                TrainingModuleItem("Sanitizing & Closing", "4. Wipe, rinse gamit ang towel."),
                TrainingModuleItem("Sanitizing & Closing", "5. Spray ceramic bowl and stainless surface ng sanitizing solution, patuyuin gamit ang Towel."),
                TrainingModuleItem("Sanitizing & Closing", "6. Ibalik ang steel wok. Ready to use for the next day.")
            ),
            passingThresholdPercent = 70
        ),
        TrainingModuleDefinition(
            title = "Pork Chao Fan (PCF 3 Orders)",
            categoryName = "PCF 3 Orders SOP",
            items = listOf(
                TrainingModuleItem("Part I ETU", "1. Induction cooker | 2. Converted LPB | 3. Deeper Wok | 4. Hard Plastic Turner | 5. Ld 105 | 6. 10x7 food keeper | 7. 5x4 food keeper by 1 inch | 8. Mixing bowl | 9. 1 Tsp | 10. Halo portioning cup Medium size | 11. Stainless Food pan"),
                TrainingModuleItem("Part II Portioning Guide", "Plain oil: 2 scoops Ld105 | Fresh Egg: 1 pc | Chao Fan rice: 600g | Light soy sauce: 1 Tsp | Pre Portioned pork rice meat: 85g | Fried rice premix: 9g | Blanched kangkong: 30g"),
                TrainingModuleItem("Part III Cooking Procedure", "1. PREHEAT wok for 20s (Cooking Time: 2 min and 40 secs)."),
                TrainingModuleItem("Part III Cooking Procedure", "2. LARD with plain oil (TURN to Setting 18) @ 2:20."),
                TrainingModuleItem("Part III Cooking Procedure", "3. ADD the egg/s. Properly Cook Egg until formed @ 2:10."),
                TrainingModuleItem("Part III Cooking Procedure", "4. ADD pre-portioned PCF Meat beside cooked egg. SAUTE @ 2:00."),
                TrainingModuleItem("Part III Cooking Procedure", "5. ADD chao fan rice. FAST AND CONTINUOUS STIRRING @ 1:50."),
                TrainingModuleItem("Part III Cooking Procedure", "6. ADD Fried Rice Premix. FAST AND CONTINUOUS STIRRING @ 1:00."),
                TrainingModuleItem("Part III Cooking Procedure", "7. ADD and MIX blanched kangkong @ 0:20."),
                TrainingModuleItem("Part III Cooking Procedure", "8. TURN OFF IW. TRANSFER Cooked Product to SS Food Pan @ 0:00."),
                TrainingModuleItem("Part III Cooking Procedure", "9. CHECK cooked temperature immediately (At least 75°C)."),
                TrainingModuleItem("Part III Cooking Procedure", "10. Transfer in baine marie (Staging time: 20 mins).")
            ),
            passingThresholdPercent = 70
        ),
        TrainingModuleDefinition(
            title = "Pork Chao Fan (PCF 6 Orders)",
            categoryName = "PCF 6 Orders SOP",
            items = listOf(
                TrainingModuleItem("Part I ETU", "1. Induction cooker | 2. Converted LPB | 3. Deeper Wok | 4. Hard Plastic Turner | 5. Ld 105 | 6. 10x7 food keeper | 7. 5x4 food keeper by 1 inch | 8. Mixing bowl | 9. 1 Tsp | 10. Halo portioning cup Medium size | 11. Stainless Food pan"),
                TrainingModuleItem("Part II Portioning Guide", "Plain oil: 4 scoops Ld105 | Fresh Egg: 2 pcs | Chao Fan rice: 1200g | Light soy sauce: 2 Tsp | Pre Portioned pork rice meat: 170g | Fried rice premix: 18g | Blanched kangkong: 60g"),
                TrainingModuleItem("Part III Cooking Procedure", "1. PREHEAT wok for 20s (Cooking Time: 3 min and 15 secs)."),
                TrainingModuleItem("Part III Cooking Procedure", "2. LARD with plain oil (TURN to Setting 19) @ 2:55."),
                TrainingModuleItem("Part III Cooking Procedure", "3. ADD the egg/s. Properly Cook Egg until formed @ 2:45."),
                TrainingModuleItem("Part III Cooking Procedure", "4. ADD pre-portioned PCF Meat beside cooked egg. SAUTE @ 2:35."),
                TrainingModuleItem("Part III Cooking Procedure", "5. ADD chao fan rice. FAST AND CONTINUOUS STIRRING @ 2:20."),
                TrainingModuleItem("Part III Cooking Procedure", "6. ADD Fried Rice Premix. FAST AND CONTINUOUS STIRRING @ 1:20."),
                TrainingModuleItem("Part III Cooking Procedure", "7. ADD and MIX blanched kangkong @ 0:20."),
                TrainingModuleItem("Part III Cooking Procedure", "8. TURN OFF IW. TRANSFER Cooked Product to SS Food Pan @ 0:00."),
                TrainingModuleItem("Part III Cooking Procedure", "9. CHECK cooked temperature immediately (At least 75°C)."),
                TrainingModuleItem("Part III Cooking Procedure", "10. Transfer in baine marie (Staging time: 20 mins).")
            ),
            passingThresholdPercent = 70
        ),
        TrainingModuleDefinition(
            title = "Beef Chao Fan (BCF 3 Orders)",
            categoryName = "BCF 3 Orders SOP",
            items = listOf(
                TrainingModuleItem("Part I ETU", "1. Induction cooker | 2. Converted LPB | 3. Deeper Wok | 4. Hard Plastic Turner | 5. Ld 105 | 6. 10x7 food keeper | 7. 5x4 food keeper by 1 inch | 8. Mixing bowl | 9. 1 Tsp | 10. Halo portioning cup Medium size | 11. Stainless Food pan"),
                TrainingModuleItem("Part II Portioning Guide", "Plain oil: 2 scoops Ld105 | Fresh Egg: 2 pcs | Chao Fan rice: 600g | Light soy sauce: 1 Tsp | Cabbage slice: 45g | Pre Portioned Beef rice meat: 85g | Fried rice premix: 9g"),
                TrainingModuleItem("Part III Cooking Procedure", "1. PREHEAT wok for 20s (Cooking Time: 2 min and 55 secs)."),
                TrainingModuleItem("Part III Cooking Procedure", "2. LARD with plain oil (TURN to Setting 18) @ 2:35."),
                TrainingModuleItem("Part III Cooking Procedure", "3. ADD the egg/s. Properly Cook Egg until formed @ 2:25."),
                TrainingModuleItem("Part III Cooking Procedure", "4. ADD pre-portioned BCF Meat beside cooked egg. SAUTE @ 2:15."),
                TrainingModuleItem("Part III Cooking Procedure", "5. ADD chao fan rice and cabbage. FAST AND CONTINUOUS STIRRING @ 1:55."),
                TrainingModuleItem("Part III Cooking Procedure", "6. ADD Fried Rice Premix. FAST AND CONTINUOUS STIRRING @ 1:00."),
                TrainingModuleItem("Part III Cooking Procedure", "7. ADD pre-portioned spring onion @ 0:20."),
                TrainingModuleItem("Part III Cooking Procedure", "8. TURN OFF IW. TRANSFER Cooked Product to SS Food Pan @ 0:00."),
                TrainingModuleItem("Part III Cooking Procedure", "9. CHECK cooked temperature immediately (At least 75°C)."),
                TrainingModuleItem("Part III Cooking Procedure", "10. Transfer in baine marie (Staging time: 20 mins).")
            ),
            passingThresholdPercent = 70
        ),
        TrainingModuleDefinition(
            title = "Pancit Canton Cooking Procedure",
            categoryName = "Pancit Canton SOP",
            items = listOf(
                TrainingModuleItem("Meat Portioning", "Garlic oil: 1 Ld 105 | Chicken balls: 36 slices | Chicken Strips: 90g | Cabbage: 150g | Carrots Strips: 90g (36 strips) | Spring Onion Strips: 18g | Diluted Canton Sauce: 1 Tbsp"),
                TrainingModuleItem("Cooking Meat Ingredients", "1. set timer to count down for 1 min and 10 secs."),
                TrainingModuleItem("Cooking Meat Ingredients", "2. Preheat wok and start timer setting # 20."),
                TrainingModuleItem("Cooking Meat Ingredients", "3. At 1 min shift setting and lard garlic oil."),
                TrainingModuleItem("Cooking Meat Ingredients", "4. At 50 secs change settings (Eco kitchen Setting # 15 / Cooktek Setting # 13), add flash fry chicken strips and slice chicken balls and saute."),
                TrainingModuleItem("Cooking Meat Ingredients", "5. At 30 secs add preportioned vegetable and stir fry."),
                TrainingModuleItem("Cooking Meat Ingredients", "6. At 20 secs add canton sauce and stir fry."),
                TrainingModuleItem("Cooking Meat Ingredients", "7. When timer rings. Turn off setting and transfer in food pan (Cooked Temp: 74°C)."),
                TrainingModuleItem("Cooking Meat Ingredients", "8. Place in food pan and stage for 30 minutes."),
                TrainingModuleItem("Portioning 1 Batch Noodles", "Blanched Egg noodles: 750g | Canton Sauce: 3 scoops Ld 105 | Garlic oil: 1 scoop L85"),
                TrainingModuleItem("Cooking Egg Noodles", "1. Get blanched egg noodles and add 3 scoops of canton sauce using Ld 105 and mix evenly. Set aside."),
                TrainingModuleItem("Cooking Egg Noodles", "2. Set timer to 1 min and 45 secs."),
                TrainingModuleItem("Cooking Egg Noodles", "3. Set induction wok and preheat wok and start timer."),
                TrainingModuleItem("Cooking Egg Noodles", "4. At 1 min and 25 secs turn setting # 15 and add 1 scoop of garlic oil using Ld 85."),
                TrainingModuleItem("Cooking Egg Noodles", "5. At 1 min and 15 secs add blanched egg noodles with canton sauce and stir fry until time expire."),
                TrainingModuleItem("Cooking Egg Noodles", "6. When timer rings turn off IW and transfer cooked noodles in 1/4 x 4 slotted food pan."),
                TrainingModuleItem("Cooking Egg Noodles", "7. Check cooked temperature (Cooked Temp: 78°C)."),
                TrainingModuleItem("Cooking Egg Noodles", "8. Place in baine marie. Staging time: 10 minutes.")
            ),
            passingThresholdPercent = 70
        ),
        TrainingModuleDefinition(
            title = "Spicy Chao Fan (3 Orders)",
            categoryName = "Spicy Chao Fan 3 Orders SOP",
            items = listOf(
                TrainingModuleItem("Part I ETU", "1. Induction cooker | 2. Deeper Wok | 3. Short Order Range | 4. Hard Plastic turner | 5. Ld 85 | 6. Tablespoon | 7. Teaspoon | 8. Mixing Bowl | 9. Amber Food pan | 10. 10x7 food keeper | 11. Halo Portioning Cup"),
                TrainingModuleItem("Part II Portioning", "Plain oil: 30g (3 scoop tbsp) | Fresh egg: 1 pc | Pork rice Meat: 85g | Chao fan Rice: 600g | Light Soy sauce: 1 scoop tsp | Carrots bits: 15g (1 scoop Ld 85) | Fried rice premix: 7g | Spicy chao fan sauce: 50g (1 scoop 1.5 ladle) | Blanched kangkong: 30g"),
                TrainingModuleItem("Part III Procedure", "1. At Setting #20 (2:40) Pre heat wok."),
                TrainingModuleItem("Part III Procedure", "2. At 2:20 Setting # 18 Lard with plain oil."),
                TrainingModuleItem("Part III Procedure", "3. 2:10 Add and cooked fresh egg."),
                TrainingModuleItem("Part III Procedure", "4. 2:00 Add and saute PCF meat."),
                TrainingModuleItem("Part III Procedure", "5. 1:50 Add chao fan rice, LSS and carrots bits. Start quick and continous stirring."),
                TrainingModuleItem("Part III Procedure", "6. 1 min add fried rice premix and continues fast stirring."),
                TrainingModuleItem("Part III Procedure", "7. 30 secs, TRANSFER Spicy Chao Fan Sauce from SS Bowl and Scrape. Resume quick and continuous stirring."),
                TrainingModuleItem("Part III Procedure", "8. 20 secs ADD and MIX Kangkong. Resume quick and continuous stirring."),
                TrainingModuleItem("Part III Procedure", "9. 0:00 TURN OFF IW. TRANSFER Cooked Product to Amber Food Pan."),
                TrainingModuleItem("Part III Procedure", "10. CHECK cooked temperature immediately (At least 75°C)."),
                TrainingModuleItem("Part III Procedure", "11. WASH wok used for cooking Spicy Chao Fan.")
            ),
            passingThresholdPercent = 70
        ),
        TrainingModuleDefinition(
            title = "Spicy Chao Fan (6 Orders)",
            categoryName = "Spicy Chao Fan 6 Orders SOP",
            items = listOf(
                TrainingModuleItem("Part I ETU", "1. Induction cooker | 2. Deeper Wok | 3. Short Order Range | 4. Hard Plastic turner | 5. Ld 85 | 6. Tablespoon | 7. Teaspoon | 8. Mixing Bowl | 9. Amber Food pan | 10. 10x7 food keeper | 11. Halo Portioning Cup"),
                TrainingModuleItem("Part II Portioning", "Plain oil: 60g (3 scoop Ld 85) | Fresh egg: 2 pcs | Pork rice Meat: 170g | Chao fan Rice: 1200g | Light Soy sauce: 2 scoop tsp | Carrots bits: 30g (2 scoop Ld 85) | Fried rice premix: 14g | Spicy chao fan sauce: 100g (2 scoop 1.5 ladle) | Blanched kangkong: 60g"),
                TrainingModuleItem("Part III Procedure", "1. At Setting #20 (3:15) Pre heat wok."),
                TrainingModuleItem("Part III Procedure", "2. At 2:55 Setting # 19 Lard with plain oil."),
                TrainingModuleItem("Part III Procedure", "3. 2:45 Add and cooked fresh egg."),
                TrainingModuleItem("Part III Procedure", "4. 2:35 Add and saute PCF meat."),
                TrainingModuleItem("Part III Procedure", "5. 2:20 Add chao fan rice, LSS and carrots bits. Start quick and continous stirring."),
                TrainingModuleItem("Part III Procedure", "6. 1:20 add fried rice premix and continues fast stirring."),
                TrainingModuleItem("Part III Procedure", "7. 40 secs, TRANSFER Spicy Chao Fan Sauce from SS Bowl and Scrape. Resume quick and continuous stirring."),
                TrainingModuleItem("Part III Procedure", "8. 20 secs ADD and MIX Kangkong. Resume quick and continuous stirring."),
                TrainingModuleItem("Part III Procedure", "9. 0:00 TURN OFF IW. TRANSFER Cooked Product to Amber Food Pan."),
                TrainingModuleItem("Part III Procedure", "10. CHECK cooked temperature immediately (At least 75°C)."),
                TrainingModuleItem("Part III Procedure", "11. WASH wok used for cooking Spicy Chao Fan.")
            ),
            passingThresholdPercent = 70
        ),
        TrainingModuleDefinition(
            title = "Spicy Chicken Chao Fan (3 Orders)",
            categoryName = "Spicy Chicken Chao Fan SOP",
            items = listOf(
                TrainingModuleItem("Part I ETU", "1. Induction cooker | 2. Deeper Wok | 3. Short Order Range | 4. Hard Plastic turner | 5. Ld 85 | 6. Tablespoon | 7. Teaspoon | 8. Mixing Bowl | 9. Amber Food pan | 10. 10x7 food keeper | 11. Halo Portioning Cup"),
                TrainingModuleItem("Part II Portioning", "Plain oil: 30g (3 scoop tbsp) | Fresh egg: 1 pc | Chicken rice Meat: 85g | Chao fan Rice: 600g | Light Soy sauce: 1 scoop tsp | Carrots bits: 15g (1 scoop Ld 85) | Fried rice premix: 7g | Spicy chao fan sauce: 50g | Blanched kangkong: 30g"),
                TrainingModuleItem("Part III Procedure", "1. At Setting #20 (2:40) Pre heat wok."),
                TrainingModuleItem("Part III Procedure", "2. At 2:20 Setting # 18 Lard with plain oil."),
                TrainingModuleItem("Part III Procedure", "3. 2:10 Add and cooked fresh egg."),
                TrainingModuleItem("Part III Procedure", "4. 2:00 Add and saute Chicken Meat."),
                TrainingModuleItem("Part III Procedure", "5. 1:50 Add chao fan rice, LSS and carrots bits. Fast stirring."),
                TrainingModuleItem("Part III Procedure", "6. 1:00 add fried rice premix and fast stirring."),
                TrainingModuleItem("Part III Procedure", "7. 30 secs, TRANSFER Spicy Chao Fan Sauce from SS Bowl."),
                TrainingModuleItem("Part III Procedure", "8. 20 secs ADD and MIX Kangkong."),
                TrainingModuleItem("Part III Procedure", "9. 0:00 TURN OFF IW. Transfer to Amber Food Pan (Cooked Temp: At least 75°C). WASH wok used.")
            ),
            passingThresholdPercent = 70
        ),
        TrainingModuleDefinition(
            title = "Egg Fried Rice (Eco Kitchen / Cooktek)",
            categoryName = "Egg Fried Rice SOP",
            items = listOf(
                TrainingModuleItem("Portioning", "Plain oil: 2 scoops Ld 105 | Fresh Egg: 2 pcs | Chao Fan Rice: 600g | Fried Rice Premix: 9g | Spring Onion: 15g (1/9 x 4 clear food pan)"),
                TrainingModuleItem("Eco Kitchen Gen 1", "1. Preheat wok @ Setting #20 (20s) -> 2. Lard oil @ Setting #18 (2:20) -> 3. Add & cook egg until formed @ 2:10 -> 4. Add rice & fast stir @ 2:00 -> 5. Add premix & fast stir @ 1:00 -> 6. Add spring onion @ 0:20 -> 7. Turn OFF IW @ 0:00 (Cooked Temp: At least 75°C)."),
                TrainingModuleItem("Eco Kitchen Gen 2", "1. Preheat wok @ Setting #20 (20s) -> 2. Lard oil @ Setting #18 (2:20) -> 3. Add & cook egg until formed @ 2:10 -> 4. Add rice & fast stir @ 2:00 -> 5. Add premix & fast stir @ 1:00 -> 6. Add spring onion @ 0:20 -> 7. Turn OFF IW @ 0:00 (Cooked Temp: At least 75°C)."),
                TrainingModuleItem("Cooktek", "1. Preheat wok @ Setting #20 (20s) -> 2. Lard oil @ Setting #18 (2:20) -> 3. Add & cook egg until formed @ 2:10 -> 4. Add rice & fast stir @ 2:00 -> 5. Add premix & fast stir @ 1:00 -> 6. Add spring onion @ 0:20 -> 7. Turn OFF IW @ 0:00 (Cooked Temp: At least 75°C).")
            ),
            passingThresholdPercent = 70
        )
    )

    val djModules = listOf(
        TrainingModuleDefinition(
            title = "Dishwashing Machine Opening, Operating & Closing",
            categoryName = "DJ - Dishwashing Machine SOP",
            items = listOf(
                TrainingModuleItem("Opening Procedure", "1. Ihanda ang Cleaning Tool at Chemical na kailangan. Sanitizing Solution and towel."),
                TrainingModuleItem("Opening Procedure", "2. Make sure naka off ang breaker."),
                TrainingModuleItem("Opening Procedure", "3. I-sanitize ang Surface ng Dishwashing Machine gamit ang Yellow Towel with Sanitizing Solution."),
                TrainingModuleItem("Opening Procedure", "4. Let dry, and ready to use."),
                TrainingModuleItem("Operating Procedure", "1. Check Arm Wash and Drainpipe. Dapat walang mga bara."),
                TrainingModuleItem("Operating Procedure", "2. Make sure in-place ang Scrap Accumulator."),
                TrainingModuleItem("Operating Procedure", "3. I-check ang quantity chemicals per gallon, replace if needed. Dapat tama ang lagay ng mga hose (Ecoklen - Red, Ecosan - White, Rinse Dry - Blue)."),
                TrainingModuleItem("Operating Procedure", "4. Turn-ON ang water source. Switch ON main control panel."),
                TrainingModuleItem("Operating Procedure", "5. Press and hold Fill Button upang mag load ang water sa loob ng machine. Release ang button pag umabot na sa Scrap Accumulator ang water."),
                TrainingModuleItem("Operating Procedure", "6. Ilagay ang Wash Racks, paandarin ng isang Cycle ang Dishwashing Machine. Ready to use."),
                TrainingModuleItem("Closing Procedure", "1. Ihanda ang Cleaning Tools at Chemicals na kailangan (Sanitizing Solution, Green and Yellow Towel, White Scrubbing Pad, APC Light Cleaning Solution)."),
                TrainingModuleItem("Closing Procedure", "2. Turn OFF ang unit at i-drain ang water by pulling out Standpipe."),
                TrainingModuleItem("Closing Procedure", "3. Linisin ang Standpipe."),
                TrainingModuleItem("Closing Procedure", "4. Alisin ang Wash Arm and End Caps, hugasan sa running water. Alisin ang bara sa mga nozzles."),
                TrainingModuleItem("Closing Procedure", "5. Ibalik ang Wash Arm and End Caps."),
                TrainingModuleItem("Closing Procedure", "6. Linisin ang Pump Intake Screen using White Scrubbing Pad with APC Light Cleaning Solution, hugasan sa running water."),
                TrainingModuleItem("Closing Procedure", "7. Alisin ang Scrap Accumulator Screen, clean and rinse in running water. Ibalik sa original position."),
                TrainingModuleItem("Closing Procedure", "8. Punasan ang outer part ng Green Towel dipped in APC Light Cleaning Solution."),
                TrainingModuleItem("Closing Procedure", "9. Sanitize gamit ang Yellow Towel with sanitizing solution.")
            ),
            passingThresholdPercent = 70
        ),
        TrainingModuleDefinition(
            title = "Loading, Wares & Small Tools Sanitizing & Destaining",
            categoryName = "DJ - Wares & Small Tools SOP",
            items = listOf(
                TrainingModuleItem("Loading Procedure", "1. Properly soaked ang lilinisin upang mag-loosen ang dirt sa wares."),
                TrainingModuleItem("Loading Procedure", "2. Tama ang loading, hindi overloading."),
                TrainingModuleItem("Loading Procedure", "3. Mag pre-rinse bago ipasok sa dishwashing machine (Water temperature at 49°C)."),
                TrainingModuleItem("Loading Procedure", "4. Pag check sa natapos ng hugasang wares, tools or utensils. Kung may dirt pa, ipasok uli sa Dishwashing Machine."),
                TrainingModuleItem("Destaining Procedure", "1. Fill Dishwashing Sink with 15 gallons or 3/4 level of sink with hot water (Water temp: 60 - 70°C)."),
                TrainingModuleItem("Destaining Procedure", "2. Add Dip-It Destainer then mix (1 tsp using plastic spoon)."),
                TrainingModuleItem("Destaining Procedure", "3. Ilagay ang wares. Soaking hours: minimum of 2 hours or overnight soaking."),
                TrainingModuleItem("Destaining Procedure", "4. After soaking, isalang muli sa dishwashing machine."),
                TrainingModuleItem("Destaining Procedure", "5. After the cycle is finished, let it dry, ilipat sa rack at ilagay sa bawat station. Ready to use."),
                TrainingModuleItem("Soaking Dilution Prep", "1. Put 40 liters of water in sanitizing container, prepare 2 sachets of All Purpose Sanitizer (APS, 100ppm), mix properly, test with chlorine test strip."),
                TrainingModuleItem("Soaking Small Tools (Opening)", "1. Inspect tools/utensils, separate infested/dirty/greasy items on aluminum tray, fully soak all small tools and utensils in sanitizing solution for 2 minutes."),
                TrainingModuleItem("Cleaning Small Tools (Closing)", "1. Wash dirty small tools/utensils in dishwashing machine using open rack (Racking, Pre-rinsing, Washing & Sanitizing), gather in 13x10 food keeper, transfer to stations."),
                TrainingModuleItem("Wares Cleaning Procedure", "1. Sort per type (Bowl to Bowl, Plate to Plate)."),
                TrainingModuleItem("Wares Cleaning Procedure", "2. Soaking sink dilution: 2 APC Sachets + Water (3/4 of sink). Separate slightly and heavily soiled, soak for min 2 mins."),
                TrainingModuleItem("Wares Cleaning Procedure", "3. Separate cutleries and sauce dishes in soaking pan."),
                TrainingModuleItem("Wares Cleaning Procedure", "4. Load wares in racks, pre-rinse (Water temp: 49°C), slide rack into Dishwashing Machine."),
                TrainingModuleItem("Wares Cleaning Procedure", "5. Dry for ~15 mins after cycle, transfer to Wares Organizer."),
                TrainingModuleItem("Spoon & Fork Cleaning", "1. Transfer soaked cutlery to cutlery rack, pre-rinse with overhead spray (avoid overload), slide into Dishwashing Machine, drain & dry without touching food contact surfaces, transfer to cuddy.")
            ),
            passingThresholdPercent = 70
        ),
        TrainingModuleDefinition(
            title = "Big Tools & Compartment Sink Cleaning & Deliming",
            categoryName = "DJ - Big Tools & Sink SOP",
            items = listOf(
                TrainingModuleItem("Sanitizing Solution (Big T&U)", "1. Prepare APS Solution in Sink #2 (2 sachets APS for 100ppm), mix solution, test with chlorine test strip."),
                TrainingModuleItem("Cleaning Big T&U", "1. Wash big tools and utensils using white scrubbing pad and APC in Compartment Sink 2 (Heavily Soiled Wares). Clean least dirty first."),
                TrainingModuleItem("Cleaning Big T&U", "2. Half fill compartment sink 2 with hot water, soak items with hardened dirt/oil. Fill big casseroles/stockpots with hot water."),
                TrainingModuleItem("Cleaning Big T&U", "3. Dip scrubbing pad/brush into Klin 365 Light Cleaning Solution, wash all surfaces."),
                TrainingModuleItem("Cleaning Big T&U", "4. Rinse thoroughly under running water, fully soak in sanitizing sink for 2 minutes, shake off excess water, drip dry on clean rack, transfer to stations."),
                TrainingModuleItem("Compartment Sink Cleaning", "1. Prepare cleaning tools & chemicals: Sanitizing Solution, Green and Yellow Towel, White Scrubbing Pad, APC Light, Face mask, Rubber gloves."),
                TrainingModuleItem("Compartment Sink Cleaning", "2. Drain water, pre-rinse, scrub with White Scrubbing Pad with APC Solution (include faucet, overhead spray, drainage area)."),
                TrainingModuleItem("Compartment Sink Cleaning", "3. Sanitize with Yellow Towel dipped in Sanitizing Solution, let dry."),
                TrainingModuleItem("Compartment Sink Deliming", "1. Wear black rubber gloves and face mask, spray Lime-A-Way on White Scrubbing Pad."),
                TrainingModuleItem("Compartment Sink Deliming", "2. Scrub until lime haze is removed, rinse thoroughly."),
                TrainingModuleItem("Compartment Sink Deliming", "3. Wipe with Green towel, sanitize with Yellow towel in sanitizing solution, air dry.")
            ),
            passingThresholdPercent = 70
        ),
        TrainingModuleDefinition(
            title = "Centralized & Floor Mounted Grease Trap Cleaning",
            categoryName = "DJ - Grease Trap SOP",
            items = listOf(
                TrainingModuleItem("Centralized Grease Trap", "1. Prepare garbage container with trash liner, wear black rubber gloves and face mask."),
                TrainingModuleItem("Centralized Grease Trap", "2. Carefully open grease trap cover, lift basket strainer, drain and pull out."),
                TrainingModuleItem("Centralized Grease Trap", "3. Remove and dispose solid waste, tilt drained basket strainer, pour water, scrub with White Scrubbing Pad and APC Heavy, rinse thoroughly."),
                TrainingModuleItem("Centralized Grease Trap", "4. Put 1 pail of ice in chamber, leave for 3 minutes to solidify grease."),
                TrainingModuleItem("Centralized Grease Trap", "5. Remove solidified grease/solid waste from chamber, scrub using Push Brush with APC Heavy, brush and rinse with water."),
                TrainingModuleItem("Centralized Grease Trap", "6. Reinstall basket strainer, close cover, clean area with Push Brush, Squeegee and Green Mop, dispose garbage, clean tools."),
                TrainingModuleItem("Floor Mounted Grease Trap", "1. Prepare trash bin with liner, wear face mask and black rubber gloves, carefully open cover."),
                TrainingModuleItem("Floor Mounted Grease Trap", "2. Lift strainer basket, drain, remove and dispose solid wastes."),
                TrainingModuleItem("Floor Mounted Grease Trap", "3. Remove partition and strainer basket, bring to slop sink area and clean."),
                TrainingModuleItem("Floor Mounted Grease Trap", "4. Put 1/2 pail of ice in chamber for 3 mins to solidify grease, remove contents using improvised skimmer."),
                TrainingModuleItem("Floor Mounted Grease Trap", "5. Scrub grease trap wall using dedicated White Scrubbing Pad with APC Heavy, rinse thoroughly."),
                TrainingModuleItem("Floor Mounted Grease Trap", "6. Clean cover at slop sink, reinstall partition and strainer basket, replace cover."),
                TrainingModuleItem("Floor Mounted Grease Trap", "7. Clean area with Push Brush and Green Mop, dispose garbage bags, clean tools and return to Utility Room.")
            ),
            passingThresholdPercent = 70
        )
    )

    val haloHaloModules = listOf(
        TrainingModuleDefinition(
            title = "Portioning of Halo-Halo Ingredients",
            categoryName = "Halo-Halo - Portioning SOP",
            items = listOf(
                TrainingModuleItem("Small Halo-Halo Portioning", "1. Pandan Jelly: 1 Tbsp"),
                TrainingModuleItem("Small Halo-Halo Portioning", "2. Red Sago: 1 Tbsp"),
                TrainingModuleItem("Small Halo-Halo Portioning", "3. Banana Syrup: 2 Tsp"),
                TrainingModuleItem("Small Halo-Halo Portioning", "4. Banana: 2 pcs"),
                TrainingModuleItem("Small Halo-Halo Portioning", "5. Macapuno: 1 scoop macapuno scooper"),
                TrainingModuleItem("Small Halo-Halo Portioning", "6. Ube paste: 1 scoop macapuno scooper"),
                TrainingModuleItem("Small Halo-Halo Portioning", "7. Bean Mix: 2 Tsp"),
                TrainingModuleItem("Small Halo-Halo Portioning", "8. Langka Syrup: 1 Tsp"),
                TrainingModuleItem("Small Halo-Halo Portioning", "9. Langka: 1 pc"),
                TrainingModuleItem("Medium Halo-Halo Portioning", "1. Pandan Jelly: 1 Tbsp"),
                TrainingModuleItem("Medium Halo-Halo Portioning", "2. Red Sago: 1 Tbsp"),
                TrainingModuleItem("Medium Halo-Halo Portioning", "3. Banana Syrup: 2 Tsp"),
                TrainingModuleItem("Medium Halo-Halo Portioning", "4. Banana: 2 pcs"),
                TrainingModuleItem("Medium Halo-Halo Portioning", "5. Nata De Coco: 2 pcs"),
                TrainingModuleItem("Medium Halo-Halo Portioning", "6. Macapuno: 1 scoop macapuno scooper"),
                TrainingModuleItem("Medium Halo-Halo Portioning", "7. Ube paste: 1 scoop macapuno scooper"),
                TrainingModuleItem("Medium Halo-Halo Portioning", "8. Bean Mix: 2 Tsp"),
                TrainingModuleItem("Medium Halo-Halo Portioning", "9. Langka Syrup: 2 Tsp"),
                TrainingModuleItem("Medium Halo-Halo Portioning", "10. Langka: 2 pcs")
            ),
            passingThresholdPercent = 70
        ),
        TrainingModuleDefinition(
            title = "Milk Mix, Leche Flan, Macapuno & Pinipig Preparation",
            categoryName = "Halo-Halo - Toppings Prep",
            items = listOf(
                TrainingModuleItem("Milk Mix Prep", "1. Kumuha ng required ingredients: Milk enhancer - 1 pack | Alpine milk - 5 cans."),
                TrainingModuleItem("Milk Mix Prep", "2. Remove can label at hugasan ang top portion ng tin can. Tuyuin gamit ang absorbent paper, buksan at least 1/2 ng lid gamit ang can opener (avoid colonial/butcher knife)."),
                TrainingModuleItem("Milk Mix Prep", "3. Pour open cans sa camsquare. Partially open milk enhancer, pour in at i-squeeze out para ma-ensure ang right ratio."),
                TrainingModuleItem("Milk Mix Prep", "4. Mix thoroughly using wire whisk for at least 20 secs or until consistent. Transfer sa 1/6x4 clear food pan sa UCR pan rail, cover remaining at ilagay sa chiller (Staging time: 8 hours)."),
                TrainingModuleItem("Slicing of Leche Flan", "1. Kumuha ng required na leche flan, partially cut then ilagay sa food keeper."),
                TrainingModuleItem("Slicing of Leche Flan", "2. Gamit ang leche flan slicer, itapat sa leche flan, press gently, then remove slicer slowly."),
                TrainingModuleItem("Slicing of Leche Flan", "3. Ilipat sa 1/3 x 2.5 clear food pan, transfer sa pan rail at update staging time (Staging time: 8 hours)."),
                TrainingModuleItem("Thawing of Macapuno", "1. Get frozen macapuno from freezer and transfer in chiller."),
                TrainingModuleItem("Thawing of Macapuno", "2. Thaw for 4 hours in chiller (Secondary Shelf life: Date thawed + 24 hours)."),
                TrainingModuleItem("Cooking of Pinipig", "1. Kumuha ng pinipig at buksan gamit ang kitchen shears. Pre-heat ang Teflon wok sa Low-pressure burner."),
                TrainingModuleItem("Cooking of Pinipig", "2. Mag-timbang ng required quantity ng pinipig then transfer sa Teflon wok."),
                TrainingModuleItem("Cooking of Pinipig", "3. Set sa high flame, lutuin for 2 mins, flip and stir pinipig gamit ang plastic food turner."),
                TrainingModuleItem("Cooking of Pinipig", "4. When timer rings, set sa medium ang burner, stir for another 2 minutes."),
                TrainingModuleItem("Cooking of Pinipig", "5. When done, ilipat sa stainless food pan, lagyan ng 1 teaspoon, transfer sa halo station. Excess toasted pinipig: store in food keeper (Staging time: 24 hours).")
            ),
            passingThresholdPercent = 70
        ),
        TrainingModuleDefinition(
            title = "Preparation & Cooking of Pandan Jelly",
            categoryName = "Halo-Halo - Pandan Jelly SOP",
            items = listOf(
                TrainingModuleItem("Portioning Table", "1/2 Batch: Pandan Jelly Powder 400g, Filtered Water 2 Liters | Full Batch: Pandan Jelly Powder 800g, Filtered Water 4 Liters."),
                TrainingModuleItem("Cooking Procedure", "1. Prepare all tools, utensils, and raw materials. Preportion filtered water and pandan jelly powder."),
                TrainingModuleItem("Cooking Procedure", "2. Pour Filtered water in stock pot #20, add pandan jelly powder, stir using wire whisk."),
                TrainingModuleItem("Cooking Procedure", "3. Ilagay sa LPB burner, buksan ang apoy medium flame, continue stirring hanggang mag-simmer."),
                TrainingModuleItem("Cooking Procedure", "4. When it simmers, start timer for 1 min and continue stirring."),
                TrainingModuleItem("Cooking Procedure", "5. When timer rings, turn off flame, remove from LPB, scoop with clean 4oz ladle into food keeper (10x7 food keeper = 3 scoops; 5x4 food keeper = 1 scoop)."),
                TrainingModuleItem("Cooking Procedure", "6. Cool down for 20 minutes."),
                TrainingModuleItem("Cutting Procedure", "1. Ilagay ang pandan jelly sa malinis na white chopping board."),
                TrainingModuleItem("Cutting Procedure", "2. Cut gamit ang kitchen knife lengthwise at crosswise (10x7 food keeper: 16 lengthwise x 16 crosswise; 5x4 food keeper: 12 lengthwise x 10 crosswise)."),
                TrainingModuleItem("Cutting Procedure", "3. Transfer sa malinis na food keeper after cutting (Staging time Chiller: 2 days; in 1/6x4 clear food pan: 24 hours in chiller).")
            ),
            passingThresholdPercent = 70
        ),
        TrainingModuleDefinition(
            title = "Preparation & Assembly of Pineapple Juice",
            categoryName = "Beverage - Pineapple Juice SOP",
            items = listOf(
                TrainingModuleItem("Preparation Procedure", "1. Prepare ingredients and tools. Pour 150g refined sugar into camsquare."),
                TrainingModuleItem("Preparation Procedure", "2. Add 1/2 tsp (level) taste sense plus powder into camsquare with refined sugar. Mix taste sense & refined sugar."),
                TrainingModuleItem("Preparation Procedure", "3. Pour 1.5 liters of filtered water into camsquare with refined sugar & taste sense. Stir using wire whip until dissolved."),
                TrainingModuleItem("Preparation Procedure", "4. Remove can label, clean can in running filtered water, open can with opener, pour contents into camsquare."),
                TrainingModuleItem("Preparation Procedure", "5. Add 1.5 kg half-dice ice into mixture, stir using wire whip until ice melts (Approx. mixing time: 2-3 mins)."),
                TrainingModuleItem("Preparation Procedure", "6. Transfer to bowl of designated juice dispenser (Draw Temp: at most 10°C / 50°F; Staging: 8 hours in dispenser)."),
                TrainingModuleItem("Assembly Dine-In", "1. Get clean & dry tumbler, pour half-dice ice with clean ice shovel (Regular: 50g / 3\" from rim; Medium: 75g / 3-3/4\" from rim)."),
                TrainingModuleItem("Assembly Dine-In", "2. Dispense pineapple juice from dispenser (Regular: 220g / 1\" from brim; Medium: 325g / 1\" from brim). Serve immediately (Serving Temp: at most 6°C / 42.8°F)."),
                TrainingModuleItem("Assembly Take-Out", "1. Get clean & dry paper cup, pour half-dice ice (Regular: 50g / 3\" from rim; Medium: 75g / 3\" from rim)."),
                TrainingModuleItem("Assembly Take-Out", "2. Dispense pineapple juice (Regular: 220g / 1\" from brim; Medium: 325g / 3/4\" from brim). Cover with lid & serve immediately.")
            ),
            passingThresholdPercent = 70
        ),
        TrainingModuleDefinition(
            title = "Tea Extract, Creamy Tea Mix & Caramelized Tapioca Pearls",
            categoryName = "Beverage - Tea & Pearls Prep",
            items = listOf(
                TrainingModuleItem("Tea Extract Prep", "1. Portioning: Tea Leaves 30g, Filtered Water 1.5L."),
                TrainingModuleItem("Tea Extract Prep", "2. Measure required filtered water and pour into water container of brewer."),
                TrainingModuleItem("Tea Extract Prep", "3. Place filter paper in clean filter pan, pour 30g tea leaves, spread evenly, insert filter pan into brewer."),
                TrainingModuleItem("Tea Extract Prep", "4. Place decanter at lower heating plate, press 'start push' button, let drip to last drop (Staging time: 3 hours on hot plate)."),
                TrainingModuleItem("Creamy Tea Mix Prep", "1. Weigh 1.2kg Tea Extract in camsquare using 6kg digital scale."),
                TrainingModuleItem("Creamy Tea Mix Prep", "2. Add 2 packs Milk Tea Premix and stir until dissolved."),
                TrainingModuleItem("Creamy Tea Mix Prep", "3. Add 500g half-dice ice, stir until ice melts, transfer to service pitcher and cover (Staging time: 4 hours room temp)."),
                TrainingModuleItem("Caramelized Tapioca Pearls", "1. Weigh 500g Tapioca Pearls in 10x7 food keeper for 1/2 batch (Secondary shelf life unopened: Date transferred + 7 days)."),
                TrainingModuleItem("Caramelized Tapioca Pearls", "2. Boil filtered water using high flame, add Tapioca Pearls, stir & cover. Adjust to medium flame, start 25-minute timer."),
                TrainingModuleItem("Caramelized Tapioca Pearls", "3. At 25 mins: stir, cover, start 20-minute timer. When 20 mins ends: turn off flame, stir, cover, start 30-minute timer."),
                TrainingModuleItem("Caramelized Tapioca Pearls", "4. Drain in colander, return pearls to casserole, add caramel syrup, stir evenly."),
                TrainingModuleItem("Caramelized Tapioca Pearls", "5. Turn on high flame without cover, start timer; when small bubbles appear, stir until countdown ends."),
                TrainingModuleItem("Caramelized Tapioca Pearls", "6. Turn off flame, transfer to food keeper, partially cover for 5 mins. Transfer to 1/6x4 clear food pan using 150g ladle, place 1 tbsp shovel, place on top of ice cream freezer (Staging time: 6 hours).")
            ),
            passingThresholdPercent = 70
        ),
        TrainingModuleDefinition(
            title = "Assembly Procedure of Pearl Milk Tea",
            categoryName = "Beverage - Pearl Milk Tea SOP",
            items = listOf(
                TrainingModuleItem("Milk Tea Portioning (With Mix)", "Small (12 oz): 150g ice, 1 tbsp pearls (25-26g / 13-15 pcs), 150 ml Creamy Tea Mix"),
                TrainingModuleItem("Milk Tea Portioning (With Mix)", "Regular (16 oz): 200g ice, 2 tbsp pearls (50-52g / 26-30 pcs), 175 ml Creamy Tea Mix"),
                TrainingModuleItem("Milk Tea Portioning (With Mix)", "Large (22 oz): 300g ice, 2 tbsp pearls (50-52g / 26-30 pcs), Two (2) 125 ml Creamy Tea Mix"),
                TrainingModuleItem("Assembly Procedure (With Mix)", "1. Wear plastic gloves, get clean paper cup, fill with half-dice ice up to 1/2 inch from rim."),
                TrainingModuleItem("Assembly Procedure (With Mix)", "2. Scoop Caramelized Tapioca Pearls using 1 tbsp into cup."),
                TrainingModuleItem("Assembly Procedure (With Mix)", "3. Measure Creamy Tea Mix in bouncer cup, pour into paper cup, put lid & serve with big straw (Serving Temp: at most 10°C / 50°F)."),
                TrainingModuleItem("Milk Tea Portioning (Without Mix)", "Small (12 oz): 3 oz Tea Extract, 1/4 blue measuring cup Milk Tea Premix, 150g ice, 1 tbsp pearls"),
                TrainingModuleItem("Milk Tea Portioning (Without Mix)", "Regular (16 oz): 125 ml Tea Extract, 1/3 blue measuring cup Milk Tea Premix, 200g ice, 2 tbsp pearls"),
                TrainingModuleItem("Milk Tea Portioning (Without Mix)", "Large (22 oz): 175 ml Tea Extract, Two (2) 1/4 blue measuring cup Milk Tea Premix, 300g ice, 2 tbsp pearls"),
                TrainingModuleItem("Assembly Procedure (Without Mix)", "1. Wear plastic gloves, measure Tea Extract using bouncer cup into cup."),
                TrainingModuleItem("Assembly Procedure (Without Mix)", "2. Scoop milk tea premix using blue measuring cup, transfer to cup, stir until dissolved."),
                TrainingModuleItem("Assembly Procedure (Without Mix)", "3. Fill with half-dice ice up to 1/2 inch from rim, scoop Caramelized Tapioca Pearls, put lid & serve immediately with big straw. For Take-Out: put in paper bag (single) or soda carrier (2 orders).")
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
        if (clean.contains("backup") || clean.contains("bu")) {
            return backupModules
        }
        if (clean.contains("cic") || clean.contains("cleaning")) {
            return cicModules
        }
        if (clean == "so" || clean.contains("stir") || clean.contains("fry station") || clean.contains("short order")) {
            return soModules
        }
        if (clean == "dj" || clean.contains("dish") || clean.contains("dishwasher") || clean.contains("dishwashing")) {
            return djModules
        }
        if (clean.contains("halo") || clean.contains("milksha") || clean.contains("soda") || clean.contains("beverage") || clean.contains("dessert")) {
            return haloHaloModules
        }
        if (clean.contains("buzzer") || clean.contains("busser") || clean.contains("bussing") || clean == "bz") {
            return buzzerModules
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
