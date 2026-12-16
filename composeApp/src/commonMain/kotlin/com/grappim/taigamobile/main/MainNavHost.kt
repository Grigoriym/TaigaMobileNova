package com.grappim.taigamobile.main

import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfoV2
import androidx.compose.material3.adaptive.layout.PaneScaffoldDirective
import androidx.compose.material3.adaptive.layout.calculatePaneScaffoldDirective
import androidx.compose.material3.adaptive.navigation3.ListDetailSceneStrategy
import androidx.compose.material3.adaptive.navigation3.rememberListDetailSceneStrategy
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.InputMode
import androidx.compose.ui.platform.LocalInputModeManager
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import androidx.window.core.layout.WindowSizeClass
import com.grappim.kit.navigation.LocalResultBus
import com.grappim.kit.navigation.NavigationState
import com.grappim.kit.navigation.Navigator
import com.grappim.kit.navigation.ResultBus
import com.grappim.kit.navigation.ResultEffect
import com.grappim.kit.navigation.rememberResultBus
import com.grappim.kit.navigation.sendResult
import com.grappim.kit.navigation.toEntries
import com.grappim.kit.uikit.NativeText
import com.grappim.taigamobile.core.domain.CommonTaskType
import com.grappim.taigamobile.createtask.CreateTaskNavDestination
import com.grappim.taigamobile.createtask.CreateTaskScreen
import com.grappim.taigamobile.createtask.navigateToCreateTask
import com.grappim.taigamobile.feature.dashboard.ui.DashboardNavDestination
import com.grappim.taigamobile.feature.dashboard.ui.DashboardScreen
import com.grappim.taigamobile.feature.dashboard.ui.navigateToDashboardAsTopDestination
import com.grappim.taigamobile.feature.epics.ui.details.navigateToEpicDetails
import com.grappim.taigamobile.feature.issues.ui.details.navigateToIssueDetails
import com.grappim.taigamobile.feature.kanban.ui.KanbanNavDestination
import com.grappim.taigamobile.feature.kanban.ui.KanbanScreen
import com.grappim.taigamobile.feature.login.ui.LoginNavDestination
import com.grappim.taigamobile.feature.login.ui.LoginScreen
import com.grappim.taigamobile.feature.profile.ui.ProfileNavDestination
import com.grappim.taigamobile.feature.profile.ui.ProfileScreen
import com.grappim.taigamobile.feature.profile.ui.navigateToProfileScreen
import com.grappim.taigamobile.feature.projectselector.ui.ProjectSelectorNavDestination
import com.grappim.taigamobile.feature.projectselector.ui.ProjectSelectorScreen
import com.grappim.taigamobile.feature.projectselector.ui.navigateToProjectSelector
import com.grappim.taigamobile.feature.settings.ui.customheaders.goToCustomHeadersScreen
import com.grappim.taigamobile.feature.sprint.ui.SprintNavDestination
import com.grappim.taigamobile.feature.sprint.ui.SprintScreen
import com.grappim.taigamobile.feature.tasks.ui.navigateToTask
import com.grappim.taigamobile.feature.teams.ui.TeamNavDestination
import com.grappim.taigamobile.feature.teams.ui.TeamScreen
import com.grappim.taigamobile.feature.userstories.ui.navigateToUserStory
import com.grappim.taigamobile.nav.epicNavGraph
import com.grappim.taigamobile.nav.issueNavGraph
import com.grappim.taigamobile.nav.scrumNavGraph
import com.grappim.taigamobile.nav.settingsNavGraph
import com.grappim.taigamobile.nav.taskNavGraph
import com.grappim.taigamobile.nav.userStoryNavGraph
import com.grappim.taigamobile.nav.wikiNavGraph
import com.grappim.taigamobile.nav.workItemEditsNavGraph
import com.grappim.taigamobile.uikit.utils.LocalScreenReadySignal

private const val TRANSITION_DURATION_MS = 150

