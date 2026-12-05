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
