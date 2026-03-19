package com.example.foroom.page

import android.view.View
import androidx.test.espresso.matcher.ViewMatchers.isDescendantOfA
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import com.alternator.foroom.R
import com.example.design_system.R as DesignR
import org.hamcrest.Matcher
import org.hamcrest.Matchers.allOf
import org.hamcrest.Matchers.anyOf

object ProfilePage {

    private val contentScope: Matcher<View> by lazy {
        isDescendantOfA(withId(DesignR.id.contentContainer))
    }

    val signOutBtn: Matcher<View> by lazy {
        withId(R.id.signOutItem)
    }

    val changePassBtn: Matcher<View> by lazy {
        withId(R.id.changePasswordItem)
    }

    val changeLangBtn: Matcher<View> by lazy {
        withId(R.id.changeLanguageItem)
    }

    val newPassField: Matcher<View> by lazy {
        allOf(
            withId(DesignR.id.inputEditText),
            isDescendantOfA(withId(R.id.passwordInput)),
            contentScope
        )
    }

    val repeatPassField: Matcher<View> by lazy {
        allOf(
            withId(DesignR.id.inputEditText),
            isDescendantOfA(withId(R.id.repeatPasswordInput)),
            contentScope
        )
    }

    val confirmBtn: Matcher<View> by lazy {
        allOf(
            withId(DesignR.id.actionButton),
            anyOf(withText("დადასტურება"), withText("Confirm"))
        )
    }

    val georgianBtn: Matcher<View> by lazy {
        allOf(
            withId(R.id.languageButtonGeo),
            anyOf(withText("ქართული"), withText("Georgian"))
        )
    }

    val englishBtn: Matcher<View> by lazy {
        allOf(
            withId(R.id.languageButtonEng),
            contentScope,
            anyOf(withText("ინგლისური"), withText("English"))
        )
    }

    val usernameLabel: Matcher<View> by lazy {
        withId(R.id.userNameTextView)
    }
}