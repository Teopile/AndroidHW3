package com.example.foroom.steps

import com.example.foroom.Helper.KeyboardHelper
import com.example.foroom.Helper.getText
import com.example.foroom.Helper.typeText
import com.example.foroom.page.MainPage
import org.junit.Assert.assertEquals

class MainSteps {

    fun enterSearchQuery(query: String): MainSteps {
        MainPage.searchField.typeText(query)
        return this
    }

    fun dismissKeyboard(): MainSteps {
        KeyboardHelper.closeKeyboard()
        return this
    }

    fun verifyAuthorName(expected: String): MainSteps {
        val actual = MainPage.authorLabel.getText()
        assertEquals(expected, actual)
        return this
    }

    fun verifyChatTitle(expected: String): MainSteps {
        val actual = MainPage.titleLabel.getText()
        assertEquals(expected, actual)
        return this
    }
}