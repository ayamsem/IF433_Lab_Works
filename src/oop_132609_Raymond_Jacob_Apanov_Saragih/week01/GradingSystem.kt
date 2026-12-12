package oop_132609_Raymond_Jacob_Apanov_Saragih.week01

fun main(args: Array<String>) {
    val name = "John Thor"
    val score = 85

    println("Nama: $name")
    println("Nilai: $score")

    if (score >= 80) {
        println("Grade: A")
    } else if (score >= 70) {
        println("Grade: B")
    } else if (score >= 60) {
        println("Grade: C")
    } else {
        println("Grade: D")
    }
}
