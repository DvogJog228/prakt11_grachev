enum class OrderStatus {
    PENDING,
    CONFIRMED,
    SHIPPED,
    DELIVERED,
    CANCELLED;

    fun isCancellable(): Boolean {
        return this == PENDING || this == CONFIRMED
    }

    fun getStatusColor(): String {
        return  when(this) {
            PENDING -> "🟡 Желтый"
            CONFIRMED -> "🔵 Синий"
            SHIPPED -> "🟠 Оранжевый"
            DELIVERED -> "🟢 Зеленый"
            CANCELLED -> "🔴 Красный"
        }
    }

    fun isvisibleToCustomer(): Boolean {
        return  this != CANCELLED
    }

    fun nextStatus(): OrderStatus {
        return when(this){
            PENDING -> CONFIRMED
            CONFIRMED -> SHIPPED
            SHIPPED -> DELIVERED
            DELIVERED -> DELIVERED
            CANCELLED -> CANCELLED
        }
    }
}