abstract class PizzaCity (
    val neapolitianPizzaPrice: Double, val romanPizzaPrice: Double,
    val sicilianPizzaPrice: Double, val tyroleanPizzaPrice: Double
) {
    var neapolitianPizzaPrice = 0
    var romanPizzaPrice = 0
    var sicilianPizzaPrice = 0
    var tyroleanPizzaPrice = 0

    abstract fun neapolitianPizzaSale()
    abstract fun romanPizzaSale()
    abstract fun sicilianPizzaSale()
    abstract fun tyroleanPizzaSale()
}

fun showStatistics() {
    println("Продано сицилийской пиццы: $sicilianPizzaCount")
    println("Продано неаполитанской пиццы: $neapolitanPizzaCount")
    println("Продано римской пиццы: $romanPizzaCount")
    println("Продано тирольская пиццы: $tyroleanPizzaCount")

    val money = neapolitianPizzaCount * neapolitianPizzaPrice + romanPizzaCount * romanPizzaPrice +
            sicilianPizzaCount * sicilianPizzaPrice + $tyroleanPizzaCount * tyroleanPizzaPrice

    println("Всего заработано денег: $money")
}