package oop_94079_mariamakarioswirabektidamian.week12

sealed class FeederException(msg: String) : Exception(msg)

// Custom Exception ketika stok makanan tidak cukup
class FoodEmptyException(requested: Int, available: Int) :
    FeederException("Kibble tidak cukup! Diminta $requested gr, sisa $available gr")

// Custom Exception ketika dispenser macet
class DispenserJamException :
    FeederException("Wadah dispenser tersangkut/macet!")