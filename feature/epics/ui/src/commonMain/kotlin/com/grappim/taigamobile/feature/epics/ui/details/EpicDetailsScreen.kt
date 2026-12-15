@file:OptIn(ExperimentalMaterial3Api::class)

package com.grappim.taigamobile.feature.epics.ui.details

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigationevent.NavigationEventInfo
import androidx.navigationevent.compose.NavigationBackHandler
import androidx.navigationevent.compose.rememberNavigationEventState
import com.grappim.kit.uikit.NativeText
import com.grappim.kit.uikit.widgets.topbar.LocalTopBarConfig
import com.grappim.kit.uikit.widgets.topbar.NavigationIconConfig
import com.grappim.kit.uikit.widgets.topbar.TopBarActionIconButton
import com.grappim.kit.uikit.widgets.topbar.TopBarConfig
import com.grappim.taigamobile.core.domain.CommonTaskType
import com.grappim.taigamobile.feature.epics.ui.widgets.EpicColorWidget
import com.grappim.taigamobile.feature.epics.ui.widgets.WorkItemsSectionWidget
import com.grappim.taigamobile.feature.users.domain.TeamMember
import com.grappim.taigamobile.feature.workitem.ui.delegates.assignee.single.WorkItemSingleAssigneeState
import com.grappim.taigamobile.feature.workitem.ui.delegates.attachments.WorkItemAttachmentsState
import com.grappim.taigamobile.feature.workitem.ui.delegates.badge.WorkItemBadgeState
import com.grappim.taigamobile.feature.workitem.ui.delegates.comments.WorkItemCommentsState
import com.grappim.taigamobile.feature.workitem.ui.delegates.customfields.WorkItemCustomFieldsState
import com.grappim.taigamobile.feature.workitem.ui.delegates.description.WorkItemDescriptionState
import com.grappim.taigamobile.feature.workitem.ui.delegates.tags.WorkItemTagsState
import com.grappim.taigamobile.feature.workitem.ui.delegates.title.WorkItemTitleState
import com.grappim.taigamobile.feature.workitem.ui.delegates.watchers.WorkItemWatchersState
import com.grappim.taigamobile.feature.workitem.ui.widgets.AttachmentsSectionWidget
import com.grappim.taigamobile.feature.workitem.ui.widgets.BlockDialog
import com.grappim.taigamobile.feature.workitem.ui.widgets.CommentsSectionWidget
import com.grappim.taigamobile.feature.workitem.ui.widgets.CreatedByWidget
import com.grappim.taigamobile.feature.workitem.ui.widgets.SingleAssignedToWidget
import com.grappim.taigamobile.feature.workitem.ui.widgets.WatchersWidget
import com.grappim.taigamobile.feature.workitem.ui.widgets.WorkItemBadgesBottomSheet
import com.grappim.taigamobile.feature.workitem.ui.widgets.WorkItemBlockedBannerWidget
import com.grappim.taigamobile.feature.workitem.ui.widgets.WorkItemDescriptionWidget
import com.grappim.taigamobile.feature.workitem.ui.widgets.WorkItemDropdownMenuWidget
import com.grappim.taigamobile.feature.workitem.ui.widgets.WorkItemTitleWidget
import com.grappim.taigamobile.feature.workitem.ui.widgets.badge.WorkItemBadgesWidget
import com.grappim.taigamobile.feature.workitem.ui.widgets.customfields.CustomFieldsSectionWidget
import com.grappim.taigamobile.feature.workitem.ui.widgets.tags.WorkItemTagsWidget
import com.grappim.taigamobile.strings.RString
import com.grappim.taigamobile.strings.generated.resources.delete_task_text
import com.grappim.taigamobile.strings.generated.resources.delete_task_title
import com.grappim.taigamobile.strings.generated.resources.remove_user_text
import com.grappim.taigamobile.strings.generated.resources.remove_user_title
import com.grappim.taigamobile.uikit.generated.resources.ic_options
import com.grappim.taigamobile.uikit.state.LocalOfflineState
import com.grappim.taigamobile.uikit.utils.RDrawable
import com.grappim.taigamobile.uikit.widgets.CreateCommentBar
import com.grappim.taigamobile.uikit.widgets.ErrorStateWidget
import com.grappim.taigamobile.uikit.widgets.dialog.ConfirmActionDialog
import com.grappim.taigamobile.uikit.widgets.dialog.TaigaLoadingDialog
import com.grappim.taigamobile.utils.ui.ObserveAsEvents
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.parameter.parametersOf

