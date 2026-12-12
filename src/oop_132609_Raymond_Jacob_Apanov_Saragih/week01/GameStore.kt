package oop_132609_Raymond_Jacob_Apanov_Saragih.week01

fun main() {
    val gameTitle = "Cyberpunk 2077"
    val price = 600000

    val discount = calculateDiscount(price)
    val finalPrice = price - (price * discount / 100)

    println("Game: $gameTitle")
    println("Harga: Rp$price")
    println("Diskon: $discount%")
    println("Harga Akhir: Rp$finalPrice")
}

fun calculateDiscount(price: Int) =
    if (price > 500000) 20 else 10
