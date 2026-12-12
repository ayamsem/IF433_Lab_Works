package oop_132609_Raymond_Jacob_Apanov_Saragih.week14

class MySQLDatabase {
    fun query(sql: String): List<String> {
        println("Executing SQL: $sql")
        return listOf("data1", "data2")
    }
}

class UserService {
    private val database = MySQLDatabase()

    fun getUser(id: Int): List<String> {
        return database.query("SELECT * FROM users WHERE id=$id")
    }
}
