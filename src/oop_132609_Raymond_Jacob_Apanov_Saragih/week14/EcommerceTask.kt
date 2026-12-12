package oop_132609_Raymond_Jacob_Apanov_Saragih.week14

import java.io.File

class BadOrderProcessor {
    fun processOrder(
        itemName: String,
        price: Double,
        customerType: String
    ) {
        val finalPrice = when (customerType) {
            "VIP" -> price * 0.90
            "REGULAR" -> price
            else -> price
        }

        println("Processing order: $itemName")
        println("Final Price: $finalPrice")

        val file = File("orders.csv")
        file.appendText("$itemName,$finalPrice,$customerType\n")

        println("Email sent: Your order $itemName is confirmed!")
    }
}

fun main() {
    val processor = BadOrderProcessor()

    processor.processOrder(
        "Mechanical Keyboard",
        750000.0,
        "VIP"
    )
}
