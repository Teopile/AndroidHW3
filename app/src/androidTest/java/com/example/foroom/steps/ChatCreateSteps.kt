package com.example.foroom.steps

import androidx.test.espresso.Espresso.onView
import com.example.foroom.data.Constants.TIMEOUT
import com.example.foroom.Helper.KeyboardHelper
import com.example.foroom.Helper.getText
import com.example.foroom.Helper.tap
import com.example.foroom.Helper.typeText
import com.example.foroom.Helper.waitUntilVisible
import com.example.foroom.page.ChatCreationPage
import org.junit.Assert.assertEquals

class ChatCreateSteps {

    fun waitForHeaderToLoad(): ChatCreateSteps {
        onView(ChatCreationPage.headerContainer)
            .waitUntilVisible(TIMEOUT)
        return this
    }

    fun verifyDisplayedUsername(expected: String): ChatCreateSteps {
        val actual = ChatCreationPage.headerUsername.getText()
        assertEquals(expected, actual)
        return this
    }

    fun verifyChatTitle(expected: String): ChatCreateSteps {
        val actual = ChatCreationPage.headerChatName.getText()
        assertEquals(expected, actual)
        return this
    }

    fun typeChatName(name: String): ChatCreateSteps {
        ChatCreationPage.nameField.typeText(name)
        return this
    }

    fun pressCreateChat(): ChatCreateSteps {
        ChatCreationPage.createButton.tap()
        return this
    }

    fun dismissKeyboard(): ChatCreateSteps {
        KeyboardHelper.closeKeyboard()
        return this
    }
}