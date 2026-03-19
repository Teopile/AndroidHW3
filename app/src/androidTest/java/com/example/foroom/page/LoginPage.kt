package com.example.foroom.page

import android.view.View
import androidx.test.espresso.matcher.ViewMatchers.isDescendantOfA
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import com.alternator.foroom.R
import com.example.design_system.R as DesignR
import com.example.foroom.Helper.withIndex
import org.hamcrest.Matcher
import org.hamcrest.Matchers.allOf
import org.hamcrest.Matchers.anyOf

object LoginPage {

    fun usernameField(index: Int = 0): Matcher<View> {
        val matcher = allOf(
            withId(DesignR.id.inputEditText),
            isDescendantOfA(withId(R.id.userNameInput)),
            withText(""),
            isDisplayed()
        )
        return withIndex(matcher, index)
    }

    fun passwordField(index: Int = 0): Matcher<View> {
        val matcher = allOf(
            withId(DesignR.id.inputEditText),
            isDescendantOfA(withId(R.id.passwordInput)),
            withText(""),
            isDisplayed()
        )
        return withIndex(matcher, index)
    }

    val logInBtn: Matcher<View> by lazy {
        allOf(
            withId(R.id.logInButton),
            anyOf(withText("Log In"), withText("ავტორიზაცია"))
        )
    }

    val signUpBtn: Matcher<View> by lazy {
        allOf(
            withId(R.id.signUpButton),
            anyOf(withText("Sign Up"), withText("რეგისტრაცია"))
        )
    }

    val usernameError: Matcher<View> by lazy {
        allOf(
            withId(DesignR.id.descriptionTextView),
            isDescendantOfA(withId(R.id.userNameInput))
        )
    }

    val passwordError: Matcher<View> by lazy {
        allOf(
            withId(DesignR.id.descriptionTextView),
            isDescendantOfA(withId(R.id.passwordInput))
        )
    }
}