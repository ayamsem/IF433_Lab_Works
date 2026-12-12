
package oop_132609_Raymond_Jacob_Apanov_Saragih.week01

fun main() {
    val gameTitle = "Cyberpunk 2077"
    val price = 600000
    val userNote: String? = null

    val discount = calculateDiscount(price)
    val finalPrice = price - (price * discount / 100)

    printReceipt(
        title = gameTitle,
        finalPrice = finalPrice,
        note = userNote
    )
}

fun calculateDiscount(price: Int) =
    if (price > 500000) 20 else 10

fun printReceipt(
    title: String,
    finalPrice: Int,
    note: String?
) {
    println("=== STEAMKW RECEIPT ===")
    println("Game: $title")
    println("Harga Akhir: Rp$finalPrice")
    println("Catatan: ${note ?: "Tidak ada catatan"}")
}
