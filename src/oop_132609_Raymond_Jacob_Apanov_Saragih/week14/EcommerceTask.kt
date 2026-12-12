
package oop_132609_Raymond_Jacob_Apanov_Saragih.week14

import java.io.File

interface OrderRepository {
    fun saveOrder(
        itemName: String,
        finalPrice: Double,
        customerType: String
    )
}

class CsvOrderRepository : OrderRepository {
    private val file = File("orders.csv")

    override fun saveOrder(
        itemName: String,
        finalPrice: Double,
        customerType: String
    ) {
        file.bufferedWriter(
            Charsets.UTF_8,
            1024,
            true
        ).use {
            it.appendLine("$itemName,$finalPrice,$customerType")
        }
    }
}

interface NotificationService {
    fun sendNotification(itemName: String)
}

class EmailNotifier : NotificationService {
    override fun sendNotification(itemName: String) {
        println("Email sent: Your order $itemName is confirmed!")
    }
}

class SafeOrderProcessor(
    private val repo: OrderRepository,
    private val notifier: NotificationService
) {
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

        repo.saveOrder(itemName, finalPrice, customerType)
        notifier.sendNotification(itemName)
    }
}

fun main() {
    val processor = SafeOrderProcessor(
        repo = CsvOrderRepository(),
        notifier = EmailNotifier()
    )

    processor.processOrder(
        itemName = "Mechanical Keyboard",
        price = 750000.0,
        customerType = "VIP"
    )
}
