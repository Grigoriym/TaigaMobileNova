package com.grappim.taigamobile.nav

import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.material3.adaptive.navigation3.ListDetailSceneStrategy
import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import androidx.navigationevent.NavigationEventInfo
import androidx.navigationevent.compose.NavigationBackHandler
import androidx.navigationevent.compose.rememberNavigationEventState
import com.grappim.kit.navigation.Navigator
import com.grappim.kit.uikit.NativeText
import com.grappim.taigamobile.feature.settings.ui.SettingsNavDestination
import com.grappim.taigamobile.feature.settings.ui.SettingsScreen
import com.grappim.taigamobile.feature.settings.ui.about.SettingsAboutScreen
import com.grappim.taigamobile.feature.settings.ui.about.SettingsAboutScreenRouteNavDestination
import com.grappim.taigamobile.feature.settings.ui.about.goToSettingsAboutScreen
import com.grappim.taigamobile.feature.settings.ui.attributes.AttributesScreen
import com.grappim.taigamobile.feature.settings.ui.attributes.AttributesScreenNavDestination
import com.grappim.taigamobile.feature.settings.ui.attributes.goToAttributesScreen
import com.grappim.taigamobile.feature.settings.ui.attributes.projectvalues.ProjectValuesMenuNavDestination
import com.grappim.taigamobile.feature.settings.ui.attributes.projectvalues.ProjectValuesMenuScreen
import com.grappim.taigamobile.feature.settings.ui.attributes.projectvalues.ProjectValuesNavDestination
import com.grappim.taigamobile.feature.settings.ui.attributes.projectvalues.ProjectValuesScreen
import com.grappim.taigamobile.feature.settings.ui.attributes.projectvalues.navigateToProjectValues
import com.grappim.taigamobile.feature.settings.ui.attributes.projectvalues.navigateToProjectValuesMenu
import com.grappim.taigamobile.feature.settings.ui.attributes.tags.TagsScreen
import com.grappim.taigamobile.feature.settings.ui.attributes.tags.TagsScreenRouteNavDestination
import com.grappim.taigamobile.feature.settings.ui.attributes.tags.goToTagsScreen
import com.grappim.taigamobile.feature.settings.ui.customheaders.CustomHeadersNavDestination
import com.grappim.taigamobile.feature.settings.ui.customheaders.CustomHeadersScreen
import com.grappim.taigamobile.feature.settings.ui.customheaders.goToCustomHeadersScreen
import com.grappim.taigamobile.feature.settings.ui.interfacescreen.SettingsInterfaceScreen
import com.grappim.taigamobile.feature.settings.ui.interfacescreen.SettingsInterfaceScreenNavDestination
import com.grappim.taigamobile.feature.settings.ui.interfacescreen.goToSettingsInterfaceScreen
import com.grappim.taigamobile.feature.settings.ui.modules.ModulesNavDestination
import com.grappim.taigamobile.feature.settings.ui.modules.ModulesScreen
import com.grappim.taigamobile.feature.settings.ui.modules.navigateToModules
import com.grappim.taigamobile.feature.settings.ui.projectdetails.ProjectDetailsNavDestination
import com.grappim.taigamobile.feature.settings.ui.projectdetails.ProjectDetailsScreen
import com.grappim.taigamobile.feature.settings.ui.projectdetails.navigateToProjectDetails
import com.grappim.taigamobile.feature.settings.ui.trustedcerts.TrustedCertificatesNavDestination
import com.grappim.taigamobile.feature.settings.ui.trustedcerts.TrustedCertificatesScreen
import com.grappim.taigamobile.feature.settings.ui.trustedcerts.goToTrustedCertificatesScreen
import com.grappim.taigamobile.feature.settings.ui.user.SettingsUserScreen
import com.grappim.taigamobile.feature.settings.ui.user.SettingsUserScreenNavDestination
import com.grappim.taigamobile.feature.settings.ui.user.goToSettingsUserScreen
import com.grappim.taigamobile.main.PaneTopBarHost
import com.grappim.taigamobile.main.PaneTopBars

