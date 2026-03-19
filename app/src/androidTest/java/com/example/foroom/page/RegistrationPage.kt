package com.example.foroom.page

import android.view.View
import android.widget.EditText
import androidx.test.espresso.matcher.ViewMatchers.isAssignableFrom
import androidx.test.espresso.matcher.ViewMatchers.isDescendantOfA
import androidx.test.espresso.matcher.ViewMatchers.withClassName
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import com.alternator.foroom.R
import org.hamcrest.Matcher
import org.hamcrest.Matchers.allOf
import org.hamcrest.Matchers.anyOf
import org.hamcrest.Matchers.endsWith

object RegistrationPage {

    private val formContainer: Matcher<View> by lazy {
        isDescendantOfA(withClassName(endsWith("ContentLoaderView")))
    }

    val usernameField: Matcher<View> by lazy {
        allOf(
            isAssignableFrom(EditText::class.java),
            isDescendantOfA(withId(R.id.userNameInput)),
            formContainer
        )
    }

    val passwordField: Matcher<View> by lazy {
        allOf(
            isAssignableFrom(EditText::class.java),
            isDescendantOfA(withId(R.id.passwordInput)),
            formContainer
        )
    }

    val repeatPassField: Matcher<View> by lazy {
        allOf(
            isAssignableFrom(EditText::class.java),
            isDescendantOfA(withId(R.id.repeatPasswordInput)),
            formContainer
        )
    }

    val signUpBtn: Matcher<View> by lazy {
        allOf(
            withId(R.id.signUpButton),
            anyOf(withText("Sign Up"), withText("რეგისტრაცია")),
            formContainer
        )
    }
}