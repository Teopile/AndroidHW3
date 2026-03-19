package com.example.foroom.page

import android.view.View
import androidx.test.espresso.matcher.ViewMatchers.isDescendantOfA
import androidx.test.espresso.matcher.ViewMatchers.withId
import com.alternator.foroom.R
import com.example.design_system.R as DesignR
import org.hamcrest.Matcher
import org.hamcrest.Matchers.allOf

object ChatCreationPage {

    val headerContainer: Matcher<View> by lazy {
        withId(R.id.chatHeaderView)
    }

    val nameField: Matcher<View> by lazy {
        allOf(
            withId(DesignR.id.inputEditText),
            isDescendantOfA(withId(R.id.chatNameInput))
        )
    }

    val createButton: Matcher<View> by lazy {
        withId(R.id.createChatButton)
    }

    val headerChatName: Matcher<View> by lazy {
        allOf(
            withId(DesignR.id.chatNameTextView),
            isDescendantOfA(headerContainer)
        )
    }

    val headerUsername: Matcher<View> by lazy {
        allOf(
            withId(DesignR.id.userNameTextView),
            isDescendantOfA(headerContainer)
        )
    }
}