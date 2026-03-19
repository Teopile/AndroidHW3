package com.example.foroom.page

import android.view.View
import androidx.test.espresso.matcher.ViewMatchers.isDescendantOfA
import androidx.test.espresso.matcher.ViewMatchers.withId
import com.alternator.foroom.R
import com.example.design_system.R as DesignR
import org.hamcrest.Matcher
import org.hamcrest.Matchers.allOf

object MainPage {

    val authorLabel: Matcher<View> by lazy {
        withId(DesignR.id.authorNameTextView)
    }

    val titleLabel: Matcher<View> by lazy {
        withId(DesignR.id.chatTitleTextView)
    }

    val searchField: Matcher<View> by lazy {
        allOf(
            withId(DesignR.id.inputEditText),
            isDescendantOfA(withId(R.id.searchChatInput))
        )
    }
}