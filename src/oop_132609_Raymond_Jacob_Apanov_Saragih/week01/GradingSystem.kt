package oop_132609_Raymond_Jacob_Apanov_Saragih.week01

fun main(args: Array<String>) {
    val name = "John Thor"
    val score = 85

    println("Nama: $name")
    println("Nilai: $score")

    val grade = when (score) {
        in 80..100 -> "A"
        in 70..79 -> "B"
        in 60..69 -> "C"
        else -> "D"
    }

    println("Grade: $grade")
    println("Status: ${calculateStatus(score)}")

    val studentId: String? = null
    val idLength = studentId?.length ?: 0

    println("Panjang ID: $idLength")
}

fun calculateStatus(score: Int) =
    if (score > 75) "Lulus" else "Tidak Lulus"
