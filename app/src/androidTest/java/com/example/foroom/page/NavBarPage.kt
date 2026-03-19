package com.example.foroom.page

import android.view.View
import androidx.test.espresso.matcher.ViewMatchers.isDescendantOfA
import androidx.test.espresso.matcher.ViewMatchers.withId
import com.alternator.foroom.R
import org.hamcrest.Matcher
import org.hamcrest.Matchers.allOf

object NavBarPage {

    val barContainer: Matcher<View> by lazy {
        withId(R.id.navBar)
    }

    val profileBtn: Matcher<View> by lazy {
        allOf(
            withId(R.id.homeNavigationProfile),
            isDescendantOfA(barContainer)
        )
    }

    val newChatBtn: Matcher<View> by lazy {
        allOf(
            withId(R.id.homeNavigationCreateChat),
            isDescendantOfA(barContainer)
        )
    }
}