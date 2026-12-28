package com.example.lesnik.features.common

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.sp
import com.example.lesnik.R
import com.example.lesnik.ui.theme.LesnikBorder
import com.example.lesnik.ui.theme.LesnikCardBg
import com.example.lesnik.ui.theme.LesnikGreen
import com.example.lesnik.ui.theme.LesnikTextPrimary
import com.example.lesnik.ui.theme.LesnikTextSecondary

@Composable
fun AppSearchBar(
    query: String,
    onQueryChange: (String) -> Unit,
    placeholder: String,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = query,
        onValueChange = onQueryChange,
        modifier = modifier.fillMaxWidth(),
        placeholder = {
            Text(
                text = placeholder,
                fontSize = dimensionResource(R.dimen.font_size_14).value.sp,
                color = LesnikTextSecondary
            )
        },
        leadingIcon = {
            Icon(
                imageVector = Icons.Outlined.Search,
                contentDescription = null,
                tint = LesnikTextSecondary
            )
        },
        trailingIcon = {
            if (query.isNotEmpty()) {
                IconButton(onClick = { onQueryChange("") }) {
                    Icon(
                        imageVector = Icons.Outlined.Close,
                        contentDescription = stringResource(R.string.clear_search_desc),
                        tint = LesnikTextSecondary
                    )
                }
            }
        },
        singleLine = true,
        shape = RoundedCornerShape(dimensionResource(R.dimen.corner_radius_search)),
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = LesnikCardBg,
            unfocusedContainerColor = LesnikCardBg,
            focusedBorderColor = LesnikGreen,
            unfocusedBorderColor = LesnikBorder,
            focusedTextColor = LesnikTextPrimary,
            unfocusedTextColor = LesnikTextPrimary,
            cursorColor = LesnikGreen
        )
    )
}
