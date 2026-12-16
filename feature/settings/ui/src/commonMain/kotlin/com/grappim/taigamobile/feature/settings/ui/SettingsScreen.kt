@file:OptIn(ExperimentalMaterialApi::class)

package com.grappim.taigamobile.feature.settings.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.scrollable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Abc
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.VpnKey
import androidx.compose.material.icons.outlined.TouchApp
import androidx.compose.material3.Icon
import androidx.compose.material3.ListItem
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.grappim.kit.uikit.NativeText
import com.grappim.kit.uikit.widgets.topbar.LocalTopBarConfig
import com.grappim.kit.uikit.widgets.topbar.NavigationIconConfig
import com.grappim.kit.uikit.widgets.topbar.TopBarConfig
import com.grappim.taigamobile.strings.RString
import com.grappim.taigamobile.strings.generated.resources.logout_text
import com.grappim.taigamobile.strings.generated.resources.logout_title
import com.grappim.taigamobile.strings.generated.resources.settings
import com.grappim.taigamobile.strings.generated.resources.settings_about
import com.grappim.taigamobile.strings.generated.resources.settings_attributes
import com.grappim.taigamobile.strings.generated.resources.settings_custom_headers
import com.grappim.taigamobile.strings.generated.resources.settings_interface
import com.grappim.taigamobile.strings.generated.resources.settings_modules
import com.grappim.taigamobile.strings.generated.resources.settings_project_details
import com.grappim.taigamobile.strings.generated.resources.settings_trusted_certificates
import com.grappim.taigamobile.strings.generated.resources.settings_user
import com.grappim.taigamobile.uikit.generated.resources.ic_brick
import com.grappim.taigamobile.uikit.generated.resources.ic_logout
import com.grappim.taigamobile.uikit.theme.TaigaMobileTheme
import com.grappim.taigamobile.uikit.utils.PreviewTaigaDarkLight
import com.grappim.taigamobile.uikit.utils.RDrawable
import com.grappim.taigamobile.uikit.widgets.TaigaHeightSpacer
import com.grappim.taigamobile.uikit.widgets.dialog.ConfirmActionDialog
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun SettingsScreen(
    goToAboutScreen: () -> Unit,
    goToInterfaceScreen: () -> Unit,
    goToUserScreen: () -> Unit,
    goToAttributesScreen: () -> Unit,
    goToProjectDetailsScreen: () -> Unit,
    goToModulesScreen: () -> Unit,
    goToTrustedCertificatesScreen: () -> Unit,
    goToCustomHeadersScreen: () -> Unit,
    viewModel: SettingsViewModel = koinViewModel()
) {
    val topBarController = LocalTopBarConfig.current
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(topBarController) {
        topBarController.update(
            TopBarConfig(
                title = NativeText.Resource(RString.settings),
                navigationIcon = NavigationIconConfig.Menu
            )
        )
    }

    SettingsScreenContent(
        state = state,
        goToAboutScreen = goToAboutScreen,
        goToInterfaceScreen = goToInterfaceScreen,
        goToUserScreen = goToUserScreen,
        goToAttributesScreen = goToAttributesScreen,
        goToProjectDetailsScreen = goToProjectDetailsScreen,
        goToModulesScreen = goToModulesScreen,
        goToTrustedCertificatesScreen = goToTrustedCertificatesScreen,
        goToCustomHeadersScreen = goToCustomHeadersScreen
    )
}

