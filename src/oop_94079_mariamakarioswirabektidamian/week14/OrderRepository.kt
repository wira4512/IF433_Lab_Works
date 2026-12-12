package oop_94079_mariamakarioswirabektidamian.week14

interface OrderRepository {
    fun saveOrder(
        itemName: String,
        finalPrice: Double,
        customerType: String
    )
}