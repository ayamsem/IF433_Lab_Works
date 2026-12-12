package oop_132609_Raymond_Jacob_Apanov_Saragih.week01

fun main(args: Array<String>) {
    var name: String = "John Thor"
    var score: Int = 85

    println("Nama: " + name)
    println("Nilai: " + score)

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