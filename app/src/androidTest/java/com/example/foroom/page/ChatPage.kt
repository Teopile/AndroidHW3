package com.example.foroom.page

import android.view.View
import androidx.test.espresso.matcher.ViewMatchers.isDescendantOfA
import androidx.test.espresso.matcher.ViewMatchers.withId
import com.alternator.foroom.R as AppR
import com.example.design_system.R
import org.hamcrest.Matcher
import org.hamcrest.Matchers.allOf

object ChatPage {

    val titleLabel: Matcher<View> by lazy {
        withId(R.id.chatNameTextView)
    }

    val userLabel: Matcher<View> by lazy {
        withId(R.id.userNameTextView)
    }

    val sendButton: Matcher<View> by lazy {
        withId(R.id.sendMessageButton)
    }

    val messageField: Matcher<View> by lazy {
        allOf(
            withId(R.id.inputEditText),
            isDescendantOfA(withId(AppR.id.messageInput))
        )
    }

    val messageLabel: Matcher<View> by lazy {
        withId(R.id.messageTextView)
    }
}