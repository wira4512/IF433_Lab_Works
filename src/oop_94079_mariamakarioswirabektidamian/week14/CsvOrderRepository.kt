package oop_94079_mariamakarioswirabektidamian.week14

import java.io.File

class CsvOrderRepository : OrderRepository {

    private val file = File("orders.csv")

    override fun saveOrder(
        itemName: String,
        finalPrice: Double,
        customerType: String
    ) {
        file.bufferedWriter().use { writer ->
            writer.appendLine("$itemName,$finalPrice,$customerType")
        }
    }
}