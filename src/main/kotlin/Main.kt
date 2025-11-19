fun main() {
    var sum = readln()?.toIntOrNull()

    print("Введите сумму перевода в рублях: ")
    val amount = readln().toDouble()

    val minCommission = 35.0

    val commissionPercentage = 0.75 / 100

    val calculatedCommission = commissionPercentage * amount

    val finalCommission = Math.max(minCommission, calculatedCommission)

    println("Комиссия составит ${String.format("%.2f", finalCommission)} руб.")
}