@Composable
fun SettingsScreenContent(
    state: SettingsState,
    goToAboutScreen: () -> Unit = {},
    goToInterfaceScreen: () -> Unit = {},
    goToUserScreen: () -> Unit = {},
    goToAttributesScreen: () -> Unit = {},
    goToProjectDetailsScreen: () -> Unit = {},
    goToModulesScreen: () -> Unit = {},
    goToTrustedCertificatesScreen: () -> Unit = {},
    goToCustomHeadersScreen: () -> Unit = {}
) {
    ConfirmActionDialog(
        title = stringResource(RString.logout_title),
        description = stringResource(RString.logout_text),
        onConfirm = {
            state.onLogout()
        },
        onDismiss = { state.setIsLogoutConfirmationVisible(false) },
        iconId = RDrawable.ic_logout,
        isVisible = state.isLogoutConfirmationVisible
    )

    Surface {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .scrollable(rememberScrollState(), orientation = Orientation.Vertical)
        ) {
            TaigaHeightSpacer(8.dp)

            ListItem(
                modifier = Modifier
                    .clickable {
                        goToUserScreen()
                    },
                headlineContent = {
                    Text(text = stringResource(RString.settings_user))
                },
                leadingContent = {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = "User Screen"
                    )
                }
            )

            if (state.canSeeAttributes) {
                ListItem(
                    modifier = Modifier
                        .clickable {
                            goToProjectDetailsScreen()
                        },
                    headlineContent = {
                        Text(text = stringResource(RString.settings_project_details))
                    },
                    leadingContent = {
                        Icon(
                            imageVector = Icons.Default.Description,
                            contentDescription = "Project Details Screen"
                        )
                    }
                )

                ListItem(
                    modifier = Modifier
                        .clickable {
                            goToModulesScreen()
                        },
                    headlineContent = {
                        Text(text = stringResource(RString.settings_modules))
                    },
                    leadingContent = {
                        Icon(
                            painter = painterResource(RDrawable.ic_brick),
                            contentDescription = "Modules Screen"
                        )
                    }
                )

                ListItem(
                    modifier = Modifier
                        .clickable {
                            goToAttributesScreen()
                        },
                    headlineContent = {
                        Text(text = stringResource(RString.settings_attributes))
                    },
                    leadingContent = {
                        Icon(
                            imageVector = Icons.Default.Abc,
                            contentDescription = "Attributes Screen"
                        )
                    }
                )
            }

            ListItem(
                modifier = Modifier
                    .clickable {
                        goToInterfaceScreen()
                    },
                headlineContent = {
                    Text(text = stringResource(RString.settings_interface))
                },
                leadingContent = {
                    Icon(
                        imageVector = Icons.Outlined.TouchApp,
                        contentDescription = "Interface Screen"
                    )
                }
            )

            if (state.canSeeTrustedCertificates) {
                ListItem(
                    modifier = Modifier
                        .clickable {
                            goToTrustedCertificatesScreen()
                        },
                    headlineContent = {
                        Text(text = stringResource(RString.settings_trusted_certificates))
                    },
                    leadingContent = {
                        Icon(
                            imageVector = Icons.Default.Lock,
                            contentDescription = "Trusted Certificates Screen"
                        )
                    }
                )
            }

            ListItem(
                modifier = Modifier
                    .clickable {
                        goToCustomHeadersScreen()
                    },
                headlineContent = {
                    Text(text = stringResource(RString.settings_custom_headers))
                },
                leadingContent = {
                    Icon(
                        imageVector = Icons.Default.VpnKey,
                        contentDescription = "Custom Headers Screen"
                    )
                }
            )

            ListItem(
                modifier = Modifier
                    .clickable {
                        goToAboutScreen()
                    },
                headlineContent = {
                    Text(text = stringResource(RString.settings_about))
                },
                leadingContent = {
                    Icon(imageVector = Icons.Filled.Info, contentDescription = "About Screen")
                }
            )

            ListItem(
                modifier = Modifier
                    .clickable {
                        state.setIsLogoutConfirmationVisible(true)
                    },
                headlineContent = {
                    Text(text = stringResource(RString.logout_title))
                },
                leadingContent = {
                    Icon(
                        painter = painterResource(RDrawable.ic_logout),
                        contentDescription = "Log out"
                    )
                }
            )

            TaigaHeightSpacer(32.dp)
        }
    }
}

@PreviewTaigaDarkLight
@Composable
private fun SettingsScreenPreviewOld() = TaigaMobileTheme {
    SettingsScreenContent(state = SettingsState(canSeeAttributes = true))
}