@OptIn(ExperimentalMaterial3AdaptiveApi::class)
@Composable
fun MainNavHost(
    initialNavState: InitialNavState,
    paneTopBars: PaneTopBars,
    navigator: Navigator,
    navigationState: NavigationState,
    showSnackbar: (NativeText) -> Unit,
    modifier: Modifier = Modifier
) {
    val screenReadySignal = LocalScreenReadySignal.current
    LaunchedEffect(initialNavState.isReady) {
        // navigationState.currentKey is only still LoginNavDestination (the seed value) when
        // nothing has restored a deeper back stack yet — on a process-death relaunch, Nav3 has
        // already restored the saved stack by this point, and resetting here would wipe it.
        if (initialNavState.isReady) {
            if (navigationState.currentKey == LoginNavDestination) {
                when (val dest = initialNavState.startDestination) {
                    is ProjectSelectorNavDestination ->
                        navigator.navigateToProjectSelector(isFromLogin = dest.isFromLogin)

                    is DashboardNavDestination ->
                        navigator.navigateToDashboardAsTopDestination()
                }
            } else {
                // A deeper back stack already restored: the correct screen is already on
                // screen, so there's no Login-flash risk to wait out — the per-entry
                // signalReady() calls below only cover the Login/ProjectSelector/Dashboard
                // landing case.
                screenReadySignal.signalReady()
            }
        }
    }

    val entryProvider = entryProvider {
        issueNavGraph(
            paneTopBars = paneTopBars,
            showSnackbar = showSnackbar,
            navigator = navigator
        )

        userStoryNavGraph(
            paneTopBars = paneTopBars,
            showSnackbar = showSnackbar,
            navigator = navigator
        )

        taskNavGraph(
            paneTopBars = paneTopBars,
            showSnackbar = showSnackbar,
            navigator = navigator
        )

        workItemEditsNavGraph(
            showSnackbar = showSnackbar,
            navigator = navigator
        )

        epicNavGraph(
            paneTopBars = paneTopBars,
            showSnackbar = showSnackbar,
            navigator = navigator
        )

        wikiNavGraph(
            paneTopBars = paneTopBars,
            showSnackbar = showSnackbar,
            navigator = navigator
        )

        scrumNavGraph(
            paneTopBars = paneTopBars,
            navigator = navigator
        )

        settingsNavGraph(
            paneTopBars = paneTopBars,
            navigator = navigator,
            showSnackbar = showSnackbar
        )

        entry<LoginNavDestination> {
            val screenReadySignal = LocalScreenReadySignal.current
            LaunchedEffect(initialNavState.isReady) {
                if (initialNavState.isReady && initialNavState.startDestination is LoginNavDestination) {
                    screenReadySignal.signalReady()
                }
            }
            LoginScreen(
                onShowSnackbar = showSnackbar,
                onLoginSuccess = {
                    navigator.navigateToProjectSelector(isFromLogin = true)
                },
                onCustomHeadersClick = { navigator.goToCustomHeadersScreen() }
            )
        }

        entry<ProjectSelectorNavDestination> { route ->
            val screenReadySignal = LocalScreenReadySignal.current
            LaunchedEffect(initialNavState.isReady) {
                if (initialNavState.isReady && initialNavState.startDestination is ProjectSelectorNavDestination) {
                    screenReadySignal.signalReady()
                }
            }
            ProjectSelectorScreen(
                route = route,
                // only ever invoked on the isFromLogin path (see ProjectSelectorScreen's own
                // back handling) — resetTo() lands back on Login. navigator.goBack() has nowhere
                // to pop to here since ProjectSelector replaces Login's topLevelStack slot rather
                // than pushing onto it.
                goBack = {
                    navigator.resetTo(LoginNavDestination)
                },
                onProjectSelect = {
                    navigator.navigateToDashboardAsTopDestination()
                }
            )
        }

        entry<DashboardNavDestination>(metadata = ListDetailSceneStrategy.listPane()) {
            val screenReadySignal = LocalScreenReadySignal.current
            LaunchedEffect(initialNavState.isReady) {
                if (initialNavState.isReady && initialNavState.startDestination is DashboardNavDestination) {
                    screenReadySignal.signalReady()
                }
            }
            PaneTopBarHost(paneTopBars = paneTopBars, defaultGoBack = { navigator.goBack() }) {
                var updateData by remember { mutableIntStateOf(0) }
                ResultEffect<ListUpdateDataOnBack> { updateData++ }
                DashboardScreen(
                    navigateToTaskScreen = { id, type, ref ->
                        navigator.navigate(id, type, ref)
                    },
                    updateData = updateData
                )
            }
        }

        entry<TeamNavDestination>(metadata = ListDetailSceneStrategy.listPane()) {
            PaneTopBarHost(paneTopBars = paneTopBars, defaultGoBack = { navigator.goBack() }) {
                TeamScreen(
                    showSnackbar = showSnackbar,
                    goToProfile = { userId ->
                        navigator.navigateToProfileScreen(userId)
                    }
                )
            }
        }

        entry<KanbanNavDestination> {
            var updateData by remember { mutableIntStateOf(0) }
            ResultEffect<ListUpdateDataOnBack> { updateData++ }
            KanbanScreen(
                updateData = updateData,
                showSnackbar = showSnackbar,
                goToTask = { id, type, ref ->
                    navigator.navigate(id, type, ref)
                },
                goToCreateTask = { task, statusId, swimlaneId ->
                    navigator.navigateToCreateTask(
                        type = task,
                        statusId = statusId,
                        swimlaneId = swimlaneId
                    )
                }
            )
        }

        entry<SprintNavDestination>(metadata = ListDetailSceneStrategy.detailPane()) { route ->
            PaneTopBarHost(paneTopBars = paneTopBars, defaultGoBack = { navigator.goBack() }) {
                var updateData by remember { mutableIntStateOf(0) }
                ResultEffect<UpdateDataOnBack> { updateData++ }
                val resultBus = LocalResultBus.current
                SprintScreen(
                    route = route,
                    updateData = updateData,
                    showSnackbar = showSnackbar,
                    goBack = {
                        resultBus.sendUpdateDataOnBack()
                        navigator.goBack()
                    },
                    goToTaskScreen = { id, type, ref ->
                        navigator.navigate(id, type, ref)
                    },
                    goToCreateTask = { type, parentId, sprintId ->
                        navigator.navigateToCreateTask(
                            type = type,
                            parentId = parentId,
                            sprintId = sprintId
                        )
                    }
                )
            }
        }

        entry<ProfileNavDestination>(metadata = ListDetailSceneStrategy.detailPane()) { route ->
            PaneTopBarHost(paneTopBars = paneTopBars, defaultGoBack = { navigator.goBack() }) {
                ProfileScreen(
                    route = route,
                    showSnackbar = showSnackbar,
                    goBack = { navigator.goBack() }
                )
            }
        }

        entry<CreateTaskNavDestination> { route ->
            CreateTaskScreen(
                route = route,
                showSnackbar = showSnackbar,
                navigateOnTaskCreated = { id, type, ref ->
                    navigator.goBack()
                    navigator.navigate(id, type, ref)
                }
            )
        }
    }

    CompositionLocalProvider(LocalResultBus provides rememberResultBus()) {
        NavDisplay(
            modifier = modifier,
            sceneStrategies = listOf(rememberListDetailSceneStrategy(directive = listDetailPaneDirective())),
            transitionSpec = {
                fadeIn(animationSpec = tween(TRANSITION_DURATION_MS)) togetherWith
                    fadeOut(animationSpec = tween(TRANSITION_DURATION_MS))
            },
            popTransitionSpec = {
                fadeIn(animationSpec = tween(TRANSITION_DURATION_MS)) togetherWith
                    fadeOut(animationSpec = tween(TRANSITION_DURATION_MS))
            },
            onBack = { navigator.goBack() },
            entries = navigationState.toEntries(entryProvider)
        )
    }
}