@Composable
fun EpicDetailsScreen(
    route: EpicDetailsNavDestination,
    showSnackbar: (message: NativeText) -> Unit,
    goToProfile: (userId: Long) -> Unit,
    goToEditDescription: (String, Long) -> Unit,
    goToEditTags: (id: Long) -> Unit,
    goBack: () -> Unit,
    goToEditAssignee: (id: Long) -> Unit,
    goToEditWatchers: (id: Long) -> Unit,
    goToUserStory: (id: Long, type: CommonTaskType, ref: Long) -> Unit,
    updateData: Int = 0,
    viewModel: EpicDetailsViewModel = koinViewModel { parametersOf(route) }
) {
    val topBarController = LocalTopBarConfig.current
    val isOffline = LocalOfflineState.current
    val state by viewModel.state.collectAsStateWithLifecycle()
    val bottomSheetState = rememberModalBottomSheetState(
        skipPartiallyExpanded = true
    )

    val titleState by viewModel.titleState.collectAsStateWithLifecycle()
    val badgeState by viewModel.badgeState.collectAsStateWithLifecycle()
    val deleteTrigger by viewModel.deleteTrigger.collectAsStateWithLifecycle(false)
    val blockState by viewModel.blockState.collectAsStateWithLifecycle()
    val watchersState by viewModel.watchersState.collectAsStateWithLifecycle()
    val assigneesState by viewModel.singleAssigneeState.collectAsStateWithLifecycle()
    val tagsState by viewModel.tagsState.collectAsStateWithLifecycle()
    val commentsState by viewModel.commentsState.collectAsStateWithLifecycle()
    val attachmentState by viewModel.attachmentsState.collectAsStateWithLifecycle()
    val customFieldsState by viewModel.customFieldsState.collectAsStateWithLifecycle()
    val descriptionState by viewModel.descriptionState.collectAsStateWithLifecycle()
    val mentionsState by viewModel.mentionsState.collectAsStateWithLifecycle()

    LaunchedEffect(topBarController) {
        topBarController.update(
            TopBarConfig(
                title = state.toolbarTitle,
                navigationIcon = NavigationIconConfig.Back(
                    onBackClick = { goBack() }
                ),
                actions = persistentListOf(
                    TopBarActionIconButton(
                        drawable = RDrawable.ic_options,
                        contentDescription = "Epic options",
                        onClick = {
                            state.setDropdownMenuExpanded(true)
                        }
                    )
                )
            )
        )
    }

    LaunchedEffect(updateData) {
        if (updateData > 0) {
            state.retryLoadEpic()
        }
    }

    NavigationBackHandler(
        state = rememberNavigationEventState(NavigationEventInfo.None),
        isBackEnabled = true,
        onBackCompleted = {
            goBack()
        }
    )

    ObserveAsEvents(viewModel.snackBarMessage) { message ->
        if (message !is NativeText.Empty) {
            showSnackbar(message)
        }
    }

    LaunchedEffect(state.error) {
        if (state.error !is NativeText.Empty) {
            showSnackbar(state.error)
        }
    }

    LaunchedEffect(deleteTrigger) {
        if (deleteTrigger) {
            goBack()
        }
    }

    WorkItemBadgesBottomSheet(
        activeBadge = badgeState.activeBadge,
        bottomSheetState = bottomSheetState,
        onDismiss = {
            badgeState.onBadgeSheetDismiss()
        },
        onBottomSheetItemSelect = { badgeState, option ->
            state.onBadgeSave(badgeState, option)
        }
    )

    ConfirmActionDialog(
        isVisible = assigneesState.isRemoveAssigneeDialogVisible,
        title = stringResource(RString.remove_user_title),
        description = stringResource(RString.remove_user_text),
        onConfirm = {
            state.removeAssignee()
            assigneesState.setIsRemoveAssigneeDialogVisible(false)
        },
        onDismiss = { assigneesState.setIsRemoveAssigneeDialogVisible(false) }
    )

    ConfirmActionDialog(
        isVisible = watchersState.isRemoveWatcherDialogVisible,
        title = stringResource(RString.remove_user_title),
        description = stringResource(RString.remove_user_text),
        onConfirm = {
            state.removeWatcher()
            watchersState.setIsRemoveWatcherDialogVisible(false)
        },
        onDismiss = { watchersState.setIsRemoveWatcherDialogVisible(false) }
    )

    ConfirmActionDialog(
        isVisible = state.isDeleteDialogVisible,
        title = stringResource(RString.delete_task_title),
        description = stringResource(RString.delete_task_text),
        onConfirm = {
            state.setIsDeleteDialogVisible(false)
            state.onDelete()
        },
        onDismiss = { state.setIsDeleteDialogVisible(false) }
    )

    BlockDialog(
        isVisible = blockState.isBlockDialogVisible,
        onConfirm = { blockNote ->
            state.onBlockToggle(true, blockNote)
            blockState.setIsBlockDialogVisible(false)
        },
        onDismiss = {
            blockState.setIsBlockDialogVisible(false)
        }
    )

    TaigaLoadingDialog(isVisible = state.isLoading)

    if (state.initialLoadError !is NativeText.Empty) {
        ErrorStateWidget(
            modifier = Modifier.fillMaxSize(),
            message = state.initialLoadError,
            onRetry = {
                state.retryLoadEpic()
            }
        )
    } else if (state.currentEpic != null) {
        WorkItemDropdownMenuWidget(
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentSize(Alignment.TopEnd),
            isExpanded = state.isDropdownMenuExpanded,
            onDismissRequest = { state.setDropdownMenuExpanded(false) },
            showSnackbar = showSnackbar,
            url = state.currentEpic?.copyLinkUrl ?: "",
            setDeleteAlertVisible = {
                state.setIsDeleteDialogVisible(it)
            },
            isBlocked = state.currentEpic?.blockedNote != null,
            setBlockDialogVisible = {
                blockState.setIsBlockDialogVisible(it)
            },
            doOnUnblock = {
                state.onBlockToggle(false, null)
            },
            canDelete = state.canDeleteEpic,
            canModify = state.canModifyEpic,
            isOffline = isOffline
        )

        EpicDetailsScreenContent(
            state = state,
            titleState = titleState,
            badgeState = badgeState,
            tagsState = tagsState,
            commentsState = commentsState,
            attachmentsState = attachmentState,
            watchersState = watchersState,
            customFieldsState = customFieldsState,
            assigneesState = assigneesState,
            descriptionState = descriptionState,
            members = mentionsState.members,
            isOffline = isOffline,
            goToEditTags = goToEditTags,
            goToEditDescription = goToEditDescription,
            goToProfile = goToProfile,
            goToEditAssignee = goToEditAssignee,
            goToEditWatchers = goToEditWatchers,
            goToUserStory = goToUserStory
        )
    }
}

