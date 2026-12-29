package com.example.lesnik.features.regionsList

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
fun RegionsListScreen(
    viewModel: RegionsViewModel = viewModel(),
    onRegionClick: (RegionItem) -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()

    RegionsListContent(
        uiState = uiState,
        onRetry = { viewModel.loadRegions() },
        onRegionClick = onRegionClick
    )
}

@Composable
fun RegionsListContent(
    uiState: UiState<List<RegionItem>>,
    onRetry: () -> Unit,
    onRegionClick: (RegionItem) -> Unit
) {
    var searchQuery by rememberSaveable { mutableStateOf("") }
    var selectedFilter by rememberSaveable { mutableStateOf(RegionFilter.ALL) }
    var sortOrder by rememberSaveable { mutableStateOf(RegionSortOrder.ALPHABETICAL) }

    val successData = (uiState as? UiState.Success)?.data ?: emptyList()

    val filteredRegions = remember(successData, searchQuery, selectedFilter, sortOrder) {
        val filtered = successData.filter { region ->
            val matchesFilter = when (selectedFilter) {
                RegionFilter.ALL -> true
                RegionFilter.NEARBY -> region.isNearby
                RegionFilter.SEASON_OPEN -> region.isSeasonOpen
                RegionFilter.PUBLIC -> region.hasPublicGrounds
            }
            val q = searchQuery.trim().lowercase()
            val matchesQuery = q.isEmpty() ||
                    region.name.lowercase().contains(q) ||
                    region.federalDistrict.lowercase().contains(q) ||
                    region.code.contains(q) ||
                    region.preySummary.lowercase().contains(q)

            matchesFilter && matchesQuery
        }

        when (sortOrder) {
            RegionSortOrder.ALPHABETICAL -> filtered.sortedBy { it.name }
            RegionSortOrder.SEASON_OPEN_FIRST -> filtered.sortedWith(
                compareByDescending<RegionItem> { it.isSeasonOpen }.thenBy { it.name }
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
                title = stringResource(R.string.regions_header_title),
                subtitle = stringResource(R.string.regions_header_subtitle),
                modifier = Modifier.padding(horizontal = dimensionResource(R.dimen.spacing_16))
            )
        }

        item {
            AppSearchBar(
                query = searchQuery,
                onQueryChange = { searchQuery = it },
                placeholder = stringResource(R.string.search_regions_placeholder),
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
                items(RegionFilter.entries) { filter ->
                    AppFilterChip(
                        text = stringResource(filter.titleRes),
                        selected = selectedFilter == filter,
                        onClick = { selectedFilter = filter }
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
                        title = stringResource(R.string.no_regions_found),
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
                                text = stringResource(R.string.available_regions),
                                fontSize = dimensionResource(R.dimen.font_size_15).value.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = LesnikTextPrimary
                            )
                            Text(
                                text = pluralStringResource(
                                    R.plurals.regions_count,
                                    filteredRegions.size,
                                    filteredRegions.size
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
                                    RegionSortOrder.ALPHABETICAL -> RegionSortOrder.SEASON_OPEN_FIRST
                                    RegionSortOrder.SEASON_OPEN_FIRST -> RegionSortOrder.ALPHABETICAL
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

                if (filteredRegions.isEmpty()) {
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
                                text = stringResource(R.string.no_regions_found),
                                fontSize = dimensionResource(R.dimen.font_size_16).value.sp,
                                fontWeight = FontWeight.Medium,
                                color = LesnikTextPrimary
                            )
                            TextButton(
                                onClick = {
                                    searchQuery = ""
                                    selectedFilter = RegionFilter.ALL
                                }
                            ) {
                                Text(stringResource(R.string.reset_filters), color = LesnikGreen)
                            }
                        }
                    }
                } else {
                    itemsIndexed(
                        items = filteredRegions,
                        key = { _, item -> item.id }
                    ) { index, region ->
                        RegionCard(
                            region = region,
                            useDarkBadge = index % 2 == 0,
                            onClick = { onRegionClick(region) },
                            modifier = Modifier.padding(horizontal = dimensionResource(R.dimen.spacing_16))
                        )
                    }
                }
            }
        }
    }
}
