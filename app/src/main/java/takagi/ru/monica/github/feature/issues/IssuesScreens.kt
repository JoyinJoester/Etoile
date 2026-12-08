package takagi.ru.monica.github.feature.issues

import takagi.ru.monica.github.component.githubConfirmedAction

import takagi.ru.monica.github.design.GithubAdaptiveLayout
import takagi.ru.monica.github.component.githubFullSpanItem
import takagi.ru.monica.github.component.GithubAdaptiveGrid
import takagi.ru.monica.github.component.GithubAdaptiveDetailLayout
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.clickable
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Label
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ChatBubbleOutline
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.LockOpen
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.RadioButtonChecked
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.rememberScrollState
import takagi.ru.monica.github.component.githubCollectionSurface
import takagi.ru.monica.github.component.githubCollectionPadding
import takagi.ru.monica.github.component.GithubCollectionDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.semantics.Role
import takagi.ru.monica.R
import takagi.ru.monica.github.component.GithubCommentCard
import takagi.ru.monica.github.component.GithubListLoadingState
import takagi.ru.monica.github.component.GithubSkeletonRow
import takagi.ru.monica.github.component.githubRelativeTime
import takagi.ru.monica.github.component.GithubAvatar
import takagi.ru.monica.github.component.GithubCommentEditorScreen
import takagi.ru.monica.github.component.GithubConversationContentEditor
import takagi.ru.monica.github.component.GithubDetailScaffold
import takagi.ru.monica.github.component.GithubFilterRow
import takagi.ru.monica.github.component.GithubAssigneesEditorSheet
import takagi.ru.monica.github.component.GithubLabelRow
import takagi.ru.monica.github.component.GithubListOrderingSheet
import takagi.ru.monica.github.component.GithubListSearchField
import takagi.ru.monica.github.component.GithubLabelsEditorSheet
import takagi.ru.monica.github.component.GithubMessageState
import takagi.ru.monica.github.component.GithubMetadataRow
import takagi.ru.monica.github.component.GithubMilestoneEditorSheet
import takagi.ru.monica.github.component.GithubModalBottomSheet
import takagi.ru.monica.github.component.GithubOpenOnGithubButton
import takagi.ru.monica.github.component.GithubPagedListStatus
import takagi.ru.monica.github.component.GithubSectionHeader
import takagi.ru.monica.github.component.GithubSheetHeader
import takagi.ru.monica.github.component.GithubUserMetadataLine
import takagi.ru.monica.github.component.GithubUserGroup
import takagi.ru.monica.data.DesignStyle
import takagi.ru.monica.github.design.GithubExpressiveShapes
import takagi.ru.monica.github.design.GithubIconShapeContainer
import takagi.ru.monica.github.design.GithubMetaTag
import takagi.ru.monica.github.design.LocalDesignStyle
import takagi.ru.monica.github.domain.GithubIssue
import takagi.ru.monica.github.domain.GithubIssueComment
import takagi.ru.monica.github.domain.GithubIssueCommentDraft
import takagi.ru.monica.github.domain.GithubIssueState
import takagi.ru.monica.github.domain.GithubIssueLabel
import takagi.ru.monica.github.domain.GithubIssueMilestone
import takagi.ru.monica.github.domain.GithubUserSummary
import takagi.ru.monica.github.navigation.GithubWebUrls
import takagi.ru.monica.ui.components.MarkdownImageContext
import takagi.ru.monica.ui.components.MarkdownPreviewText

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun IssuesScreen(
    state: IssuesUiState,
    onAction: (IssuesAction) -> Unit,
    onBack: () -> Unit,
    onOpenIssue: (GithubIssue) -> Unit,
    canCreateIssue: Boolean,
    onCreateIssue: () -> Unit,
    onSignIn: () -> Unit,
    onOpenExternal: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val issueStates = GithubIssueState.entries
    var orderingOpen by remember { mutableStateOf(false) }
    GithubDetailScaffold(
        contentMaxWidth = GithubAdaptiveLayout.wideContentMaxWidth,
        title = state.name,
        subtitle = stringResource(R.string.github_issues),
        backContentDescription = stringResource(R.string.github_back),
        onBack = onBack,
        modifier = modifier,
        actions = {
            IconButton(onClick = if (canCreateIssue) onCreateIssue else onSignIn) {
                Icon(Icons.Default.Add, contentDescription = stringResource(R.string.github_new_issue))
            }
            GithubOpenOnGithubButton {
                onOpenExternal(GithubWebUrls.issues(state.fullName))
            }
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding)) {
            GithubFilterRow(
                labels = listOf(
                    stringResource(R.string.github_issue_open),
                    stringResource(R.string.github_issue_closed)
                ),
                selectedIndex = issueStates.indexOf(state.selectedState),
                onSelected = { onAction(IssuesAction.SelectState(issueStates[it])) },
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
            )
            GithubListSearchField(
                value = state.searchQuery,
                onValueChange = { onAction(IssuesAction.SearchChanged(it)) },
                label = stringResource(R.string.github_search_repository_issues),
                clearContentDescription = stringResource(R.string.github_clear_search),
                orderingContentDescription = stringResource(R.string.github_list_sort_and_filter),
                onOpenOrdering = { orderingOpen = true },
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp),
                compact = true
            )
            GithubListLoadingState(
                isLoading = state.isLoading,
                hasItems = state.items.isNotEmpty(),
                row = GithubSkeletonRow.LIST,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
            )

            GithubAdaptiveGrid(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp)
            ) {
                items(state.items, key = GithubIssue::id) { issue ->
                    IssueRow(
                        issue = issue,
                        onClick = { onOpenIssue(issue) },
                        modifier = Modifier.animateItem()
                    )
                }
                githubFullSpanItem(key = "list-status") {
                    GithubPagedListStatus(
                        itemCount = state.items.size,
                        isInitialLoading = state.isLoading,
                        isLoadingMore = state.isLoadingMore,
                        hasError = state.error,
                        canLoadMore = state.canLoadMore,
                        errorMessage = stringResource(R.string.github_issue_list_error),
                        emptyMessage = stringResource(
                            if (state.isSearching) {
                                R.string.github_no_issue_matches
                            } else {
                                R.string.github_no_issues
                            }
                        ),
                        onRetry = { onAction(IssuesAction.Retry) },
                        emptyIcon = Icons.Default.RadioButtonChecked,
                        onLoadMore = { onAction(IssuesAction.LoadMore) }
                    )
                }
            }
        }
    }
    if (orderingOpen) {
        GithubListOrderingSheet(
            title = stringResource(R.string.github_sort_issues),
            subtitle = stringResource(R.string.github_list_sort_subtitle),
            sort = state.sort,
            direction = state.direction,
            onSelectOrdering = { sort, direction ->
                orderingOpen = false
                onAction(IssuesAction.SelectOrdering(sort, direction))
            },
            onDismissRequest = { orderingOpen = false }
        )
    }
}

