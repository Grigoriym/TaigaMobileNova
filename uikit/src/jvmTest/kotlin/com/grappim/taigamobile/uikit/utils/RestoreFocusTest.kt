package com.grappim.taigamobile.uikit.utils

import androidx.compose.foundation.text.BasicTextField
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveableStateHolder
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.test.ComposeUiTest
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertIsFocused
import androidx.compose.ui.test.assertIsNotFocused
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.requestFocus
import androidx.compose.ui.test.runComposeUiTest
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.LifecycleRegistry
import androidx.lifecycle.compose.LocalLifecycleOwner
import kotlin.test.Test

// Desktop/JVM only, like the other uikit Compose UI tests. Restoration is emulated with a
// SaveableStateHolder key switch, which saves the field's state when it is disposed — the same
// disposal-time save the Android activity teardown triggers after onStop.
@OptIn(ExperimentalTestApi::class)
class RestoreFocusTest {

    private class TestLifecycleOwner : LifecycleOwner {
        val registry = LifecycleRegistry.createUnsafe(this).apply {
            currentState = Lifecycle.State.RESUMED
        }
        override val lifecycle: Lifecycle get() = registry
    }

    private var showField by mutableStateOf(true)
    private val lifecycleOwner = TestLifecycleOwner()

    private fun ComposeUiTest.setFieldContent() {
        setContent {
            CompositionLocalProvider(LocalLifecycleOwner provides lifecycleOwner) {
                val holder = rememberSaveableStateHolder()
                if (showField) {
                    holder.SaveableStateProvider("field") {
                        BasicTextField(
                            value = "",
                            onValueChange = {},
                            modifier = Modifier
                                .then(rememberRestoreFocusModifier())
                                .testTag(FIELD_TAG)
                        )
                    }
                }
            }
        }
    }

    private fun ComposeUiTest.recreate(stopFirst: Boolean) {
        if (stopFirst) {
            lifecycleOwner.registry.currentState = Lifecycle.State.CREATED
        }
        showField = false
        waitForIdle()
        lifecycleOwner.registry.currentState = Lifecycle.State.RESUMED
        showField = true
        waitForIdle()
    }

    @Test
    fun `focused field is focused again after the screen is stopped and restored`() = runComposeUiTest {
        setFieldContent()
        onNodeWithTag(FIELD_TAG).requestFocus()
        onNodeWithTag(FIELD_TAG).assertIsFocused()

        recreate(stopFirst = true)

        onNodeWithTag(FIELD_TAG).assertIsFocused()
    }

    @Test
    fun `field that never had focus stays unfocused after restore`() = runComposeUiTest {
        setFieldContent()

        recreate(stopFirst = true)

        onNodeWithTag(FIELD_TAG).assertIsNotFocused()
    }

    @Test
    fun `field removed while the screen is running is not refocused when it returns`() = runComposeUiTest {
        setFieldContent()
        onNodeWithTag(FIELD_TAG).requestFocus()

        recreate(stopFirst = false)

        onNodeWithTag(FIELD_TAG).assertIsNotFocused()
    }

    private companion object {
        const val FIELD_TAG = "restore_focus_field"
    }
}
