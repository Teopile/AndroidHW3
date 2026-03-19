package com.example.foroom.steps

import androidx.test.espresso.Espresso.onView
import com.example.foroom.data.Constants.TIMEOUT
import com.example.foroom.Helper.getText
import com.example.foroom.Helper.tap
import com.example.foroom.Helper.typeText
import com.example.foroom.Helper.waitUntilVisible
import com.example.foroom.page.ProfilePage
import org.junit.Assert.assertEquals

class ProfileSteps {

    fun tapSignOut(): ProfileSteps {
        ProfilePage.signOutBtn.tap()
        return this
    }

    fun waitForSignOutButton(): ProfileSteps {
        onView(ProfilePage.signOutBtn)
            .waitUntilVisible(TIMEOUT)
        return this
    }

    fun tapChangePassword(): ProfileSteps {
        ProfilePage.changePassBtn.tap()
        return this
    }

    fun typeNewPassword(value: String): ProfileSteps {
        onView(ProfilePage.newPassField)
            .waitUntilVisible(TIMEOUT)
        ProfilePage.newPassField.typeText(value)
        return this
    }

    fun typeRepeatPassword(value: String): ProfileSteps {
        ProfilePage.repeatPassField.typeText(value)
        return this
    }

    fun tapConfirm(): ProfileSteps {
        ProfilePage.confirmBtn.tap()
        return this
    }

    fun verifyUsername(expected: String): ProfileSteps {
        val actual = ProfilePage.usernameLabel.getText()
        assertEquals(expected, actual)
        return this
    }

    fun tapChangeLanguage(): ProfileSteps {
        ProfilePage.changeLangBtn.tap()
        return this
    }

    fun selectGeorgian(): ProfileSteps {
        ProfilePage.georgianBtn.tap()
        return this
    }

    fun selectEnglish(): ProfileSteps {
        ProfilePage.englishBtn.tap()
        return this
    }

    fun verifyLanguageLabels(geoLabel: String, engLabel: String): ProfileSteps {
        val actualGeo = ProfilePage.georgianBtn.getText()
        val actualEng = ProfilePage.englishBtn.getText()
        assertEquals(geoLabel, actualGeo)
        assertEquals(engLabel, actualEng)
        return this
    }
}