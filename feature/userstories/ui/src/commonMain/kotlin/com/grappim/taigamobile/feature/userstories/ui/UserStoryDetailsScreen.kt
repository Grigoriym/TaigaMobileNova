@file:OptIn(ExperimentalMaterial3Api::class)

package com.grappim.taigamobile.feature.userstories.ui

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
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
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
import com.grappim.taigamobile.feature.users.domain.TeamMember
import com.grappim.taigamobile.feature.workitem.ui.delegates.assignee.multiple.WorkItemMultipleAssigneesState
import com.grappim.taigamobile.feature.workitem.ui.delegates.attachments.WorkItemAttachmentsState
import com.grappim.taigamobile.feature.workitem.ui.delegates.badge.WorkItemBadgeState
import com.grappim.taigamobile.feature.workitem.ui.delegates.comments.WorkItemCommentsState
import com.grappim.taigamobile.feature.workitem.ui.delegates.customfields.WorkItemCustomFieldsState
import com.grappim.taigamobile.feature.workitem.ui.delegates.description.WorkItemDescriptionState
import com.grappim.taigamobile.feature.workitem.ui.delegates.duedate.WorkItemDueDateState
import com.grappim.taigamobile.feature.workitem.ui.delegates.tags.WorkItemTagsState
import com.grappim.taigamobile.feature.workitem.ui.delegates.title.WorkItemTitleState
import com.grappim.taigamobile.feature.workitem.ui.delegates.watchers.WorkItemWatchersState
import com.grappim.taigamobile.feature.workitem.ui.widgets.AttachmentsSectionWidget
import com.grappim.taigamobile.feature.workitem.ui.widgets.BlockDialog
import com.grappim.taigamobile.feature.workitem.ui.widgets.CommentsSectionWidget
import com.grappim.taigamobile.feature.workitem.ui.widgets.CreatedByWidget
import com.grappim.taigamobile.feature.workitem.ui.widgets.MultipleAssignedToWidget
import com.grappim.taigamobile.feature.workitem.ui.widgets.WatchersWidget
import com.grappim.taigamobile.feature.workitem.ui.widgets.WorkItemBadgesBottomSheet
import com.grappim.taigamobile.feature.workitem.ui.widgets.WorkItemBlockedBannerWidget
import com.grappim.taigamobile.feature.workitem.ui.widgets.WorkItemDescriptionWidget
import com.grappim.taigamobile.feature.workitem.ui.widgets.WorkItemDropdownMenuWidget
import com.grappim.taigamobile.feature.workitem.ui.widgets.WorkItemDueDateWidget
import com.grappim.taigamobile.feature.workitem.ui.widgets.WorkItemEpicInfoWidget
import com.grappim.taigamobile.feature.workitem.ui.widgets.WorkItemTitleWidget
import com.grappim.taigamobile.feature.workitem.ui.widgets.badge.WorkItemBadgesWidget
import com.grappim.taigamobile.feature.workitem.ui.widgets.customfields.CustomFieldsSectionWidget
import com.grappim.taigamobile.feature.workitem.ui.widgets.tags.WorkItemTagsWidget
import com.grappim.taigamobile.strings.RString
import com.grappim.taigamobile.strings.generated.resources.delete_task_text
import com.grappim.taigamobile.strings.generated.resources.delete_task_title
import com.grappim.taigamobile.strings.generated.resources.remove_user_text
import com.grappim.taigamobile.strings.generated.resources.remove_user_title
import com.grappim.taigamobile.strings.generated.resources.user_story_was_task
import com.grappim.taigamobile.uikit.generated.resources.ic_options
import com.grappim.taigamobile.uikit.state.LocalOfflineState
import com.grappim.taigamobile.uikit.utils.RDrawable
import com.grappim.taigamobile.uikit.widgets.CreateCommentBar
import com.grappim.taigamobile.uikit.widgets.DatePickerDialogWidget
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
fun UserStoryDetailsScreen(
    route: UserStoryDetailsNavDestination,
    goBack: () -> Unit,
    goToEditDescription: (description: String, id: Long) -> Unit,
    goToEditTags: (id: Long) -> Unit,
    goToProfile: (Long) -> Unit,
    showSnackbar: (message: NativeText) -> Unit,
    goToEditAssignee: (id: Long) -> Unit,
    goToEditWatchers: (id: Long) -> Unit,
    goToEpic: (epicId: Long, ref: Long) -> Unit,
    goToEditEpics: (userStoryId: Long) -> Unit,
    viewModel: UserStoryDetailsViewModel = koinViewModel { parametersOf(route) }
) {
    val topBarController = LocalTopBarConfig.current
    val isOffline = LocalOfflineState.current
    val state by viewModel.state.collectAsStateWithLifecycle()
    val bottomSheetState = rememberModalBottomSheetState(
        skipPartiallyExpanded = true
    )
    val titleState by viewModel.titleState.collectAsStateWithLifecycle()
    val badgeState by viewModel.badgeState.collectAsStateWithLifecycle()
    val tagsState by viewModel.tagsState.collectAsStateWithLifecycle()
    val commentsState by viewModel.commentsState.collectAsStateWithLifecycle()
    val attachmentsState by viewModel.attachmentsState.collectAsStateWithLifecycle()
    val watchersState by viewModel.watchersState.collectAsStateWithLifecycle()
    val customFieldsState by viewModel.customFieldsState.collectAsStateWithLifecycle()
    val dueDateState by viewModel.dueDateState.collectAsStateWithLifecycle()
    val blockState by viewModel.blockState.collectAsStateWithLifecycle()
    val assigneesState by viewModel.multipleAssigneesState.collectAsStateWithLifecycle()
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
                        contentDescription = "User Story options",
                        onClick = {
                            state.setDropdownMenuExpanded(true)
                        }
                    )
                )
            )
        )
    }

    ObserveAsEvents(viewModel.deleteTrigger) { isDelete ->
        if (isDelete) {
            goBack()
        }
    }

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

    LaunchedEffect(titleState.titleError) {
        if (titleState.titleError !is NativeText.Empty) {
            showSnackbar(titleState.titleError)
        }
    }

    NavigationBackHandler(
        state = rememberNavigationEventState(NavigationEventInfo.None),
        isBackEnabled = true,
        onBackCompleted = {
            goBack()
        }
    )

    TaigaLoadingDialog(isVisible = state.isLoading)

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

    DatePickerDialogWidget(
        isVisible = dueDateState.isDueDateDatePickerVisible,
        onDismissRequest = { dueDateState.setDueDateDatePickerVisibility(false) },
        onDismissButonClick = { dueDateState.setDueDateDatePickerVisibility(false) },
        onConfirmButtonClick = { dateMillis ->
            state.setDueDate(dateMillis)
            dueDateState.setDueDateDatePickerVisibility(false)
        }
    )

    ConfirmActionDialog(
        isVisible = assigneesState.isRemoveAssigneeDialogVisible,
        title = stringResource(RString.remove_user_title),
        description = stringResource(RString.remove_user_text),
        onConfirm = {
            state.removeAssignee()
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

    if (state.initialLoadError !is NativeText.Empty) {
        ErrorStateWidget(
            modifier = Modifier.fillMaxSize(),
            message = state.initialLoadError,
            onRetry = {
                state.retryLoadUserStory()
            }
        )
    } else if (state.currentUserStory != null) {
        WorkItemDropdownMenuWidget(
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentSize(Alignment.TopEnd),
            isExpanded = state.isDropdownMenuExpanded,
            onDismissRequest = { state.setDropdownMenuExpanded(false) },
            showSnackbar = showSnackbar,
            url = state.currentUserStory?.copyLinkUrl ?: "",
            isBlocked = state.currentUserStory?.blockedNote != null,
            setDeleteAlertVisible = {
                state.setIsDeleteDialogVisible(it)
            },
            setBlockDialogVisible = {
                blockState.setIsBlockDialogVisible(it)
            },
            doOnUnblock = {
                state.onBlockToggle(false, null)
            },
            canDelete = state.canDeleteUserStory,
            canModify = state.canEditUserStory,
            isOffline = isOffline
        )

        UserStoryDetailsScreenContent(
            state = state,
            titleState = titleState,
            badgeState = badgeState,
            tagsState = tagsState,
            commentsState = commentsState,
            attachmentsState = attachmentsState,
            watchersState = watchersState,
            customFieldsState = customFieldsState,
            dueDateState = dueDateState,
            assigneesState = assigneesState,
            descriptionState = descriptionState,
            members = mentionsState.members,
            goToEditDescription = goToEditDescription,
            goToEditTags = goToEditTags,
            goToProfile = goToProfile,
            goToEditAssignee = goToEditAssignee,
            goToEditWatchers = goToEditWatchers,
            goToEpic = goToEpic,
            goToEditEpics = goToEditEpics,
            isOffline = isOffline
        )
    }
}

@Composable
private fun UserStoryDetailsScreenContent(
    state: UserStoryDetailsState,
    titleState: WorkItemTitleState,
    badgeState: WorkItemBadgeState,
    tagsState: WorkItemTagsState,
    commentsState: WorkItemCommentsState,
    attachmentsState: WorkItemAttachmentsState,
    customFieldsState: WorkItemCustomFieldsState,
    watchersState: WorkItemWatchersState,
    dueDateState: WorkItemDueDateState,
    assigneesState: WorkItemMultipleAssigneesState,
    descriptionState: WorkItemDescriptionState,
    members: ImmutableList<TeamMember>,
    isOffline: Boolean,
    goToEditDescription: (description: String, id: Long) -> Unit,
    goToEditTags: (id: Long) -> Unit,
    goToProfile: (Long) -> Unit,
    goToEditAssignee: (id: Long) -> Unit,
    goToEditWatchers: (id: Long) -> Unit,
    goToEpic: (epicId: Long, ref: Long) -> Unit,
    goToEditEpics: (userStoryId: Long) -> Unit
) {
    requireNotNull(state.currentUserStory)

    Column(
        modifier = Modifier.fillMaxSize()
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
                    canModify = state.canEditUserStory,
                    isOffline = isOffline
                )

                WorkItemBlockedBannerWidget(blockedNote = state.currentUserStory.blockedNote)

                WorkItemBadgesWidget(
                    badgeState = badgeState,
                    canModify = state.canEditUserStory,
                    isOffline = isOffline
                )

                WorkItemEpicInfoWidget(
                    canModifyRelatedEpic = state.canModifyRelatedEpic,
                    areUserStoryEpicsLoading = state.areUserStoryEpicsLoading,
                    userStoryEpics = state.currentUserStory.userStoryEpics,
                    onEpicClick = { epic ->
                        goToEpic(epic.id, epic.ref)
                    },
                    onEpicRemoveClick = { epic ->
                        state.onEpicRemoveClick(epic.id)
                    },
                    isOffline = isOffline,
                    onLinkToEpicClick = {
                        state.onGoingToEditEpics()
                        goToEditEpics(state.currentUserStory.id)
                    }
                )

                if (state.currentUserStory.wasPromotedFromTask) {
                    Box(
                        modifier = Modifier.fillMaxWidth(),
                        contentAlignment = Alignment.TopStart
                    ) {
                        Text(
                            text = stringResource(RString.user_story_was_task),
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }

                WorkItemDescriptionWidget(
                    description = state.currentUserStory.description,
                    onDescriptionClick = {
                        goToEditDescription(
                            state.currentUserStory.description,
                            state.currentUserStory.id
                        )
                    },
                    descriptionState = descriptionState,
                    canModify = state.canEditUserStory,
                    isOffline = isOffline,
                    members = members,
                    onMentionClick = goToProfile,
                    onDescriptionCheckboxToggle = state.onDescriptionCheckboxToggle
                )

                WorkItemTagsWidget(
                    tagsState = tagsState,
                    onTagRemoveClick = state.onTagRemove,
                    goToEditTags = {
                        state.onEditTags()
                        goToEditTags(state.currentUserStory.id)
                    },
                    canModify = state.canEditUserStory,
                    isOffline = isOffline
                )

                WorkItemDueDateWidget(
                    dueDateState = dueDateState,
                    setDueDate = { value ->
                        state.setDueDate(value)
                    },
                    canModify = state.canEditUserStory,
                    isOffline = isOffline
                )

                CreatedByWidget(
                    goToProfile = goToProfile,
                    creator = state.creator,
                    createdDateTime = state.currentUserStory.createdDateTime
                )

                MultipleAssignedToWidget(
                    assigneesState = assigneesState,
                    goToProfile = goToProfile,
                    onAssignToMe = state.onAssignToMe,
                    onAddAssigneeClick = {
                        state.onGoingToEditAssignees()
                        goToEditAssignee(state.currentUserStory.id)
                    },
                    canModify = state.canEditUserStory,
                    isOffline = isOffline
                )

                WatchersWidget(
                    goToProfile = goToProfile,
                    watchersState = watchersState,
                    onAddWatcherClick = {
                        state.onGoingToEditWatchers()
                        goToEditWatchers(state.currentUserStory.id)
                    },
                    onAddMeToWatchersClick = state.onAddMeToWatchersClick,
                    onRemoveMeFromWatchersClick = state.onRemoveMeFromWatchersClick,
                    canModify = state.canEditUserStory,
                    isOffline = isOffline
                )

                CustomFieldsSectionWidget(
                    customFieldsState = customFieldsState,
                    onCustomFieldSave = state.onCustomFieldSave,
                    canModify = state.canEditUserStory,
                    isOffline = isOffline
                )

                AttachmentsSectionWidget(
                    attachmentsState = attachmentsState,
                    onAttachmentAdd = { file ->
                        state.onAttachmentAdd(file)
                    },
                    onAttachmentRemove = {
                        state.onAttachmentRemove(it)
                    },
                    canModify = state.canEditUserStory,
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
