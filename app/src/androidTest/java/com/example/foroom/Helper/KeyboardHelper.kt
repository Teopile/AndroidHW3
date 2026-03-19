package com.example.foroom.Helper

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.closeSoftKeyboard
import androidx.test.espresso.matcher.ViewMatchers.isRoot

object KeyboardHelper {

    fun closeKeyboard() {
        onView(isRoot()).perform(closeSoftKeyboard())
    }
}