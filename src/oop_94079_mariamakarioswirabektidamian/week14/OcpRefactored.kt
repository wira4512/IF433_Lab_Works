package oop_94079_mariamakarioswirabektidamian.week14

interface DiscountStartegy {
    fun apply(price: Double): Double
}

class StudentDiscount : DiscountStartegy {
    override fun apply(price: Double) = price * 0.80
}

class MemberDiscount : DiscountStartegy {
    override fun apply(price: Double) = price * 0.85
}

class SeniorDiscount : DiscountStartegy {
    override fun apply(price: Double) = price * 0.75
}