package com.example.foroom.tests

import androidx.test.ext.junit.rules.activityScenarioRule
import com.example.foroom.data.Constants
import com.example.foroom.Helper.FakerHelper
import com.example.foroom.steps.ChatCreateSteps
import com.example.foroom.steps.ChatSteps
import com.example.foroom.steps.LoginSteps
import com.example.foroom.steps.MainSteps
import com.example.foroom.steps.NavBarSteps
import com.example.foroom.steps.ProfileSteps
import com.example.foroom.steps.RegistrationSteps
import com.example.foroom.presentation.ui.activity.ForoomActivity
import org.junit.Before
import org.junit.BeforeClass
import org.junit.Rule

open class BaseTest {

    @get:Rule
    var activityScenarioRule = activityScenarioRule<ForoomActivity>()

    protected val chatSteps = ChatSteps()
    protected val chatCreationSteps = ChatCreateSteps()
    protected val loginSteps = LoginSteps()
    protected val mainSteps = MainSteps()
    protected val navBarSteps = NavBarSteps()
    protected val profileSteps = ProfileSteps()
    protected val registrationSteps = RegistrationSteps()

    companion object {
        @JvmStatic
        protected lateinit var randomChatName: String

        @JvmStatic
        protected lateinit var username: String

        @JvmStatic
        protected lateinit var password: String

        @JvmStatic
        protected lateinit var newPassword: String

        @JvmStatic
        @BeforeClass
        fun globalSetup() {
            randomChatName = FakerHelper.generateRandomChatName()
            username = FakerHelper.generateUsername()
            password = FakerHelper.generatePassword()
            newPassword = password + "updated"
        }
    }

    @Before
    open fun beforeMethod() {
        performLogin()
    }

    protected fun performLogin() {
        loginSteps
            .enterUsername(Constants.VALID_USER)
            .enterPassword(Constants.VALID_PASS)
            .dismissKeyboard()
            .tapLoginButton()
    }

}