@Composable
fun IssueDetailScreen(
    state: IssueDetailUiState,
    onAction: (IssueDetailAction) -> Unit,
    onBack: () -> Unit,
    canWrite: Boolean,
    onSignIn: () -> Unit,
    onOpenExternal: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var labelsOpen by remember(state.fullName, state.number, state.viewerAccountId) { mutableStateOf(false) }
    var selectedLabels by remember(state.fullName, state.number, state.viewerAccountId) { mutableStateOf(emptySet<String>()) }
    var labelSaveRequested by remember(state.fullName, state.number, state.viewerAccountId) { mutableStateOf(false) }
    var assigneesOpen by remember(state.fullName, state.number, state.viewerAccountId) { mutableStateOf(false) }
    var selectedAssignees by remember(state.fullName, state.number, state.viewerAccountId) { mutableStateOf(emptySet<String>()) }
    var assigneeSaveRequested by remember(state.fullName, state.number, state.viewerAccountId) { mutableStateOf(false) }
    var milestonesOpen by remember(state.fullName, state.number, state.viewerAccountId) { mutableStateOf(false) }
    var selectedMilestone by remember(state.fullName, state.number, state.viewerAccountId) { mutableStateOf<Int?>(null) }
    var milestoneSaveRequested by remember(state.fullName, state.number, state.viewerAccountId) { mutableStateOf(false) }
    var managementOpen by remember(state.fullName, state.number, state.viewerAccountId) { mutableStateOf(false) }
    var contentEditorOpen by remember(state.fullName, state.number, state.viewerAccountId) { mutableStateOf(false) }
    var commentEditorOpen by remember(state.fullName, state.number, state.viewerAccountId) { mutableStateOf(false) }
    var commentSubmitRequested by remember(state.fullName, state.number, state.viewerAccountId) { mutableStateOf(false) }
    var editTitle by remember(state.fullName, state.number, state.viewerAccountId) { mutableStateOf("") }
    var editBody by remember(state.fullName, state.number, state.viewerAccountId) { mutableStateOf("") }
    var contentSaveRequested by remember(state.fullName, state.number, state.viewerAccountId) { mutableStateOf(false) }
    LaunchedEffect(state.isUpdatingLabels, state.labelsUpdateError, labelSaveRequested) {
        if (labelSaveRequested && !state.isUpdatingLabels) {
            if (!state.labelsUpdateError) labelsOpen = false
            labelSaveRequested = false
        }
    }
    LaunchedEffect(state.isUpdatingAssignees, state.assigneesUpdateError, assigneeSaveRequested) {
        if (assigneeSaveRequested && !state.isUpdatingAssignees) {
            if (!state.assigneesUpdateError) assigneesOpen = false
            assigneeSaveRequested = false
        }
    }
    LaunchedEffect(state.isUpdatingMilestone, state.milestoneUpdateError, milestoneSaveRequested) {
        if (milestoneSaveRequested && !state.isUpdatingMilestone) {
            if (!state.milestoneUpdateError) milestonesOpen = false
            milestoneSaveRequested = false
        }
    }
    LaunchedEffect(state.isUpdatingContent, state.contentUpdateError, contentSaveRequested) {
        if (contentSaveRequested && !state.isUpdatingContent) {
            if (!state.contentUpdateError && !state.contentValidationError) contentEditorOpen = false
            contentSaveRequested = false
        }
    }
    LaunchedEffect(state.isSubmittingComment, state.commentSubmitError, commentSubmitRequested) {
        if (commentSubmitRequested && !state.isSubmittingComment) {
            if (!state.commentSubmitError && !state.commentValidationError) commentEditorOpen = false
            commentSubmitRequested = false
        }
    }
    if (commentEditorOpen) {
        GithubCommentEditorScreen(
            value = state.commentDraft,
            maxLength = GithubIssueCommentDraft.MAX_BODY_LENGTH,
            canWrite = canWrite,
            isValidationError = state.commentValidationError,
            isSubmitError = state.commentSubmitError,
            isSubmitting = state.isSubmittingComment,
            onValueChange = { onAction(IssueDetailAction.CommentChanged(it)) },
            onSubmit = {
                commentSubmitRequested = true
                onAction(IssueDetailAction.SubmitComment)
            },
            onSignIn = onSignIn,
            onBack = { if (!state.isSubmittingComment) commentEditorOpen = false },
            disabledMessage = state.issue?.takeIf { it.isLocked }?.let {
                stringResource(R.string.github_locked_comment_disabled)
            }
        )
        return
    }
    GithubDetailScaffold(
        title = "#${state.number}",
        contentMaxWidth = GithubAdaptiveLayout.wideContentMaxWidth,
        subtitle = state.fullName,
        backContentDescription = stringResource(R.string.github_back),
        onBack = onBack,
        modifier = modifier,
        floatingActionButton = {
            if (state.issue != null) {
                FloatingActionButton(
                    onClick = { commentEditorOpen = true },
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                ) {
                    Icon(
                        imageVector = Icons.Default.ChatBubbleOutline,
                        contentDescription = stringResource(R.string.github_write_comment)
                    )
                }
            }
        },
        actions = {
            IconButton(
                onClick = { managementOpen = true },
                enabled = state.issue != null && state.canManage
            ) {
                Icon(
                    imageVector = Icons.Default.MoreVert,
                    contentDescription = stringResource(R.string.github_manage_issue)
                )
            }
            GithubOpenOnGithubButton {
                onOpenExternal(GithubWebUrls.issue(state.fullName, state.number))
            }
        }
    ) { padding ->
        val issue = state.issue
        when {
            issue == null && state.isLoadingIssue -> Box(
                modifier = Modifier.fillMaxSize().padding(padding),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
            issue == null && state.issueError -> GithubMessageState(
                title = stringResource(R.string.github_issue_load_error),
                color = MaterialTheme.colorScheme.error,
                actionLabel = stringResource(R.string.github_retry),
                onAction = { onAction(IssueDetailAction.RetryIssue) },
                modifier = Modifier.padding(padding).padding(horizontal = 20.dp)
            )
            issue != null -> GithubAdaptiveDetailLayout(
                modifier = Modifier.fillMaxSize().padding(padding).consumeWindowInsets(padding).imePadding(),
                sidebar = { paneModifier ->
                  LazyColumn(
                        modifier = paneModifier,
                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
                    ) {
                        item(key = "issue-summary") {
                            IssueBody(
                                issue = issue,
                                fullName = state.fullName,
                                managementError = state.stateUpdateError || state.lockUpdateError ||
                                    state.labelsUpdateError || state.assigneesUpdateError ||
                                    state.milestoneUpdateError || state.contentUpdateError,
                                onOpenExternal = onOpenExternal,
                                showDescription = false
                            )
                        }
                    }
                }
            ) { paneModifier, expanded ->
                LazyColumn(
                    modifier = paneModifier,
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
                ) {
                    item(key = "issue-body") {
                        if (expanded) {
                            Surface(
                                shape = GithubExpressiveShapes.container,
                                color = MaterialTheme.colorScheme.surfaceContainerLow
                            ) {
                                Column(Modifier.fillMaxWidth().padding(20.dp)) {
                                    IssueDescription(issue, state.fullName, onOpenExternal)
                                }
                            }
                        } else {
                            IssueBody(
                                issue = issue,
                                fullName = state.fullName,
                                managementError = state.stateUpdateError || state.lockUpdateError ||
                                    state.labelsUpdateError || state.assigneesUpdateError ||
                                    state.milestoneUpdateError || state.contentUpdateError,
                                onOpenExternal = onOpenExternal
                            )
                        }
                    }
                    item { GithubSectionHeader(title = stringResource(R.string.github_comments)) }
                    if (state.isLoadingComments) {
                        item {
                            Box(
                                modifier = Modifier.fillMaxWidth().padding(vertical = 32.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                CircularProgressIndicator()
                            }
                        }
                    }
                    items(state.comments, key = GithubIssueComment::id) { comment ->
                        GithubCommentCard(
                            comment = comment,
                            fullName = state.fullName,
                            onOpenExternal = onOpenExternal,
                            activeReactions = state.activeReactions[comment.id].orEmpty(),
                            isReactionUpdating = comment.id in state.reactionBusyCommentIds,
                            hasReactionError = comment.id in state.reactionErrorCommentIds,
                            canReact = canWrite,
                            onReaction = { reaction ->
                                onAction(IssueDetailAction.ToggleCommentReaction(comment.id, reaction))
                            }
                        )
                        if (state.viewerLogin != null && state.viewerLogin.equals(comment.author.login, true)) {
                            IssueCommentActions(comment, state.commentMutationBusy, state.commentMutationError, onAction)
                        }
                    }
                    item(key = "comments-status") {
                        GithubPagedListStatus(
                            itemCount = state.comments.size,
                            isInitialLoading = state.isLoadingComments,
                            isLoadingMore = state.isLoadingMoreComments,
                            hasError = state.commentsError,
                            canLoadMore = state.canLoadMoreComments,
                            errorMessage = stringResource(R.string.github_comments_load_error),
                            emptyMessage = stringResource(R.string.github_no_comments),
                            onRetry = { onAction(IssueDetailAction.RetryComments) },
                            onLoadMore = { onAction(IssueDetailAction.LoadMoreComments) },
                            compact = true
                        )
                    }
                }
            }
        }
    }
    if (labelsOpen) {
        GithubLabelsEditorSheet(
            labels = state.availableLabels,
            selected = selectedLabels,
            isLoading = state.isLoadingLabels,
            isLoadingMore = state.isLoadingMoreLabels,
            hasError = state.labelsError,
            canLoadMore = state.nextLabelsPage != null,
            isSaving = state.isUpdatingLabels,
            saveError = state.labelsUpdateError,
            saveErrorMessage = stringResource(R.string.github_issue_labels_update_error),
            onToggle = { name ->
                selectedLabels = if (name in selectedLabels) selectedLabels - name else selectedLabels + name
            },
            onLoadMore = { onAction(IssueDetailAction.LoadMoreLabels) },
            onRetry = { onAction(IssueDetailAction.LoadLabels) },
            onSave = {
                labelSaveRequested = true
                onAction(IssueDetailAction.UpdateLabels(selectedLabels.toList()))
            },
            onDismiss = { if (!state.isUpdatingLabels) labelsOpen = false }
        )
    }
    if (assigneesOpen) {
        GithubAssigneesEditorSheet(
            assignees = state.availableAssignees,
            selected = selectedAssignees,
            isLoading = state.isLoadingAssignees,
            isLoadingMore = state.isLoadingMoreAssignees,
            hasError = state.assigneesError,
            canLoadMore = state.nextAssigneesPage != null,
            isSaving = state.isUpdatingAssignees,
            saveError = state.assigneesUpdateError,
            saveErrorMessage = stringResource(R.string.github_issue_assignees_update_error),
            onToggle = { login ->
                selectedAssignees = if (login in selectedAssignees) {
                    selectedAssignees - login
                } else {
                    selectedAssignees + login
                }
            },
            onLoadMore = { onAction(IssueDetailAction.LoadMoreAssignees) },
            onRetry = { onAction(IssueDetailAction.LoadAssignees) },
            onSave = {
                assigneeSaveRequested = true
                onAction(IssueDetailAction.UpdateAssignees(selectedAssignees.toList()))
            },
            onDismiss = { if (!state.isUpdatingAssignees) assigneesOpen = false }
        )
    }
    if (milestonesOpen) {
        GithubMilestoneEditorSheet(
            milestones = state.availableMilestones,
            selected = selectedMilestone,
            isLoading = state.isLoadingMilestones,
            isLoadingMore = state.isLoadingMoreMilestones,
            hasError = state.milestonesError,
            canLoadMore = state.nextMilestonesPage != null,
            isSaving = state.isUpdatingMilestone,
            saveError = state.milestoneUpdateError,
            saveErrorMessage = stringResource(R.string.github_issue_milestone_update_error),
            onSelect = { selectedMilestone = it },
            onLoadMore = { onAction(IssueDetailAction.LoadMoreMilestones) },
            onRetry = { onAction(IssueDetailAction.LoadMilestones) },
            onSave = {
                milestoneSaveRequested = true
                onAction(IssueDetailAction.UpdateMilestone(selectedMilestone))
            },
            onDismiss = { if (!state.isUpdatingMilestone) milestonesOpen = false }
        )
    }
    if (managementOpen && state.issue != null) {
        IssueManagementSheet(
            issue = state.issue,
            isBusy = state.isUpdatingState || state.isUpdatingLock,
            canEditContent = state.canEditContent,
            canTriage = state.canTriage,
            canChangeState = state.canChangeState,
            canLock = state.canLock,
            onEditContent = {
                managementOpen = false
                editTitle = state.issue.title
                editBody = state.issue.body.orEmpty()
                contentEditorOpen = true
            },
            onEditLabels = {
                managementOpen = false
                selectedLabels = state.issue.labels.map(GithubIssueLabel::name).toSet()
                labelsOpen = true
                onAction(IssueDetailAction.LoadLabels)
            },
            onEditAssignees = {
                managementOpen = false
                selectedAssignees = state.issue.assignees.map(GithubUserSummary::login).toSet()
                assigneesOpen = true
                onAction(IssueDetailAction.LoadAssignees)
            },
            onEditMilestone = {
                managementOpen = false
                selectedMilestone = state.issue.milestone?.number
                milestonesOpen = true
                onAction(IssueDetailAction.LoadMilestones)
            },
            onToggleState = {
                managementOpen = false
                onAction(IssueDetailAction.ToggleState)
            },
            onToggleLock = {
                managementOpen = false
                onAction(IssueDetailAction.ToggleLock)
            },
            onDismiss = { managementOpen = false }
        )
    }
    if (contentEditorOpen) {
        GithubConversationContentEditor(
            sheetTitle = stringResource(R.string.github_edit_issue_content),
            sheetSubtitle = stringResource(R.string.github_edit_issue_content_subtitle),
            title = editTitle,
            body = editBody,
            titleLabel = stringResource(R.string.github_issue_title),
            bodyLabel = stringResource(R.string.github_issue_body),
            validationMessage = stringResource(R.string.github_issue_content_validation_error),
            saveErrorMessage = stringResource(R.string.github_issue_content_update_error),
            maxTitleLength = takagi.ru.monica.github.domain.GithubIssueDraft.MAX_TITLE_LENGTH,
            maxBodyLength = takagi.ru.monica.github.domain.GithubIssueDraft.MAX_BODY_LENGTH,
            isSaving = state.isUpdatingContent,
            validationError = state.contentValidationError,
            saveError = state.contentUpdateError,
            onTitleChange = { if (it.length <= takagi.ru.monica.github.domain.GithubIssueDraft.MAX_TITLE_LENGTH) editTitle = it },
            onBodyChange = { if (it.length <= takagi.ru.monica.github.domain.GithubIssueDraft.MAX_BODY_LENGTH) editBody = it },
            onSave = {
                contentSaveRequested = true
                onAction(IssueDetailAction.UpdateContent(editTitle, editBody))
            },
            onDismiss = { if (!state.isUpdatingContent) contentEditorOpen = false }
        )
    }
}

@Composable
private fun IssueManagementSheet(
    issue: GithubIssue,
    isBusy: Boolean,
    canEditContent: Boolean,
    canTriage: Boolean,
    canChangeState: Boolean,
    canLock: Boolean,
    onEditContent: () -> Unit,
    onEditLabels: () -> Unit,
    onEditAssignees: () -> Unit,
    onEditMilestone: () -> Unit,
    onToggleState: () -> Unit,
    onToggleLock: () -> Unit,
    onDismiss: () -> Unit
) {
    val confirmState = githubConfirmedAction(
        title = stringResource(if (issue.state == GithubIssueState.OPEN) R.string.github_close_issue else R.string.github_reopen_issue),
        message = stringResource(R.string.github_confirm_state_message),
        subject = "#${issue.number} ${issue.title}",
        enabled = canChangeState && !isBusy,
        onConfirm = onToggleState
    )
    val confirmLock = githubConfirmedAction(
        title = stringResource(if (issue.isLocked) R.string.github_confirm_unlock_title else R.string.github_confirm_lock_title),
        message = stringResource(R.string.github_confirm_lock_message),
        subject = "#${issue.number} ${issue.title}",
        enabled = canLock && !isBusy,
        onConfirm = onToggleLock
    )

    GithubModalBottomSheet(onDismissRequest = onDismiss) {
        GithubSheetHeader(
            title = stringResource(R.string.github_manage_issue),
            subtitle = stringResource(R.string.github_issue_number, issue.number),
            modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp)
        )
        Column(modifier = Modifier.fillMaxWidth().verticalScroll(rememberScrollState()).padding(horizontal = 20.dp, vertical = 8.dp)) {
            IssueManagementButton(
                Icons.Default.Edit,
                stringResource(R.string.github_edit_issue_content),
                canEditContent,
                onEditContent
            )
            IssueManagementButton(
                Icons.AutoMirrored.Filled.Label,
                stringResource(R.string.github_edit_labels),
                canTriage,
                onEditLabels
            )
            IssueManagementButton(
                Icons.Default.Group,
                stringResource(R.string.github_edit_assignees),
                canTriage,
                onEditAssignees
            )
            IssueManagementButton(
                Icons.Default.Flag,
                stringResource(R.string.github_edit_milestone),
                canTriage,
                onEditMilestone
            )
            IssueManagementButton(
                if (issue.state == GithubIssueState.OPEN) Icons.Default.CheckCircle else Icons.Default.RadioButtonChecked,
                stringResource(
                    if (issue.state == GithubIssueState.OPEN) R.string.github_close_issue
                    else R.string.github_reopen_issue
                ),
                canChangeState,
                confirmState
            )
            IssueManagementButton(
                if (issue.isLocked) Icons.Default.LockOpen else Icons.Default.Lock,
                stringResource(
                    if (issue.isLocked) R.string.github_unlock_issue else R.string.github_lock_issue
                ),
                canLock,
                confirmLock
            )
            if (!canTriage) {
                Text(
                    text = stringResource(R.string.github_write_access_required),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 10.dp)
                )
            }
            Spacer(Modifier.size(12.dp))
        }
    }
}

