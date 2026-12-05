package oop_94079_mariamakarioswirabektidamian.week13
import java.io.File
import java.io.FileNotFoundException

// ==========================================
// 1. MODEL DATA
// ==========================================

data class TradeRecord(
    val id: Int,
    val symbol: String,
    val type: String,
    val margin: Double,
    val pnl: Double
)

// ==========================================
// 2. SERIALIZATION (EXTENSION FUNCTION)
// ==========================================

fun TradeRecord.toCsv(): String {
    return "$id,$symbol,$type,$margin,$pnl"
}

fun fromCsvTrade(line: String): TradeRecord? {
    return try {
        val data = line.split(",")

        TradeRecord(
            id = data[0].toInt(),
            symbol = data[1],
            type = data[2],
            margin = data[3].toDouble(),
            pnl = data[4].toDouble()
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
        File(path).readLines().mapNotNull {
            fromCsvTrade(it)
        }
    } catch (e: FileNotFoundException) {
        println("(Log) File tidak ditemukan: $path")
        emptyList()
    }
}

fun main() {

    // Simulated trade records
    val trades = listOf(
        TradeRecord(
            id = 1,
            symbol = "BTCUSDT",
            type = "Long",
            margin = 100.0,
            pnl = 25.50
        ),
        TradeRecord(
            id = 2,
            symbol = "ETHUSDT",
            type = "Short",
            margin = 200.0,
            pnl = 40.75
        ),
        TradeRecord(
            id = 3,
            symbol = "SOLUSDT",
            type = "Long",
            margin = 150.0,
            pnl = -12.25
        )
    )

    // Save trades to CSV
    val path = "crypto_trades.csv"
    saveTrades(trades, path)

    println("=== CRYPTO TRADE LOGGER ===")
    println("Data transaksi berhasil disimpan.")

    File(path).appendText(
        "CORRUPT_ID,DOGEUSDT,Hold,XX,YY\n"
    )

    println("\n=== LOADING TRADE HISTORY ===")

    val loadedData = loadTrades(path)

    val totalPnl = loadedData.sumOf { it.pnl }

    println("\n=== VALID TRANSACTION HISTORY ===")

    loadedData.forEach { trade ->
        println(
            "ID: ${trade.id} | " +
                    "Symbol: ${trade.symbol} | " +
                    "Type: ${trade.type} | " +
                    "Margin: ${trade.margin} | " +
                    "PnL: ${trade.pnl}"
        )
    }

    println("\n==== TOTAL PnL BERSIH: $totalPnl ====")
}
