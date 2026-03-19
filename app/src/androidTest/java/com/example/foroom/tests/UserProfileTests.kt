package com.example.foroom.tests

import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.filters.LargeTest
import com.example.foroom.data.Constants.NAME_ENG_EN
import com.example.foroom.data.Constants.NAME_ENG_GE
import com.example.foroom.data.Constants.NAME_GEO_EN
import com.example.foroom.data.Constants.NAME_GEO_GE
import com.example.foroom.data.Constants.MSG
import com.example.foroom.data.Constants.VALID_USER
import org.junit.Before
import org.junit.FixMethodOrder
import org.junit.Rule
import org.junit.Test
import org.junit.rules.TestName
import org.junit.runner.RunWith
import org.junit.runners.MethodSorters

@RunWith(AndroidJUnit4::class)
@LargeTest
@FixMethodOrder(MethodSorters.NAME_ASCENDING)
class UserProfileTests : BaseTest() {

    @get:Rule
    val testName = TestName()

    @Before
    override fun beforeMethod() {
        when (testName.methodName) {
            "passwordUpdate" -> return
            else -> super.beforeMethod()
        }
    }

    @Test
    fun passwordUpdate() {
        loginSteps
            .tapSignUpButton()

        registrationSteps
            .waitForUsernameField()
            .enterUsername(username)
            .enterPassword(password)
            .enterRepeatPassword(password)
            .dismissKeyboard()
            .tapSignUp()

        navBarSteps
            .waitForProfileButton()
            .goToProfile()

        profileSteps
            .tapChangePassword()
            .typeNewPassword(newPassword)
            .typeRepeatPassword(newPassword)
            .tapConfirm()

        loginSteps
            .enterUsername(username, index = 0)
            .enterPassword(newPassword, index = 1)
            .dismissKeyboard()
            .tapLoginButton()

        navBarSteps
            .waitForProfileButton()
            .goToProfile()

        profileSteps
            .verifyUsername(username)
            .tapSignOut()
    }

    @Test
    fun changeLanguage() {
        navBarSteps
            .waitForProfileButton()
            .goToProfile()

        profileSteps
            .tapChangeLanguage()
            .selectGeorgian()
            .tapChangeLanguage()
            .verifyLanguageLabels(NAME_GEO_GE, NAME_ENG_GE)
            .selectEnglish()
            .tapChangeLanguage()
            .verifyLanguageLabels(NAME_GEO_EN, NAME_ENG_EN)
            .selectEnglish()
            .tapSignOut()
    }

    @Test
    fun createChat() {
        navBarSteps
            .waitForProfileButton()
            .tapNewChatButton()

        chatCreationSteps
            .waitForHeaderToLoad()
            .verifyDisplayedUsername(VALID_USER)
            .typeChatName(randomChatName)
            .dismissKeyboard()
            .verifyChatTitle(randomChatName)
            .pressCreateChat()

        chatSteps
            .verifyUsername(VALID_USER)
            .verifyChatTitle(randomChatName)
            .enterMessage(MSG)
            .tapSend()
            .verifyMessageText(MSG)
            .dismissKeyboard()
            .goBack()

        mainSteps
            .enterSearchQuery(randomChatName)
            .dismissKeyboard()
            .verifyChatTitle(randomChatName)
            .verifyAuthorName(VALID_USER)

        navBarSteps
            .waitForProfileButton()
            .goToProfile()

        profileSteps
            .tapSignOut()
    }
}