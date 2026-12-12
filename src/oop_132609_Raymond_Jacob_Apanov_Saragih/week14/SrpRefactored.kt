package oop_132609_Raymond_Jacob_Apanov_Saragih.week14

class UserValidator {
    fun validate(user: User): Boolean {
        return user.email.contains("@") && user.age >= 18
    }
}

class UserRepository {
    fun save(user: User) {
        println("INSERT INTO users VALUES ('${user.name}', '${user.email}')")
    }
}