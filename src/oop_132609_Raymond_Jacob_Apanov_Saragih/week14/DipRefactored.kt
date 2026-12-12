package oop_132609_Raymond_Jacob_Apanov_Saragih.week14

interface Database {
    fun query(sql: String): List<String>
}

class PostgresDatabase : Database {
    override fun query(sql: String): List<String> {
        println("PostgreSQL executing: $sql")
        return listOf("pg_data1", "pg_data2")
    }
}

class SafeUserService(
    private val db: Database
) {
    fun getUser(id: Int): List<String> {
        return db.query("SELECT * FROM users WHERE id=$id")
    }
}
