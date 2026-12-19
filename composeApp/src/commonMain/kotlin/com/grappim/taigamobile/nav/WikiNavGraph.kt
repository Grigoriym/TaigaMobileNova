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
import com.grappim.kit.navigation.sendResult
import com.grappim.kit.uikit.NativeText
import com.grappim.taigamobile.core.domain.TaskIdentifier
import com.grappim.taigamobile.feature.profile.ui.navigateToProfileScreen
import com.grappim.taigamobile.feature.wiki.ui.bookmark.create.WikiCreateBookmarkScreen
import com.grappim.taigamobile.feature.wiki.ui.bookmark.list.WikiBookmarksScreen
import com.grappim.taigamobile.feature.wiki.ui.nav.WikiCreateLinkNavDestination
import com.grappim.taigamobile.feature.wiki.ui.nav.WikiCreatePageNavDestination
import com.grappim.taigamobile.feature.wiki.ui.nav.WikiLinksNavDestination
import com.grappim.taigamobile.feature.wiki.ui.nav.WikiPageNavDestination
import com.grappim.taigamobile.feature.wiki.ui.nav.WikiPagesNavDestination
import com.grappim.taigamobile.feature.wiki.ui.nav.navigateToWikiPage
import com.grappim.taigamobile.feature.wiki.ui.page.create.WikiCreatePageScreen
import com.grappim.taigamobile.feature.wiki.ui.page.details.WikiPageScreen
import com.grappim.taigamobile.feature.wiki.ui.page.list.WikiPagesScreen
import com.grappim.taigamobile.feature.workitem.ui.screens.editdescription.navigateToWorkItemEditDescription
import com.grappim.taigamobile.main.ListUpdateDataOnBack
import com.grappim.taigamobile.main.PaneTopBarHost
import com.grappim.taigamobile.main.PaneTopBars
import com.grappim.taigamobile.main.sendUpdateDataOnBack

@OptIn(ExperimentalMaterial3AdaptiveApi::class)
fun EntryProviderScope<NavKey>.wikiNavGraph(
    paneTopBars: PaneTopBars,
    showSnackbar: (NativeText) -> Unit,
    navigator: Navigator
) {
    entry<WikiCreatePageNavDestination> {
        val resultBus = LocalResultBus.current
        WikiCreatePageScreen(
            goToWikiPage = { slug, id ->
                resultBus.sendResult(ListUpdateDataOnBack)
                navigator.navigateToWikiPage(
                    slug = slug,
                    id = id,
                    replaceCurrent = true
                )
            }
        )
    }

    entry<WikiCreateLinkNavDestination> {
        val resultBus = LocalResultBus.current
        WikiCreateBookmarkScreen(
            goToWikiPage = { href, id ->
                resultBus.sendResult(ListUpdateDataOnBack)
                navigator.navigateToWikiPage(
                    slug = href,
                    id = id,
                    replaceCurrent = true
                )
            }
        )
    }

    entry<WikiPageNavDestination>(metadata = ListDetailSceneStrategy.detailPane()) { route ->
        PaneTopBarHost(paneTopBars = paneTopBars, defaultGoBack = { navigator.goBack() }) {
            val resultBus = LocalResultBus.current
            WikiPageScreen(
                route = route,
                showSnackbar = showSnackbar,
                goToProfile = { userId ->
                    navigator.navigateToProfileScreen(userId)
                },
                goBack = {
                    resultBus.sendUpdateDataOnBack()
                    navigator.goBack()
                },
                goToEditDescription = { description: String, id: Long ->
                    navigator.navigateToWorkItemEditDescription(
                        description = description,
                        workItemId = id,
                        taskIdentifier = TaskIdentifier.Wiki
                    )
                }
            )
        }
    }

    entry<WikiPagesNavDestination>(metadata = ListDetailSceneStrategy.listPane()) {
        PaneTopBarHost(paneTopBars = paneTopBars, defaultGoBack = { navigator.goBack() }) {
            var updateData by remember { mutableIntStateOf(0) }
            ResultEffect<ListUpdateDataOnBack> { updateData++ }
            WikiPagesScreen(
                showSnackbar = showSnackbar,
                updateData = updateData,
                goToWikiCreatePage = {
                    navigator.navigate(WikiCreatePageNavDestination)
                },
                goToWikiPage = { slug, id ->
                    navigator.navigateToWikiPage(slug, id)
                }
            )
        }
    }

    entry<WikiLinksNavDestination>(metadata = ListDetailSceneStrategy.listPane()) {
        PaneTopBarHost(paneTopBars = paneTopBars, defaultGoBack = { navigator.goBack() }) {
            var updateData by remember { mutableIntStateOf(0) }
            ResultEffect<ListUpdateDataOnBack> { updateData++ }
            WikiBookmarksScreen(
                showSnackbar = showSnackbar,
                updateData = updateData,
                goToWikiCreateBookmark = {
                    navigator.navigate(WikiCreateLinkNavDestination)
                },
                goToWikiPage = { slug, id ->
                    navigator.navigateToWikiPage(slug, id)
                }
            )
        }
    }
}
