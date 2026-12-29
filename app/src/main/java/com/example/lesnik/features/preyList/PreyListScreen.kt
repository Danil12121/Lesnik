package com.example.lesnik.features.preyList

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.SwapVert
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.lesnik.R
import com.example.lesnik.data.UiState
import com.example.lesnik.features.common.AppFilterChip
import com.example.lesnik.features.common.AppHeader
import com.example.lesnik.features.common.AppSearchBar
import com.example.lesnik.features.common.EmptyBlock
import com.example.lesnik.features.common.ErrorBlock
import com.example.lesnik.features.common.LoadingBlock
import com.example.lesnik.ui.theme.LesnikBorder
import com.example.lesnik.ui.theme.LesnikGreen
import com.example.lesnik.ui.theme.LesnikTextPrimary
import com.example.lesnik.ui.theme.LesnikTextSecondary
import com.example.lesnik.ui.theme.MyBackground

@Composable
fun PreyListScreen(
    viewModel: PreyViewModel = viewModel(),
    onPreyClick: (PreyItem) -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()

    PreyListContent(
        uiState = uiState,
        onRetry = { viewModel.loadPreyList() },
        onPreyClick = onPreyClick
    )
}

@Composable
fun PreyListContent(
    uiState: UiState<List<PreyItem>>,
    onRetry: () -> Unit,
    onPreyClick: (PreyItem) -> Unit
) {
    var searchQuery by rememberSaveable { mutableStateOf("") }
    var selectedCategory by rememberSaveable { mutableStateOf(PreyCategory.ALL) }
    var sortOrder by rememberSaveable { mutableStateOf(PreySortOrder.ALPHABETICAL) }

    val categoryTitles = PreyCategory.entries.associateWith { stringResource(it.titleRes) }
    val successData = (uiState as? UiState.Success)?.data ?: emptyList()

    val filteredPrey = remember(successData, searchQuery, selectedCategory, sortOrder, categoryTitles) {
        val filtered = successData.filter { item ->
            val matchesCategory = selectedCategory == PreyCategory.ALL || item.category == selectedCategory
            val q = searchQuery.trim().lowercase()
            val categoryTitle = categoryTitles[item.category]?.lowercase().orEmpty()
            val matchesQuery = q.isEmpty() ||
                    item.name.lowercase().contains(q) ||
                    item.regionsSummary.lowercase().contains(q) ||
                    categoryTitle.contains(q)

            matchesCategory && matchesQuery
        }

        when (sortOrder) {
            PreySortOrder.ALPHABETICAL -> filtered.sortedBy { it.name }
            PreySortOrder.SEASON_OPEN_FIRST -> filtered.sortedWith(
                compareByDescending<PreyItem> { it.isSeasonOpen }.thenBy { it.name }
            )
        }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MyBackground),
        contentPadding = PaddingValues(
            top = dimensionResource(R.dimen.spacing_16),
            bottom = dimensionResource(R.dimen.spacing_20)
        ),
        verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.spacing_12))
    ) {
        item {
            AppHeader(
                title = stringResource(R.string.prey_header_title),
                subtitle = stringResource(R.string.prey_header_subtitle),
                modifier = Modifier.padding(horizontal = dimensionResource(R.dimen.spacing_16))
            )
        }

        item {
            AppSearchBar(
                query = searchQuery,
                onQueryChange = { searchQuery = it },
                placeholder = stringResource(R.string.search_prey_placeholder),
                modifier = Modifier.padding(
                    horizontal = dimensionResource(R.dimen.spacing_16),
                    vertical = dimensionResource(R.dimen.spacing_4)
                )
            )
        }

        item {
            LazyRow(
                contentPadding = PaddingValues(horizontal = dimensionResource(R.dimen.spacing_16)),
                horizontalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.spacing_8))
            ) {
                items(PreyCategory.entries) { category ->
                    AppFilterChip(
                        text = stringResource(category.titleRes),
                        selected = selectedCategory == category,
                        onClick = { selectedCategory = category }
                    )
                }
            }
        }

        when (uiState) {
            is UiState.Loading -> {
                item {
                    LoadingBlock(
                        message = stringResource(R.string.loading_data)
                    )
                }
            }

            is UiState.Error -> {
                item {
                    ErrorBlock(
                        message = stringResource(uiState.message),
                        onRetry = onRetry
                    )
                }
            }

            is UiState.Empty -> {
                item {
                    EmptyBlock(
                        title = stringResource(R.string.no_prey_found),
                        message = stringResource(R.string.empty_data_message),
                        actionLabel = stringResource(R.string.retry_button),
                        onAction = onRetry
                    )
                }
            }

            is UiState.Success -> {
                item {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(
                                horizontal = dimensionResource(R.dimen.spacing_16),
                                vertical = dimensionResource(R.dimen.spacing_2)
                            ),
                        verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.spacing_10))
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = stringResource(R.string.popular_prey),
                                fontSize = dimensionResource(R.dimen.font_size_15).value.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = LesnikTextPrimary
                            )
                            Text(
                                text = pluralStringResource(
                                    R.plurals.prey_count,
                                    filteredPrey.size,
                                    filteredPrey.size
                                ),
                                fontSize = dimensionResource(R.dimen.font_size_13).value.sp,
                                color = LesnikTextSecondary
                            )
                        }
                        Surface(
                            shape = RoundedCornerShape(dimensionResource(R.dimen.corner_radius_sort)),
                            color = MyBackground,
                            border = BorderStroke(dimensionResource(R.dimen.border_width), LesnikBorder),
                            modifier = Modifier.clickable {
                                sortOrder = when (sortOrder) {
                                    PreySortOrder.ALPHABETICAL -> PreySortOrder.SEASON_OPEN_FIRST
                                    PreySortOrder.SEASON_OPEN_FIRST -> PreySortOrder.ALPHABETICAL
                                }
                            }
                        ) {
                            Row(
                                modifier = Modifier.padding(
                                    horizontal = dimensionResource(R.dimen.spacing_14),
                                    vertical = dimensionResource(R.dimen.spacing_10)
                                ),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.spacing_8))
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.SwapVert,
                                    contentDescription = stringResource(R.string.sort_desc),
                                    tint = LesnikTextPrimary,
                                    modifier = Modifier.size(dimensionResource(R.dimen.icon_size_sort))
                                )
                                Text(
                                    text = stringResource(sortOrder.titleRes),
                                    fontSize = dimensionResource(R.dimen.font_size_14).value.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = LesnikTextPrimary
                                )
                            }
                        }
                    }
                }

                if (filteredPrey.isEmpty()) {
                    item {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(
                                    vertical = dimensionResource(R.dimen.spacing_32),
                                    horizontal = dimensionResource(R.dimen.spacing_16)
                                ),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = stringResource(R.string.no_prey_found),
                                fontSize = dimensionResource(R.dimen.font_size_16).value.sp,
                                fontWeight = FontWeight.Medium,
                                color = LesnikTextPrimary
                            )
                            TextButton(
                                onClick = {
                                    searchQuery = ""
                                    selectedCategory = PreyCategory.ALL
                                }
                            ) {
                                Text(stringResource(R.string.reset_filters), color = LesnikGreen)
                            }
                        }
                    }
                } else {
                    itemsIndexed(
                        items = filteredPrey,
                        key = { _, item -> item.id }
                    ) { index, prey ->
                        PreyCard(
                            prey = prey,
                            useDarkBadge = index % 2 == 0,
                            onClick = { onPreyClick(prey) },
                            modifier = Modifier.padding(horizontal = dimensionResource(R.dimen.spacing_16))
                        )
                    }
                }
            }
        }
    }
}
