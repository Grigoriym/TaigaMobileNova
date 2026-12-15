package com.grappim.taigamobile.feature.wiki.ui.page.details

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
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
import com.grappim.taigamobile.feature.wiki.ui.nav.WikiPageNavDestination
import com.grappim.taigamobile.feature.wiki.ui.widgets.WikiPageDropDownMenuWidget
import com.grappim.taigamobile.feature.workitem.ui.delegates.attachments.WorkItemAttachmentsState
import com.grappim.taigamobile.feature.workitem.ui.delegates.description.WorkItemDescriptionState
import com.grappim.taigamobile.feature.workitem.ui.widgets.AttachmentsSectionWidget
import com.grappim.taigamobile.feature.workitem.ui.widgets.WorkItemDescriptionWidget
import com.grappim.taigamobile.strings.RString
import com.grappim.taigamobile.strings.generated.resources.delete_wiki_text
import com.grappim.taigamobile.strings.generated.resources.delete_wiki_title
import com.grappim.taigamobile.strings.generated.resources.last_modification
import com.grappim.taigamobile.uikit.generated.resources.ic_options
import com.grappim.taigamobile.uikit.state.LocalOfflineState
import com.grappim.taigamobile.uikit.theme.TaigaMobileTheme
import com.grappim.taigamobile.uikit.utils.PreviewTaigaDarkLight
import com.grappim.taigamobile.uikit.utils.RDrawable
import com.grappim.taigamobile.uikit.widgets.TaigaHeightSpacer
import com.grappim.taigamobile.uikit.widgets.dialog.ConfirmActionDialog
import com.grappim.taigamobile.uikit.widgets.dialog.TaigaLoadingDialog
import com.grappim.taigamobile.uikit.widgets.list.UserItem
import com.grappim.taigamobile.utils.ui.ObserveAsEvents
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf
import kotlinx.collections.immutable.toImmutableList
import org.jetbrains.compose.resources.stringResource
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.parameter.parametersOf

@Composable
fun WikiPageScreen(
    route: WikiPageNavDestination,
    goBack: () -> Unit,
    goToProfile: (userId: Long) -> Unit,
    showSnackbar: (NativeText) -> Unit,
    goToEditDescription: (String, Long) -> Unit,
    viewModel: WikiPageViewModel = koinViewModel { parametersOf(route) }
) {
    val topBarController = LocalTopBarConfig.current

    val state by viewModel.state.collectAsStateWithLifecycle()
    val attachmentsState by viewModel.attachmentsState.collectAsStateWithLifecycle()
    val descriptionState by viewModel.descriptionState.collectAsStateWithLifecycle()
    val mentionsState by viewModel.mentionsState.collectAsStateWithLifecycle()
    val isOffline = LocalOfflineState.current

    LaunchedEffect(topBarController, state.shouldShowActions) {
        topBarController.update(
            TopBarConfig(
                title =
                    NativeText.Simple(state.link?.title ?: state.pageSlug),
                navigationIcon = NavigationIconConfig.Back(onBackClick = { goBack() }),
                actions = buildList {
                    if (state.shouldShowActions) {
                        add(
                            TopBarActionIconButton(
                                drawable = RDrawable.ic_options,
                                contentDescription = "More",
                                onClick = {
                                    state.setDropdownMenuExpanded(true)
                                }
                            )
                        )
                    }
                }.toImmutableList()
            )
        )
    }

    ObserveAsEvents(viewModel.deleteWikiPageResult) {
        goBack()
    }

    NavigationBackHandler(
        state = rememberNavigationEventState(NavigationEventInfo.None),
        isBackEnabled = true,
        onBackCompleted = {
            goBack()
        }
    )

    LaunchedEffect(state.error) {
        if (state.error.isNotEmpty()) {
            showSnackbar(state.error)
        }
    }

    ConfirmActionDialog(
        isVisible = state.isDeleteAlertVisible,
        onConfirm = {
            state.setDeleteAlertVisible(false)
            state.onDeleteConfirm()
        },
        onDismiss = { state.setDeleteAlertVisible(false) },
        title = stringResource(RString.delete_wiki_title),
        description = stringResource(RString.delete_wiki_text)
    )

    WikiPageDropDownMenuWidget(
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentSize(Alignment.TopEnd),
        state = state,
        isOffline = isOffline
    )

    TaigaLoadingDialog(isVisible = state.isLoading)

    if (state.currentPage != null) {
        WikiPageScreenContent(
            state = state,
            attachmentsState = attachmentsState,
            descriptionState = descriptionState,
            members = mentionsState.members,
            onUserItemClick = goToProfile,
            onMentionClick = goToProfile,
            goToEditDescription = goToEditDescription,
            isOffline = isOffline
        )
    }
}

@Composable
fun WikiPageScreenContent(
    state: WikiPageState,
    attachmentsState: WorkItemAttachmentsState,
    descriptionState: WorkItemDescriptionState,
    isOffline: Boolean,
    goToEditDescription: (String, Long) -> Unit,
    modifier: Modifier = Modifier,
    members: ImmutableList<TeamMember> = persistentListOf(),
    onUserItemClick: (userId: Long) -> Unit = { _ -> },
    onMentionClick: (userId: Long) -> Unit = { _ -> }
) {
    requireNotNull(state.currentPage)

    Box(
        modifier = modifier
            .fillMaxSize()
            .imePadding()
    ) {
        val sectionsPadding = 24.dp

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp, vertical = 4.dp)
                .background(MaterialTheme.colorScheme.surface)
                .verticalScroll(rememberScrollState())
        ) {
            WorkItemDescriptionWidget(
                description = state.currentPage.content,
                onDescriptionClick = {
                    goToEditDescription(
                        state.currentPage.content,
                        state.currentPage.id
                    )
                },
                descriptionState = descriptionState,
                canModify = state.canModifyPage,
                isOffline = isOffline,
                members = members,
                onMentionClick = onMentionClick,
                onDescriptionCheckboxToggle = state.onDescriptionCheckboxToggle
            )

            TaigaHeightSpacer(sectionsPadding)

            Text(
                text = stringResource(RString.last_modification),
                style = MaterialTheme.typography.titleSmall
            )

            TaigaHeightSpacer(8.dp)

            if (state.user != null) {
                UserItem(
                    displayName = state.user.displayName,
                    avatarUrl = state.user.photo,
                    dateTime = state.currentPage.modifiedDate,
                    onUserItemClick = {
                        onUserItemClick(state.user.actualId)
                    }
                )
            }

            TaigaHeightSpacer(sectionsPadding)

            AttachmentsSectionWidget(
                attachmentsState = attachmentsState,
                onAttachmentAdd = { file ->
                    state.onAttachmentAdd(file)
                },
                onAttachmentRemove = {
                    state.onAttachmentRemove(it)
                },
                canModify = state.canModifyPage,
                isOffline = isOffline
            )

            TaigaHeightSpacer(sectionsPadding)
        }
    }
}

@[Composable PreviewTaigaDarkLight]
private fun WikiPagePreview() {
    TaigaMobileTheme {
        WikiPageScreenContent(
            state = WikiPageState(
                pageSlug = "adasds"
            ),
            attachmentsState = WorkItemAttachmentsState(),
            goToEditDescription = { _, _ -> },
            descriptionState = WorkItemDescriptionState(),
            isOffline = false
        )
    }
}
