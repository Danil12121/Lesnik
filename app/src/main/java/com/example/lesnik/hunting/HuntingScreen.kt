package com.example.lesnik.hunting

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.lesnik.R
import com.example.lesnik.features.MockData
import com.example.lesnik.features.common.AppBackButton
import kotlinx.coroutines.CancellationException

@Composable
fun HuntingScreen(
    regionId: Int? = null,
    regionName: String? = null,
    onExit: () -> Unit,
    onPreyClick: (Int) -> Unit = {}
) {
    val context = LocalContext.current.applicationContext
    var selectedId by rememberSaveable { mutableIntStateOf(2) }
    var detail by rememberSaveable { mutableStateOf<Int?>(null) }
    var attempt by remember { mutableIntStateOf(0) }
    val requestedId = detail
    var state by remember(requestedId, attempt) { mutableStateOf<UiState>(UiState.Loading) }

    val currentRegionName = regionName
        ?: MockData.regions.find { it.id == regionId }?.name
        ?: stringResource(R.string.hunting_region_name)

    LaunchedEffect(requestedId, attempt) {
        state = try {
            val data = DataRepository.loadAreas(context, requestedId)
            if (data.isEmpty()) UiState.Empty else UiState.Success(data)
        } catch (e: CancellationException) {
            throw e
        } catch (_: Exception) {
            UiState.Error
        }
    }

    val back: () -> Unit = { if (detail == null) onExit() else detail = null }
    BackHandler(onBack = back)
    val green = colorResource(R.color.forest)
    MaterialTheme(colorScheme = lightColorScheme(
        primary = green, background = colorResource(R.color.background),
        surface = colorResource(R.color.card),
        onBackground = colorResource(R.color.text_main),
        onSurface = colorResource(R.color.text_main),
        outline = colorResource(R.color.border)
    )) {
        Surface(Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
            Column(Modifier.fillMaxSize().safeDrawingPadding()) {
                if (requestedId == null || state !is UiState.Success) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 4.dp, vertical = 2.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        AppBackButton(onClick = back)
                    }
                }
                Box(Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                    when (val result = state) {
                        UiState.Loading -> Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            CircularProgressIndicator()
                            Text(stringResource(R.string.loading), Modifier.padding(12.dp))
                        }
                        UiState.Error, UiState.Empty -> Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(stringResource(if (result == UiState.Empty) R.string.empty else R.string.error))
                            Button(onClick = { attempt++ }) { Text(stringResource(R.string.retry)) }
                        }
                        is UiState.Success -> if (requestedId == null) {
                            MapScreen(
                                areas = result.areas,
                                selectedId = selectedId,
                                onSelect = { selectedId = it },
                                onOpen = { detail = it },
                                regionName = currentRegionName
                            )
                        } else {
                            DetailScreen(
                                area = result.areas.first(),
                                onBack = back,
                                onPreyClick = onPreyClick
                            )
                        }
                    }
                }
            }
        }
    }
}
