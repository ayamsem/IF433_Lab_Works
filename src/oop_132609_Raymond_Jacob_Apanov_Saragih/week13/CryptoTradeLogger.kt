package oop_132609_Raymond_Jacob_Apanov_Saragih.week13

import java.io.File
import java.io.FileNotFoundException

data class TradeRecord(
    val id: Int,
    val symbol: String,
    val type: String,
    val margin: Double,
    val pnl: Double
)

fun TradeRecord.toCsv(): String = "$id,$symbol,$type,$margin,$pnl"
fun fromCsvTrade(line: String): TradeRecord? {
    return try {
        val parts = line.split(",")
        TradeRecord(
            id = parts[0].trim().toInt(),
            symbol = parts[1].trim(),
            type = parts[2].trim(),
            margin = parts[3].trim().toDouble(),
            pnl = parts[4].trim().toDouble()
        )
    } catch (e: Exception) {
        println("(Log) Data korup diabaikan: $line")
        null
    }

}

fun saveTrades(trades: List<TradeRecord>, path: String) {
    File(path).printWriter().use { writer ->
        trades.forEach { trade ->
            writer.println(trade.toCsv())
        }
    }
}



fun loadTrades(path: String): List<TradeRecord> {
    return try {
        File(path).readLines()
            .filter { it.isNotBlank() }
            .mapNotNull { fromCsvTrade(it) }
    } catch (e: FileNotFoundException) {
        println("Error: File histori trade tidak ditemukan!")
        emptyList()
    }
}

fun main() {
    val path = "crypto_trades.csv"
    val trades = listOf(
        TradeRecord(id = 1, symbol = "BTCUSDT", type = "Long", margin = 500.0, pnl = 45.5),
        TradeRecord(id = 2, symbol = "ETHUSDT", type = "Short", margin = 300.0, pnl = -12.0),
        TradeRecord(id = 3, symbol = "SOLUSDT", type = "Long", margin = 200.0, pnl = 18.25)
    )

    saveTrades(trades, path)
    File(path).appendText("CORRUPT_ID, DOGEUSDT, Hold, XX,YY\n")

    val loadedData = loadTrades(path)
    println("\n=== LOADED VALID TRADES ===")
    loadedData.forEach { println(it) }

    val totalPnl = loadedData.sumOf { it.pnl }
    println("Total PnL: $totalPnl")
}