@Composable
private fun IssueManagementButton(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    enabled: Boolean,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        enabled = enabled,
        modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp).padding(top = 6.dp),
        shape = GithubExpressiveShapes.compact,
        color = MaterialTheme.colorScheme.surfaceContainerLow
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(icon, contentDescription = null, modifier = Modifier.size(20.dp))
            Text(label, modifier = Modifier.weight(1f).padding(start = 12.dp))
        }
    }
}

@Composable
private fun IssueRow(
    issue: GithubIssue,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth().githubCollectionSurface().heightIn(min = 56.dp)
            .clickable(role = Role.Button, onClick = onClick).githubCollectionPadding()
    ) {
        val material = LocalDesignStyle.current == DesignStyle.MATERIAL
        val statusAccent = if (issue.state == GithubIssueState.OPEN) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.tertiary
        val statusIcon = if (issue.state == GithubIssueState.OPEN) Icons.Default.RadioButtonChecked else Icons.Default.CheckCircle
        Row(verticalAlignment = Alignment.Top) {
            if (material) {
                GithubIconShapeContainer(
                    icon = statusIcon,
                    containerColor = statusAccent.copy(alpha = 0.16f),
                    contentColor = statusAccent,
                    size = 40.dp,
                    iconSize = 19.dp
                )
            } else {
                Icon(
                    imageVector = statusIcon,
                    contentDescription = null,
                    tint = statusAccent,
                    modifier = Modifier.padding(top = 1.dp).size(18.dp)
                )
            }
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = issue.title,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                GithubUserMetadataLine(
                    prefix = stringResource(R.string.github_issue_metadata_prefix, issue.number),
                    login = issue.author.login,
                    avatarUrl = issue.author.avatarUrl,
                    suffix = stringResource(
                        R.string.github_issue_metadata_suffix,
                        githubRelativeTime(issue.createdAt)
                    ),
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 5.dp)
                )
            }
            if (issue.comments > 0) {
                if (material) {
                    GithubMetaTag(
                        text = issue.comments.toString(),
                        icon = Icons.Default.ChatBubbleOutline,
                        modifier = Modifier.padding(start = 8.dp)
                    )
                } else {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            Icons.Default.ChatBubbleOutline,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp),
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(Modifier.width(4.dp))
                        Text(
                            issue.comments.toString(),
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
        if (issue.labels.isNotEmpty()) {
            GithubLabelRow(issue.labels, modifier = Modifier.padding(start = 32.dp, top = 10.dp))
        }
        GithubCollectionDivider(
            modifier = Modifier.padding(top = 10.dp, start = 32.dp)
        )
    }
}

