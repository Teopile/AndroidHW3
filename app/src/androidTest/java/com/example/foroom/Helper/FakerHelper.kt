package com.example.foroom.Helper

import com.github.javafaker.Faker
import java.util.Locale

object FakerHelper {

    private val faker = Faker(Locale.ENGLISH)

    fun generateUsername(): String {
        val base = faker.superhero().name()
            .replace("\\s+".toRegex(), "")
            .lowercase()
        val suffix = faker.number().numberBetween(1000, 9999)
        return "User_${base}_$suffix"
    }

    fun generatePassword(): String {
        val word = faker.ancient().god().lowercase()
        val digits = faker.number().digits(4)
        return "${word}@${digits}Xx!"
    }

    fun generateRandomChatName(): String {
        val adjective = faker.color().name().uppercase()
        val noun = faker.animal().name()
            .replace(" ", "-")
            .uppercase()
        val id = faker.number().digits(5)
        return "${adjective}-${noun}_$id"
    }
}