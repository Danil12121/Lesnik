package com.example.lesnik.features.common

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ErrorOutline
import androidx.compose.material.icons.outlined.Inbox
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lesnik.R
import com.example.lesnik.data.UiState
import com.example.lesnik.ui.theme.LesnikBorder
import com.example.lesnik.ui.theme.LesnikCardBg
import com.example.lesnik.ui.theme.LesnikGreen
import com.example.lesnik.ui.theme.LesnikTextPrimary
import com.example.lesnik.ui.theme.LesnikTextSecondary
import com.example.lesnik.ui.theme.LesnikUnselected

@Composable
fun LoadingBlock(
    modifier: Modifier = Modifier,
    message: String = stringResource(R.string.loading_data)
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(dimensionResource(R.dimen.spacing_32)),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        CircularProgressIndicator(
            color = LesnikGreen,
            strokeWidth = 3.dp
        )
        Spacer(modifier = Modifier.height(dimensionResource(R.dimen.spacing_16)))
        Text(
            text = message,
            fontSize = dimensionResource(R.dimen.font_size_14).value.sp,
            color = LesnikTextSecondary
        )
    }
}

@Composable
fun ErrorBlock(
    modifier: Modifier = Modifier,
    message: String = stringResource(R.string.error_loading_message),
    onRetry: () -> Unit
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .padding(dimensionResource(R.dimen.spacing_16)),
        shape = RoundedCornerShape(dimensionResource(R.dimen.corner_radius_card)),
        color = LesnikCardBg,
        border = BorderStroke(dimensionResource(R.dimen.border_width), LesnikBorder)
    ) {
        Column(
            modifier = Modifier.padding(dimensionResource(R.dimen.spacing_20)),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.spacing_12))
        ) {
            Icon(
                imageVector = Icons.Outlined.ErrorOutline,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.error,
                modifier = Modifier.size(44.dp)
            )
            Text(
                text = stringResource(R.string.error_loading_title),
                fontSize = dimensionResource(R.dimen.font_size_18).value.sp,
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Medium,
                color = LesnikTextPrimary
            )
            Text(
                text = message,
                fontSize = dimensionResource(R.dimen.font_size_14).value.sp,
                color = LesnikTextSecondary,
                textAlign = TextAlign.Center
            )
            Button(
                onClick = onRetry,
                colors = ButtonDefaults.buttonColors(containerColor = LesnikGreen),
                shape = RoundedCornerShape(dimensionResource(R.dimen.corner_radius_sort))
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = stringResource(R.string.retry_button),
                        color = colorResource(R.color.white)
                    )
                }
            }
        }
    }
}

@Composable
fun EmptyBlock(
    modifier: Modifier = Modifier,
    title: String = stringResource(R.string.empty_data_title),
    message: String = stringResource(R.string.empty_data_message),
    actionLabel: String? = null,
    onAction: (() -> Unit)? = null
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .padding(dimensionResource(R.dimen.spacing_16)),
        shape = RoundedCornerShape(dimensionResource(R.dimen.corner_radius_card)),
        color = LesnikCardBg,
        border = BorderStroke(dimensionResource(R.dimen.border_width), LesnikBorder)
    ) {
        Column(
            modifier = Modifier.padding(dimensionResource(R.dimen.spacing_24)),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.spacing_10))
        ) {
            Icon(
                imageVector = Icons.Outlined.Inbox,
                contentDescription = null,
                tint = LesnikUnselected,
                modifier = Modifier.size(44.dp)
            )
            Text(
                text = title,
                fontSize = dimensionResource(R.dimen.font_size_18).value.sp,
                fontFamily = FontFamily.Serif,
                fontWeight = FontWeight.Medium,
                color = LesnikTextPrimary,
                textAlign = TextAlign.Center
            )
            Text(
                text = message,
                fontSize = dimensionResource(R.dimen.font_size_14).value.sp,
                color = LesnikTextSecondary,
                textAlign = TextAlign.Center
            )
            if (actionLabel != null && onAction != null) {
                Spacer(modifier = Modifier.height(dimensionResource(R.dimen.spacing_4)))
                TextButton(onClick = onAction) {
                    Text(
                        text = actionLabel,
                        color = LesnikGreen,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }
    }
}

@Composable
fun <T> StateContainer(
    state: UiState<T>,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier,
    emptyTitle: String = stringResource(R.string.empty_data_title),
    emptyMessage: String = stringResource(R.string.empty_data_message),
    emptyActionLabel: String? = null,
    onEmptyAction: (() -> Unit)? = null,
    content: @Composable (T) -> Unit
) {
    when (state) {
        is UiState.Loading -> LoadingBlock(modifier = modifier)
        is UiState.Error -> ErrorBlock(
            message = stringResource(state.message),
            onRetry = onRetry,
            modifier = modifier
        )
        is UiState.Empty -> EmptyBlock(
            title = emptyTitle,
            message = emptyMessage,
            actionLabel = emptyActionLabel,
            onAction = onEmptyAction,
            modifier = modifier
        )
        is UiState.Success -> content(state.data)
    }
}