@Composable
private fun IssueBody(
    issue: GithubIssue,
    fullName: String,
    managementError: Boolean,
    onOpenExternal: (String) -> Unit,
    showDescription: Boolean = true
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = GithubExpressiveShapes.prominent,
        color = MaterialTheme.colorScheme.surfaceContainerLow
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IssueStateBadge(issue.state)
                if (issue.isLocked) {
                    Spacer(Modifier.width(8.dp))
                    Surface(
                        shape = GithubExpressiveShapes.control,
                        color = MaterialTheme.colorScheme.errorContainer
                    ) {
                        Row(modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp)) {
                            Icon(
                                Icons.Default.Lock,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onErrorContainer,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(Modifier.width(5.dp))
                            Text(
                                stringResource(R.string.github_locked),
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onErrorContainer
                            )
                        }
                    }
                }
            }
            Text(
                text = issue.title,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(top = 14.dp)
            )
            GithubUserMetadataLine(
                prefix = stringResource(R.string.github_issue_metadata_prefix, issue.number),
                login = issue.author.login,
                avatarUrl = issue.author.avatarUrl,
                suffix = stringResource(
                    R.string.github_issue_metadata_suffix,
                    githubRelativeTime(issue.createdAt)
                ),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(top = 6.dp)
            )
            if (issue.labels.isNotEmpty()) {
                GithubLabelRow(issue.labels, modifier = Modifier.padding(top = 12.dp))
            }
            GithubUserGroup(
                title = stringResource(R.string.github_assignees),
                users = issue.assignees,
                modifier = Modifier.padding(top = 16.dp)
            )
            issue.milestone?.let { milestone ->
                GithubMetadataRow(
                    icon = Icons.Default.Flag,
                    title = stringResource(R.string.github_milestone),
                    value = milestone.title,
                    modifier = Modifier.padding(top = 12.dp)
                )
            }
            if (showDescription) {
                HorizontalDivider(modifier = Modifier.padding(vertical = 18.dp))
                IssueDescription(issue, fullName, onOpenExternal)
            }
            if (managementError) {
                Text(
                    stringResource(R.string.github_issue_management_error),
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.padding(top = 14.dp)
                )
            }
        }
    }
}

@Composable
private fun IssueDescription(issue: GithubIssue, fullName: String, onOpenExternal: (String) -> Unit) {
    if (issue.body.isNullOrBlank()) {
        Text(stringResource(R.string.github_issue_body_empty), color = MaterialTheme.colorScheme.onSurfaceVariant)
    } else {
        MarkdownPreviewText(
            markdown = issue.body,
            imageBitmaps = emptyMap(),
            onOpenExternalLink = { target ->
                onOpenExternal(GithubWebUrls.resolveMarkdownLink(fullName, "HEAD", "", target))
            },
            imageContext = MarkdownImageContext(fullName),
            maxElements = 300
        )
    }
}

@Composable
private fun IssueStateBadge(state: GithubIssueState) {
    val open = state == GithubIssueState.OPEN
    Surface(
        shape = GithubExpressiveShapes.control,
        color = if (open) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.tertiaryContainer
    ) {
        Text(
            text = stringResource(if (open) R.string.github_issue_open else R.string.github_issue_closed),
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.SemiBold,
            color = if (open) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onTertiaryContainer,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
        )
    }
}