@OptIn(ExperimentalMaterial3AdaptiveApi::class)
fun EntryProviderScope<NavKey>.settingsNavGraph(
    paneTopBars: PaneTopBars,
    navigator: Navigator,
    showSnackbar: (NativeText) -> Unit
) {
    entry<SettingsNavDestination>(metadata = ListDetailSceneStrategy.listPane()) {
        PaneTopBarHost(paneTopBars = paneTopBars, defaultGoBack = { navigator.goBack() }) {
            SettingsScreen(
                goToAboutScreen = {
                    navigator.goToSettingsAboutScreen()
                },
                goToInterfaceScreen = {
                    navigator.goToSettingsInterfaceScreen()
                },
                goToUserScreen = {
                    navigator.goToSettingsUserScreen()
                },
                goToAttributesScreen = {
                    navigator.goToAttributesScreen()
                },
                goToProjectDetailsScreen = {
                    navigator.navigateToProjectDetails()
                },
                goToModulesScreen = {
                    navigator.navigateToModules()
                },
                goToTrustedCertificatesScreen = {
                    navigator.goToTrustedCertificatesScreen()
                },
                goToCustomHeadersScreen = {
                    navigator.goToCustomHeadersScreen()
                }
            )
        }
    }

    entry<ProjectDetailsNavDestination>(metadata = ListDetailSceneStrategy.detailPane()) {
        SettingsDetailPane(paneTopBars, navigator) {
            ProjectDetailsScreen(
                onNavigateBack = { navigator.goBack() },
                showSnackbar = showSnackbar
            )
        }
    }

    entry<ModulesNavDestination>(metadata = ListDetailSceneStrategy.detailPane()) {
        SettingsDetailPane(paneTopBars, navigator) {
            ModulesScreen(
                onNavigateBack = { navigator.goBack() },
                showSnackbar = showSnackbar
            )
        }
    }

    entry<SettingsAboutScreenRouteNavDestination>(metadata = ListDetailSceneStrategy.detailPane()) {
        SettingsDetailPane(paneTopBars, navigator) {
            SettingsAboutScreen()
        }
    }

    entry<SettingsInterfaceScreenNavDestination>(metadata = ListDetailSceneStrategy.detailPane()) {
        SettingsDetailPane(paneTopBars, navigator) {
            SettingsInterfaceScreen()
        }
    }

    entry<SettingsUserScreenNavDestination>(metadata = ListDetailSceneStrategy.detailPane()) {
        SettingsDetailPane(paneTopBars, navigator) {
            SettingsUserScreen()
        }
    }

    entry<AttributesScreenNavDestination>(metadata = ListDetailSceneStrategy.detailPane()) {
        SettingsDetailPane(paneTopBars, navigator) {
            AttributesScreen(
                goToTagsScreen = {
                    navigator.goToTagsScreen()
                },
                goToProjectValuesMenuScreen = {
                    navigator.navigateToProjectValuesMenu()
                }
            )
        }
    }

    entry<TagsScreenRouteNavDestination>(metadata = ListDetailSceneStrategy.detailPane()) {
        SettingsDetailPane(paneTopBars, navigator) {
            TagsScreen(showSnackbar = showSnackbar)
        }
    }

    entry<ProjectValuesMenuNavDestination>(metadata = ListDetailSceneStrategy.detailPane()) {
        SettingsDetailPane(paneTopBars, navigator) {
            ProjectValuesMenuScreen(
                goToProjectValues = { type ->
                    navigator.navigateToProjectValues(type)
                }
            )
        }
    }

    entry<ProjectValuesNavDestination>(metadata = ListDetailSceneStrategy.detailPane()) { route ->
        SettingsDetailPane(paneTopBars, navigator) {
            ProjectValuesScreen(route = route, showSnackbar = showSnackbar)
        }
    }

    entry<TrustedCertificatesNavDestination>(metadata = ListDetailSceneStrategy.detailPane()) {
        SettingsDetailPane(paneTopBars, navigator) {
            TrustedCertificatesScreen()
        }
    }

    entry<CustomHeadersNavDestination>(metadata = ListDetailSceneStrategy.detailPane()) {
        SettingsDetailPane(paneTopBars, navigator) {
            CustomHeadersScreen(showSnackbar = showSnackbar)
        }
    }
}

/**
 * A Settings page shown next to the Settings list on wide windows. System back closes it like its
 * top-bar arrow: the list-detail scene leaves that back to the screen in the detail pane.
 */
@Composable
private fun SettingsDetailPane(paneTopBars: PaneTopBars, navigator: Navigator, content: @Composable () -> Unit) {
    PaneTopBarHost(paneTopBars = paneTopBars, defaultGoBack = { navigator.goBack() }) {
        NavigationBackHandler(
            state = rememberNavigationEventState(NavigationEventInfo.None),
            isBackEnabled = true,
            onBackCompleted = {
                navigator.goBack()
            }
        )
        content()
    }
}
