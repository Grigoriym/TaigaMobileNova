package com.grappim.taigamobile.nav

import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.material3.adaptive.navigation3.ListDetailSceneStrategy
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import com.grappim.kit.navigation.LocalResultBus
import com.grappim.kit.navigation.Navigator
import com.grappim.kit.navigation.ResultEffect
import com.grappim.kit.uikit.NativeText
import com.grappim.taigamobile.core.domain.CommonTaskType
import com.grappim.taigamobile.core.domain.TaskIdentifier
import com.grappim.taigamobile.createtask.navigateToCreateTask
import com.grappim.taigamobile.feature.epics.ui.details.EpicDetailsNavDestination
import com.grappim.taigamobile.feature.epics.ui.details.EpicDetailsScreen
import com.grappim.taigamobile.feature.epics.ui.details.navigateToEpicDetails
import com.grappim.taigamobile.feature.epics.ui.list.EpicsNavDestination
import com.grappim.taigamobile.feature.epics.ui.list.EpicsScreen
import com.grappim.taigamobile.feature.profile.ui.navigateToProfileScreen
import com.grappim.taigamobile.feature.userstories.ui.navigateToUserStory
import com.grappim.taigamobile.feature.workitem.ui.screens.editdescription.navigateToWorkItemEditDescription
import com.grappim.taigamobile.feature.workitem.ui.screens.edittags.navigateToWorkItemEditTags
import com.grappim.taigamobile.feature.workitem.ui.screens.teammembers.navigateToWorkItemEditTeamMember
import com.grappim.taigamobile.main.ListUpdateDataOnBack
import com.grappim.taigamobile.main.PaneTopBarHost
import com.grappim.taigamobile.main.PaneTopBars
import com.grappim.taigamobile.main.UpdateDataOnBack
import com.grappim.taigamobile.main.sendUpdateDataOnBack

@OptIn(ExperimentalMaterial3AdaptiveApi::class)
fun EntryProviderScope<NavKey>.epicNavGraph(
    paneTopBars: PaneTopBars,
    showSnackbar: (NativeText) -> Unit,
    navigator: Navigator
) {
    entry<EpicsNavDestination>(metadata = ListDetailSceneStrategy.listPane()) {
        PaneTopBarHost(paneTopBars = paneTopBars, defaultGoBack = { navigator.goBack() }) {
            var updateData by remember { mutableIntStateOf(0) }
            ResultEffect<ListUpdateDataOnBack> { updateData++ }
            EpicsScreen(
                showSnackbar = showSnackbar,
                goToCreateEpic = {
                    navigator.navigateToCreateTask(type = CommonTaskType.Epic)
                },
                updateData = updateData,
                goToEpic = { id, _, ref ->
                    navigator.navigateToEpicDetails(
                        epicId = id,
                        ref = ref
                    )
                }
            )
        }
    }

    entry<EpicDetailsNavDestination>(metadata = ListDetailSceneStrategy.detailPane()) { route ->
        PaneTopBarHost(paneTopBars = paneTopBars, defaultGoBack = { navigator.goBack() }) {
            var updateData by remember { mutableIntStateOf(0) }
            ResultEffect<UpdateDataOnBack> { updateData++ }
            val resultBus = LocalResultBus.current
            EpicDetailsScreen(
                route = route,
                showSnackbar = showSnackbar,
                updateData = updateData,
                goToProfile = { creatorId ->
                    navigator.navigateToProfileScreen(creatorId)
                },
                goToEditDescription = { description: String, id: Long ->
                    navigator.navigateToWorkItemEditDescription(
                        description = description,
                        workItemId = id,
                        taskIdentifier = TaskIdentifier.WorkItem(CommonTaskType.Epic)
                    )
                },
                goToEditTags = { id ->
                    navigator.navigateToWorkItemEditTags(
                        workItemId = id,
                        taskIdentifier = TaskIdentifier.WorkItem(CommonTaskType.Epic)
                    )
                },
                goBack = {
                    resultBus.sendUpdateDataOnBack()
                    navigator.goBack()
                },
                goToEditAssignee = { id ->
                    navigator.navigateToWorkItemEditTeamMember(
                        workItemId = id,
                        taskIdentifier = TaskIdentifier.WorkItem(CommonTaskType.Epic)
                    )
                },
                goToEditWatchers = { id ->
                    navigator.navigateToWorkItemEditTeamMember(
                        workItemId = id,
                        taskIdentifier = TaskIdentifier.WorkItem(CommonTaskType.Epic)
                    )
                },
                goToUserStory = { id, _, ref ->
                    navigator.navigateToUserStory(
                        userStoryId = id,
                        ref = ref
                    )
                }
            )
        }
    }
}
