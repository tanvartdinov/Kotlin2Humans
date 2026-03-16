fun main() {
    val likesCount = 81
    val rightWord = when {
        likesCount % 100 == 11 -> "людям"
        likesCount % 10 == 1 -> "человеку"
        else -> "людям"
    }
    println("Понравилось $likesCount $rightWord")
}