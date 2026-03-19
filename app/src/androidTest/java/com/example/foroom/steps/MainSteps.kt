package com.example.foroom.steps

import com.example.foroom.Helper.KeyboardHelper
import com.example.foroom.Helper.getText
import com.example.foroom.Helper.scrollSlowlyUp
import com.example.foroom.Helper.tap
import com.example.foroom.Helper.typeText
import com.example.foroom.page.MainPage
import org.junit.Assert.assertEquals
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.contrib.RecyclerViewActions
import androidx.test.espresso.matcher.ViewMatchers.hasDescendant
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.recyclerview.widget.RecyclerView
import com.example.design_system.R as DesignR
import org.hamcrest.Matchers.allOf

class MainSteps {

    fun enterSearchQuery(query: String): MainSteps {
        MainPage.searchField.tap()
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

    fun scrollUpChatList(): MainSteps {
        scrollSlowlyUp()
        return this
    }

    fun openChat(name: String): MainSteps {
        onView(MainPage.chatList).perform(
            RecyclerViewActions.actionOnItem<RecyclerView.ViewHolder>(
                hasDescendant(allOf(
                    withId(DesignR.id.chatTitleTextView),
                    withText(name)
                )),
                click()
            )
        )
        return this
    }
}