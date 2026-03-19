package com.example.foroom.steps

import androidx.test.espresso.Espresso.onView
import com.example.foroom.data.Constants.TIMEOUT
import com.example.foroom.Helper.tap
import com.example.foroom.Helper.waitUntilVisible
import com.example.foroom.page.NavBarPage

class NavBarSteps {

    fun goToProfile(): NavBarSteps {
        NavBarPage.profileBtn.tap()
        return this
    }

    fun waitForProfileButton(): NavBarSteps {
        onView(NavBarPage.profileBtn)
            .waitUntilVisible(TIMEOUT)
        return this
    }

    fun tapNewChatButton(): NavBarSteps {
        NavBarPage.newChatBtn.tap()
        return this
    }
}