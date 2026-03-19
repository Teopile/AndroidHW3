package com.example.foroom.steps

import androidx.test.espresso.Espresso.onView
import com.example.foroom.data.Constants.TIMEOUT
import com.example.foroom.Helper.KeyboardHelper
import com.example.foroom.Helper.getText
import com.example.foroom.Helper.tap
import com.example.foroom.Helper.typeText
import com.example.foroom.Helper.waitUntilVisible
import com.example.foroom.page.LoginPage
import org.junit.Assert.assertTrue

class LoginSteps {

    fun enterUsername(name: String, index: Int = 0): LoginSteps {
        LoginPage.usernameField(index).tap()
        LoginPage.usernameField(index).typeText(name)
        return this
    }

    fun enterPassword(pass: String, index: Int = 0): LoginSteps {
        LoginPage.passwordField(index).typeText(pass)
        return this
    }

    fun dismissKeyboard(): LoginSteps {
        KeyboardHelper.closeKeyboard()
        return this
    }

    fun tapLoginButton(): LoginSteps {
        LoginPage.logInBtn.tap()
        return this
    }

    fun tapSignUpButton(): LoginSteps {
        LoginPage.signUpBtn.tap()
        return this
    }

    fun waitForLoginVisibility(): LoginSteps {
        onView(LoginPage.logInBtn)
            .waitUntilVisible(TIMEOUT)
        return this
    }
}