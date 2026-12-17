package com.lostf1sh.pixelplayeross.presentation.components

import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.semantics.SemanticsActions
import androidx.compose.ui.test.performSemanticsAction
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

/**
 * Compose UI test on the JVM via Robolectric: real resources (strings/plurals),
 * real semantics tree and OnClick actions
 * (Espresso input injection is broken on SDK 37 under Robolectric: NoSuchMethodException
 * in InputManagerEventInjectionStrategy, verified in CI run 50095333483), no emulator or device.
 */
@RunWith(AndroidJUnit4::class)
@Config(sdk = [36])
@GraphicsMode(GraphicsMode.Mode.NATIVE)
class DeletePlaylistsConfirmationDialogRobolectricTest {

    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun singlePlaylist_usesSingularWording_andConfirmFires() {
        var confirmed = 0
        var dismissed = 0
        composeRule.setContent {
            MaterialTheme {
                DeletePlaylistsConfirmationDialog(
                    count = 1,
                    onConfirm = { confirmed++ },
                    onDismiss = { dismissed++ }
                )
            }
        }

        composeRule.onNodeWithText("Delete playlist?").assertIsDisplayed()
        composeRule.onNodeWithText("Are you sure you want to delete this playlist?")
            .assertIsDisplayed()
        composeRule.onNodeWithText("Delete").performSemanticsAction(SemanticsActions.OnClick)

        assertEquals(1, confirmed)
        assertEquals(0, dismissed)
    }

    @Test
    fun severalPlaylists_usesPluralWording_andCancelFires() {
        var confirmed = 0
        var dismissed = 0
        composeRule.setContent {
            MaterialTheme {
                DeletePlaylistsConfirmationDialog(
                    count = 3,
                    onConfirm = { confirmed++ },
                    onDismiss = { dismissed++ }
                )
            }
        }

        composeRule.onNodeWithText("Delete 3 playlists?").assertIsDisplayed()
        composeRule.onNodeWithText("Are you sure you want to delete 3 playlists?")
            .assertIsDisplayed()
        composeRule.onNodeWithText("Cancel").performSemanticsAction(SemanticsActions.OnClick)

        assertEquals(0, confirmed)
        assertEquals(1, dismissed)
    }
}
