package oop_94079_mariamakarioswirabektidamian.week14

class VipPricing : PricingStrategy {

    override fun calculate(price: Double): Double {
        return price * 0.90
    }
}