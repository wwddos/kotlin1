fun main() {
    val likess = readln()?.toIntOrNull()
    println("Введите количество лайков: ")
    val likes = readln().toInt()

    val text = when {
        likes % 10 == 1 && likes % 100 != 11 -> "лайк"
        likes % 10 in 2..4 && (likes % 100 < 10 || likes % 100 >= 20) -> "лайка"
        else -> "лайков"
    }

    println("$likes $text")
}