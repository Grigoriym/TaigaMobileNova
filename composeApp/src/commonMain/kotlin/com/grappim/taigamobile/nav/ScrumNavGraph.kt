package com.grappim.taigamobile.nav

import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.material3.adaptive.navigation3.ListDetailSceneStrategy
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import com.grappim.kit.navigation.Navigator
import com.grappim.kit.navigation.ResultEffect
import com.grappim.taigamobile.core.domain.CommonTaskType
import com.grappim.taigamobile.createtask.navigateToCreateTask
import com.grappim.taigamobile.feature.scrum.ui.ScrumBacklogDestination
import com.grappim.taigamobile.feature.scrum.ui.ScrumClosedSprintsDestination
import com.grappim.taigamobile.feature.scrum.ui.ScrumOpenSprintsDestination
import com.grappim.taigamobile.feature.scrum.ui.backlog.ScrumBacklogScreen
import com.grappim.taigamobile.feature.scrum.ui.closed.ScrumClosedSprintsScreen
import com.grappim.taigamobile.feature.scrum.ui.open.ScrumOpenSprintsScreen
import com.grappim.taigamobile.feature.sprint.ui.navigateToSprintScreen
import com.grappim.taigamobile.feature.userstories.ui.navigateToUserStory
import com.grappim.taigamobile.main.ListUpdateDataOnBack
import com.grappim.taigamobile.main.PaneTopBarHost
import com.grappim.taigamobile.main.PaneTopBars

@OptIn(ExperimentalMaterial3AdaptiveApi::class)
fun EntryProviderScope<NavKey>.scrumNavGraph(paneTopBars: PaneTopBars, navigator: Navigator) {
    entry<ScrumBacklogDestination>(metadata = ListDetailSceneStrategy.listPane()) {
        PaneTopBarHost(paneTopBars = paneTopBars, defaultGoBack = { navigator.goBack() }) {
            var updateData by remember { mutableIntStateOf(0) }
            ResultEffect<ListUpdateDataOnBack> { updateData++ }
            ScrumBacklogScreen(
                updateData = updateData,
                goToCreateUserStory = {
                    navigator.navigateToCreateTask(type = CommonTaskType.UserStory)
                },
                navigateToTask = { id, _, ref ->
                    navigator.navigateToUserStory(
                        userStoryId = id,
                        ref = ref
                    )
                }
            )
        }
    }

    entry<ScrumOpenSprintsDestination>(metadata = ListDetailSceneStrategy.listPane()) {
        PaneTopBarHost(paneTopBars = paneTopBars, defaultGoBack = { navigator.goBack() }) {
            var updateData by remember { mutableIntStateOf(0) }
            ResultEffect<ListUpdateDataOnBack> { updateData++ }
            ScrumOpenSprintsScreen(
                updateData = updateData,
                goToSprint = { sprint ->
                    navigator.navigateToSprintScreen(sprint.id)
                }
            )
        }
    }

    entry<ScrumClosedSprintsDestination>(metadata = ListDetailSceneStrategy.listPane()) {
        PaneTopBarHost(paneTopBars = paneTopBars, defaultGoBack = { navigator.goBack() }) {
            var updateData by remember { mutableIntStateOf(0) }
            ResultEffect<ListUpdateDataOnBack> { updateData++ }
            ScrumClosedSprintsScreen(
                updateData = updateData,
                goToSprint = { sprint ->
                    navigator.navigateToSprintScreen(sprint.id)
                }
            )
        }
    }
}
