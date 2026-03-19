package com.example.foroom.steps

import androidx.test.espresso.Espresso.pressBack
import com.example.foroom.Helper.KeyboardHelper
import com.example.foroom.Helper.getText
import com.example.foroom.Helper.scrollSlowlyDown
import com.example.foroom.Helper.tap
import com.example.foroom.Helper.typeText
import com.example.foroom.page.ChatPage
import org.junit.Assert.assertEquals

class ChatSteps {

    fun goBack(): ChatSteps {
        pressBack()
        return this
    }

    fun verifyUsername(expected: String): ChatSteps {
        val actual = ChatPage.userLabel.getText()
        assertEquals(expected, actual)
        return this
    }

    fun verifyChatTitle(expected: String): ChatSteps {
        val actual = ChatPage.titleLabel.getText()
        assertEquals(expected, actual)
        return this
    }

    fun enterMessage(text: String): ChatSteps {
        ChatPage.messageField.typeText(text)
        return this
    }

    fun tapSend(): ChatSteps {
        ChatPage.sendButton.tap()
        return this
    }

    fun verifyMessageText(expected: String): ChatSteps {
        val actual = ChatPage.messageLabel.getText()
        assertEquals(expected, actual)
        return this
    }

    fun dismissKeyboard(): ChatSteps {
        KeyboardHelper.closeKeyboard()
        return this
    }

    fun scrollDownInChat(): ChatSteps {
        scrollSlowlyDown()
        return this
    }
}