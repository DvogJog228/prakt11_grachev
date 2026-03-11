fun main()
{
    println("\n\n===== 1 =====")

    val myPizza = PizzaSize.MEDIUM
    println("1. Размер: ${myPizza.name}")
    println("2. ${myPizza.getDescription()}")
    println("3. Цена с 2 начинками: ${myPizza.calculateFinalPrice(2)}")
    println("4. Это семейная? ${myPizza.ifFamilySize()}")
    println("5. Следующий размер: ${myPizza.nextSize()}")

    println("\n----- Проверка всех размеров -----")
    for (size in PizzaSize.values()) {
        println("${size.name}: ${size.getDescription()} | Семейный? ${size.ifFamilySize()}")
    }

    println("\n\n===== 2 =====")

    val currentStatus = OrderStatus.SHIPPED
    println("1. Текущий статус: ${currentStatus.name}")
    println("2. Цвет в UI: ${currentStatus.getStatusColor()}")
    println("3. Виден клиенту? ${currentStatus.isvisibleToCustomer()}")
    println("4. Можно отменить? ${currentStatus.isCancellable()}")
    println("5. Следующий статус: ${currentStatus.nextStatus()}")

    println("\n----- Проверка отменв для разных статусов -----")
    val testStatuses = listOf(OrderStatus.PENDING, OrderStatus.CONFIRMED, OrderStatus.SHIPPED)
    for (status in testStatuses) {
        println("$status: ожно отменить? ${status.isCancellable()}, виден? ${status.isvisibleToCustomer()}")
    }

    println("\n\n===== 3 =====")

    val today = WeekDay.WEDNESDAY
    val weekend = WeekDay.SATURDAY

    println("1. Сегодня ($today):")
    println("2. Задача: ${today.getTask()}")
    println("3. Это начало недели? ${today.isStartOfWeek()}")
    println("4. Дней до выходных: ${today.daysUntilWeelend()}")
    println("5. Рабочий день? ${today.isWorkDay()}")

    println("\nВыходной (${weekend}:)")
    println("1. Задача: ${weekend.getTask()}")
    println("2. Это начало недели? ${weekend.isStartOfWeek()}")
    println("3. Дней до выходных: ${weekend.daysUntilWeelend()}")
    println("4. Рабочий день? ${weekend.isStartOfWeek()}")

    println("\n----- Все дни недели -----")
    for (day in WeekDay.values()) {
        println("${day.name}: НАчало недели? ${day.isStartOfWeek()} | Рабочий? ${day.isWorkDay()} | Задача: ${day.getTask()}")
    }
}