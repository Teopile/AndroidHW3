package com.example.foroom.steps

import androidx.test.espresso.Espresso.onView
import com.example.foroom.data.Constants.TIMEOUT
import com.example.foroom.Helper.KeyboardHelper
import com.example.foroom.Helper.tap
import com.example.foroom.Helper.typeText
import com.example.foroom.Helper.waitUntilVisible
import com.example.foroom.page.RegistrationPage

class RegistrationSteps {

    fun enterUsername(name: String): RegistrationSteps {
        RegistrationPage.usernameField.typeText(name)
        return this
    }

    fun waitForUsernameField(): RegistrationSteps {
        onView(RegistrationPage.usernameField)
            .waitUntilVisible(TIMEOUT)
        return this
    }

    fun enterPassword(pass: String): RegistrationSteps {
        RegistrationPage.passwordField.typeText(pass)
        return this
    }

    fun enterRepeatPassword(pass: String): RegistrationSteps {
        RegistrationPage.repeatPassField.typeText(pass)
        return this
    }

    fun dismissKeyboard(): RegistrationSteps {
        KeyboardHelper.closeKeyboard()
        return this
    }

    fun tapSignUp(): RegistrationSteps {
        RegistrationPage.signUpBtn.tap()
        return this
    }
}