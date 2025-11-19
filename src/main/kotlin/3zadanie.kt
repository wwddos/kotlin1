fun main() {
    println("Введите сумму покупки в рублях: ")
    val amount = readln()?.toDoubleOrNull()

    if (amount == null) {
        println("Некорректный ввод суммы.")
        return
    }

    println("Являетесь ли вы постоянным покупателем? (да/нет): ")
    val isRegular = readln() == "да"

    var discount = 0.0

    if (amount >= 1001 && amount <= 10000) {
        discount = 100.0
    } else if (amount > 10000) {
        discount = amount * 0.05
    }

    if (isRegular == true) {
        discount += (amount - discount) * 0.01
    }

    val finalAmount = amount - discount

    println("Сумма покупки: $amount руб.")
    println("Скидка: $discount руб.")
    println("Итого к оплате: ${String.format("%.2f", finalAmount)} руб.")
}