package oop_132609_Raymond_Jacob_Apanov_Saragih.week14

interface Printable {
    fun print(doc: String)
}

interface Scannable {
    fun scan(doc: String): String
}

interface Faxable {
    fun fax(doc: String)
}

class ModernSimplePrinter : Printable {
    override fun print(doc: String) {
        println("Printing securely: $doc")
    }
}
