enum class WeekDay(val isWeekend: Boolean) {
    MONDAY(false) {
        override  fun getTask(): String = "Планерка в 10:00"
    },
    TUESDAY(false) {
        override  fun getTask(): String = "Созвон с клиентом"
    },
    WEDNESDAY(false) {
        override  fun getTask(): String = "Середина недели, пишем код"
    },
    THURSDAY(false) {
        override  fun getTask(): String = "Сдача отчетов"
    },
    FRIDAY(false) {
        override  fun getTask(): String = "Фридрей- митинг"
    },
    SATURDAY(false) {
        override  fun getTask(): String = "Отдых, йога"
    },
    SUNDAY(false) {
        override  fun getTask(): String = "Подготовка к недели"
    };

    abstract fun getTask(): String

    fun isStartOfWeek(): Boolean = this == MONDAY

    fun daysUntilWeelend(): Int {
        return when(this) {
            MONDAY -> 5
            TUESDAY -> 4
            WEDNESDAY -> 3
            THURSDAY -> 2
            FRIDAY -> 1
            SATURDAY, SUNDAY -> 0
        }
    }

    fun isWorkDay(): Boolean = !isWeekend
}