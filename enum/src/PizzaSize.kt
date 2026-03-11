enum class PizzaSize(val diameter: Int, val basePrice: Double) {
    SMALL(25, 10.99),
    MEDIUM(30, 14.99),
    LARGE(35, 18.99),
    EXTRA_LARGE(40, 22.99);

    fun calculateFinalPrice(toppingsCount: Int): Double {
        return  basePrice + (toppingsCount * 1.5)
    }

    fun  getDescription(): String {
        return  "$name пицца: ${diameter}см, от $basePrice$"
    }

    fun ifFamilySize(): Boolean {
        return this == LARGE || this == EXTRA_LARGE
    }

    fun nextSize(): PizzaSize? {
        return  when(this) {
            SMALL -> MEDIUM
            MEDIUM -> LARGE
            LARGE -> EXTRA_LARGE
            EXTRA_LARGE -> null
        }
    }
}