@Composable
private fun EpicDetailsScreenContent(
    state: EpicDetailsState,
    titleState: WorkItemTitleState,
    badgeState: WorkItemBadgeState,
    tagsState: WorkItemTagsState,
    commentsState: WorkItemCommentsState,
    attachmentsState: WorkItemAttachmentsState,
    watchersState: WorkItemWatchersState,
    customFieldsState: WorkItemCustomFieldsState,
    assigneesState: WorkItemSingleAssigneeState,
    descriptionState: WorkItemDescriptionState,
    members: ImmutableList<TeamMember>,
    isOffline: Boolean,
    goToProfile: (Long) -> Unit,
    goToEditDescription: (String, Long) -> Unit,
    goToEditTags: (id: Long) -> Unit,
    goToEditAssignee: (id: Long) -> Unit,
    goToEditWatchers: (id: Long) -> Unit,
    goToUserStory: (id: Long, type: CommonTaskType, ref: Long) -> Unit
) {
    requireNotNull(state.currentEpic)

    Column(
        modifier = Modifier
            .fillMaxSize()
    ) {
        Box(
            modifier = Modifier.weight(1f),
            contentAlignment = Alignment.Center
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp, vertical = 4.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                WorkItemTitleWidget(
                    titleState = titleState,
                    onTitleSave = state.onTitleSave,
                    canModify = state.canModifyEpic,
                    isOffline = isOffline
                )
                WorkItemBlockedBannerWidget(blockedNote = state.currentEpic.blockedNote)

                WorkItemBadgesWidget(
                    badgeState = badgeState,
                    canModify = state.canModifyEpic,
                    isOffline = isOffline
                )

                EpicColorWidget(
                    isEpicColorLoading = state.isEpicColorLoading,
                    epicColor = state.currentEpic.epicColor,
                    onColorPick = state.onEpicColorPick,
                    canModify = state.canModifyEpic,
                    isOffline = isOffline
                )

                WorkItemDescriptionWidget(
                    description = state.currentEpic.description,
                    onDescriptionClick = {
                        goToEditDescription(
                            state.currentEpic.description,
                            state.currentEpic.id
                        )
                    },
                    descriptionState = descriptionState,
                    canModify = state.canModifyEpic,
                    isOffline = isOffline,
                    members = members,
                    onMentionClick = goToProfile,
                    onDescriptionCheckboxToggle = state.onDescriptionCheckboxToggle
                )

                WorkItemTagsWidget(
                    tagsState = tagsState,
                    onTagRemoveClick = state.onTagRemove,
                    goToEditTags = {
                        state.onGoingToEditTags()
                        goToEditTags(state.currentEpic.id)
                    },
                    canModify = state.canModifyEpic,
                    isOffline = isOffline
                )

                CreatedByWidget(
                    goToProfile = goToProfile,
                    creator = state.creator,
                    createdDateTime = state.currentEpic.createdDateTime
                )

                SingleAssignedToWidget(
                    assigneeState = assigneesState,
                    goToProfile = goToProfile,
                    onUnassign = state.onUnassign,
                    onAssignToMe = state.onAssignToMe,
                    onAddAssigneeClick = {
                        state.onGoingToEditAssignee()
                        goToEditAssignee(state.currentEpic.id)
                    },
                    canModify = state.canModifyEpic,
                    isOffline = isOffline
                )

                WatchersWidget(
                    goToProfile = goToProfile,
                    watchersState = watchersState,
                    onAddWatcherClick = {
                        state.onGoingToEditWatchers()
                        goToEditWatchers(state.currentEpic.id)
                    },
                    onAddMeToWatchersClick = state.onAddMeToWatchersClick,
                    onRemoveMeFromWatchersClick = state.onRemoveMeFromWatchersClick,
                    canModify = state.canModifyEpic,
                    isOffline = isOffline
                )

                CustomFieldsSectionWidget(
                    customFieldsState = customFieldsState,
                    onCustomFieldSave = state.onCustomFieldSave,
                    canModify = state.canModifyEpic,
                    isOffline = isOffline
                )

                WorkItemsSectionWidget(
                    workItemUIS = state.userStories,
                    workItemsType = CommonTaskType.UserStory,
                    areWorkItemsExpanded = state.areWorkItemsExpanded,
                    setAreWorkItemsExpanded = state.setAreWorkItemsExpanded,
                    goToWorkItem = goToUserStory
                )

                AttachmentsSectionWidget(
                    attachmentsState = attachmentsState,
                    onAttachmentAdd = { file ->
                        state.onAttachmentAdd(file)
                    },
                    onAttachmentRemove = {
                        state.onAttachmentRemove(it)
                    },
                    canModify = state.canModifyEpic,
                    isOffline = isOffline
                )

                CommentsSectionWidget(
                    commentsState = commentsState,
                    goToProfile = goToProfile,
                    onCommentRemove = { value ->
                        state.onCommentRemove(value)
                    },
                    members = members,
                    onMentionClick = goToProfile
                )
            }
        }
        CreateCommentBar(
            onButtonClick = state.onCreateCommentClick,
            canComment = state.canComment,
            members = members,
            isOffline = isOffline
        )
    }
}
