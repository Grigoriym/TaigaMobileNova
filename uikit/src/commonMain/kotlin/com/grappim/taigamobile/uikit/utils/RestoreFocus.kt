package com.grappim.taigamobile.uikit.utils

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner

/**
 * A modifier that saves whether the element it is applied to has focus, and focuses it again
 * when its saved state is restored (configuration change, fold, process death). On a text field
 * that also brings the soft keyboard back.
 *
 * A focus loss while the lifecycle is below STARTED is not recorded: tearing the screen down
 * removes the focused node and reports focus as lost after the state was saved, and the
 * enclosing state holder saves again on disposal, which would otherwise overwrite `true`.
 *
 * Call it at the same composition position as the element, so the saved flag is dropped
 * together with the element when it leaves the composition.
 */
@Composable
fun rememberRestoreFocusModifier(): Modifier {
    var isFocused by rememberSaveable { mutableStateOf(false) }
    val hadFocusWhenRestored = remember { isFocused }
    val focusRequester = remember { FocusRequester() }
    val lifecycle = LocalLifecycleOwner.current.lifecycle

    LaunchedEffect(focusRequester) {
        if (hadFocusWhenRestored) {
            focusRequester.requestFocus()
        }
    }

    return remember(focusRequester, lifecycle) {
        Modifier
            .focusRequester(focusRequester)
            .onFocusChanged { focusState ->
                if (focusState.isFocused || lifecycle.currentState.isAtLeast(Lifecycle.State.STARTED)) {
                    isFocused = focusState.isFocused
                }
            }
    }
}