private fun Navigator.navigate(id: Long, type: CommonTaskType, ref: Long) {
    when (type) {
        CommonTaskType.UserStory -> this.navigateToUserStory(
            userStoryId = id,
            ref = ref
        )

        CommonTaskType.Epic -> this.navigateToEpicDetails(
            epicId = id,
            ref = ref
        )

        CommonTaskType.Issue -> this.navigateToIssueDetails(
            issueId = id,
            ref = ref
        )

        CommonTaskType.Task -> this.navigateToTask(
            taskId = id,
            ref = ref
        )
    }
}

/**
 * The result-bus signal that a details screen we're returning to should refresh its data. List
 * screens listen on [ListUpdateDataOnBack] instead: in a two-pane layout the list stays composed
 * next to the details screen, and a [com.grappim.kit.navigation.ResultBus] message goes to one
 * collector only, so a shared key would let the list take a refresh meant for the details screen
 * that is about to come back.
 */
data object UpdateDataOnBack

/** The result-bus signal that the list screen we're returning to should refresh its data. */
data object ListUpdateDataOnBack

/**
 * Asks whatever screen is under the current one to refresh, list or details. Call it from a
 * details screen's `goBack` before popping.
 */
fun ResultBus.sendUpdateDataOnBack() {
    sendResult(ListUpdateDataOnBack)
    sendResult(UpdateDataOnBack)
}

/**
 * Material's pane layout for list-detail screens, with two changes:
 * - A compact-height window (a phone in landscape) stays single-pane: two panes don't fit its
 *   height, and the shell keeps the modal drawer there, whose menu button only the shell bar shows.
 * - Focus moves into a newly shown pane only for keyboard/D-pad input. In touch mode the first
 *   focusable node in a pane is a text field, so moving focus there would open the soft keyboard.
 */
@OptIn(ExperimentalMaterial3AdaptiveApi::class)
@Composable
private fun listDetailPaneDirective(): PaneScaffoldDirective {
    val windowAdaptiveInfo = currentWindowAdaptiveInfoV2()
    val default = calculatePaneScaffoldDirective(windowAdaptiveInfo)
    val isCompactHeight = !windowAdaptiveInfo.windowSizeClass
        .isHeightAtLeastBreakpoint(WindowSizeClass.HEIGHT_DP_MEDIUM_LOWER_BOUND)
    val isKeyboardInput = LocalInputModeManager.current.inputMode == InputMode.Keyboard
    return PaneScaffoldDirective(
        maxHorizontalPartitions = if (isCompactHeight) 1 else default.maxHorizontalPartitions,
        horizontalPartitionSpacerSize = default.horizontalPartitionSpacerSize,
        maxVerticalPartitions = default.maxVerticalPartitions,
        verticalPartitionSpacerSize = default.verticalPartitionSpacerSize,
        defaultPanePreferredWidth = default.defaultPanePreferredWidth,
        defaultPanePreferredHeight = default.defaultPanePreferredHeight,
        excludedBounds = default.excludedBounds,
        shouldAutoFocusCurrentDestination = isKeyboardInput
    )
}
