package com.example.foroom.tests

import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.filters.LargeTest
import com.example.foroom.data.Constants.CHAT_CONTACT
import com.example.foroom.data.Constants.DRINK_MSG
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
@LargeTest
class ChatInteractionTests : BaseTest() {

    @Test
    fun sendMessageToContact() {
        mainSteps
            .enterSearchQuery(CHAT_CONTACT)
            .dismissKeyboard()
            .openChat(CHAT_CONTACT)

        chatSteps
            .verifyChatTitle(CHAT_CONTACT)
            .enterMessage(DRINK_MSG)
            .tapSend()
            .dismissKeyboard()
            .scrollDownInChat()
            .verifyMessageText(DRINK_MSG)
    }
}