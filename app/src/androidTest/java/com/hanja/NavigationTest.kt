package com.hanja

import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.rule.ActivityTestRule
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class NavigationTest {

    @get:Rule
    var activityRule = ActivityTestRule(MainActivity::class.java)

    @Test
    fun testNavigationToVocabularyScreen() {
        // Code to test navigation from Home to Vocabulary Screen
    }

    @Test
    fun testNavigationToQuizScreen() {
        // Code to test navigation from Home to Quiz Mode Select Screen
    }

    @Test
    fun testNavigationToSearchScreen() {
        // Code to test navigation from Home to Search Screen
    }

    @Test
    fun testNavigationToSettingsScreen() {
        // Code to test navigation from Home to Settings Screen
    }
}