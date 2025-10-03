

// the main function
fun main() {
    val appName = "HelloCounter"
    var count = 0
    println("Nom app: $appName, count=$count")

    val resultatLabel = levelLabel(15)
    println(resultatLabel)

    val resultatSum = sum0to(10)
    println(resultatSum)
}

fun levelLabel(level: Int): String = when {
    level <= 0 -> "Niveau Invalide"
    level in 1..10 -> "Débutant"
    level in 11..50 -> "Intermédiaire"
    level in 51..99 -> "Avancé"
    else -> "Expert"
}

fun sum0to(n: Int): Int {
    require(n >= 0) { "Le nombre doit être positif ou nul." }
    var total = 0
    for (number in 0..n) {
        total += number
    }
    return total
}