package com.example.lesnik.features.profile

import android.content.Intent
import android.provider.Settings
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lesnik.R
import com.example.lesnik.features.AccountButton
import com.example.lesnik.features.AccountLoading
import com.example.lesnik.features.AccountMockData
import com.example.lesnik.features.AccountShape
import com.example.lesnik.features.AccountSheet
import com.example.lesnik.features.Ink
import com.example.lesnik.features.Inter
import com.example.lesnik.features.Leaf
import com.example.lesnik.features.MaterialType
import com.example.lesnik.features.MutedInk
import com.example.lesnik.features.Paper
import com.example.lesnik.features.Pine
import com.example.lesnik.features.ProfileBorder
import com.example.lesnik.features.ProfileData
import com.example.lesnik.features.ProfileMaterial
import com.example.lesnik.features.ProfileUser
import com.example.lesnik.features.PtSerif

@Composable
fun ProfileScreen(
    name: String?,
    isActive: Boolean,
    onOpenLogin: (Boolean) -> Unit,
    onOpenSavedBooks: () -> Unit,
    onLogout: () -> Unit
) {
    var showFavorites by rememberSaveable { mutableStateOf(false) }
    var showGuestPrompt by rememberSaveable { mutableStateOf(false) }
    var showLogout by rememberSaveable { mutableStateOf(false) }
    var showSettings by rememberSaveable { mutableStateOf(false) }
    var selectedMaterial by rememberSaveable(name) { mutableStateOf<Int?>(null) }
    var loadedProfile by remember(name) { mutableStateOf<ProfileData?>(null) }
    LaunchedEffect(name, isActive) {
        if (isActive && loadedProfile == null) {
            loadedProfile = AccountMockData.loadProfile(name)
        }
    }

    val profile = loadedProfile
    if (profile == null) {
        AccountLoading()
        return
    }

    val user = profile.user
    val context = LocalContext.current

    Column(Modifier.fillMaxSize().background(Paper)) {
        Column(Modifier.padding(horizontal = 20.dp).padding(top = 16.dp)) {
            Text(stringResource(R.string.brand_name), color = Pine, fontSize = 11.sp, lineHeight = 14.sp,
                fontWeight = FontWeight.Bold, letterSpacing = 2.4.sp)
            Spacer(Modifier.height(11.dp))
            Text(stringResource(R.string.profile_title), modifier = Modifier.semantics { heading() }, color = Pine, fontFamily = PtSerif,
                fontSize = 30.sp, lineHeight = 38.sp, letterSpacing = 0.sp)
            Spacer(Modifier.height(8.dp))
            Text(stringResource(R.string.profile_subtitle), color = MutedInk, fontFamily = Inter,
                fontSize = 14.sp, lineHeight = 20.sp, letterSpacing = 0.sp)
            Spacer(Modifier.height(25.dp))

            if (user != null) {
                ProfileCard(user)
            } else {
                Column(
                    modifier = Modifier.fillMaxWidth().background(Leaf, AccountShape)
                        .border(1.dp, ProfileBorder, AccountShape).padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(stringResource(R.string.profile_guest_title), color = Ink, fontFamily = PtSerif,
                        fontSize = 17.sp, lineHeight = 24.sp)
                    Text(stringResource(R.string.profile_guest_message), color = MutedInk, fontFamily = Inter,
                        fontSize = 12.sp, lineHeight = 18.sp)
                    AccountButton(stringResource(R.string.login_action), onClick = { showGuestPrompt = true },
                        primary = true, compact = true)
                }
            }
        }

        if (user != null) {
            Column(
                modifier = Modifier.weight(1f).verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp).padding(top = 24.dp, bottom = 20.dp)
            ) {
                Row(
                    modifier = Modifier.horizontalScroll(rememberScrollState()).selectableGroup(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    ProfileFilter(stringResource(R.string.profile_recent), selected = !showFavorites) { showFavorites = false }
                    ProfileFilter(stringResource(R.string.profile_favorite_grounds), selected = showFavorites) { showFavorites = true }
                    ProfileFilter(stringResource(R.string.profile_saved_books), selected = false, onClick = onOpenSavedBooks)
                }

                val materials = if (showFavorites) {
                    profile.materials.filter { it.type == MaterialType.GROUND }
                } else profile.materials
                Spacer(Modifier.height(24.dp))
                Row(
                    modifier = Modifier.fillMaxWidth().heightIn(min = 24.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(stringResource(if (showFavorites) R.string.profile_favorite_grounds else R.string.profile_recently_viewed),
                        modifier = Modifier.weight(1f).semantics { heading() }, color = Ink, fontSize = 15.sp,
                        fontWeight = FontWeight.SemiBold, letterSpacing = 0.sp)
                    Text(pluralStringResource(R.plurals.profile_material_count, materials.size, materials.size),
                        color = MutedInk, fontFamily = Inter, fontSize = 12.sp,
                        lineHeight = 18.sp, letterSpacing = 0.sp)
                }
                materials.forEach { material ->
                    Spacer(Modifier.height(12.dp))
                    MaterialCard(material) { selectedMaterial = profile.materials.indexOf(material) }
                }
                Spacer(Modifier.height(38.dp))
                AccountButton(stringResource(R.string.profile_settings), onClick = { showSettings = true }, compact = true)
                Spacer(Modifier.height(8.dp))
                AccountButton(stringResource(R.string.profile_logout), onClick = { showLogout = true }, compact = true)
            }
        }
    }

    if (user == null && showGuestPrompt) {
        AccountSheet(stringResource(R.string.profile_guest_prompt), onDismiss = { showGuestPrompt = false }) {
            Spacer(Modifier.height(12.dp))
            Text(stringResource(R.string.profile_guest_message), fontFamily = Inter, fontSize = 16.sp,
                lineHeight = 20.sp, letterSpacing = 0.sp)
            Spacer(Modifier.height(12.dp))
            AccountButton(stringResource(R.string.login_action), onClick = {
                showGuestPrompt = false
                onOpenLogin(false)
            }, primary = true)
            Spacer(Modifier.height(12.dp))
            AccountButton(stringResource(R.string.register_action), onClick = {
                showGuestPrompt = false
                onOpenLogin(true)
            }, compact = true)
        }
    }
    if (user != null && showLogout) {
        AccountSheet(stringResource(R.string.profile_logout_confirmation), onDismiss = { showLogout = false }) {
            Spacer(Modifier.height(12.dp))
            AccountButton(stringResource(R.string.profile_logout_action), onClick = {
                showLogout = false
                onLogout()
            }, primary = true)
            Spacer(Modifier.height(12.dp))
            AccountButton(stringResource(R.string.action_cancel), onClick = { showLogout = false }, compact = true)
        }
    }
    if (user != null && showSettings) {
        AccountSheet(stringResource(R.string.profile_settings), onDismiss = { showSettings = false }) {
            Spacer(Modifier.height(12.dp))
            Text(user.name, fontFamily = Inter, fontSize = 16.sp)
            Spacer(Modifier.height(12.dp))
            AccountButton(stringResource(R.string.profile_notifications), onClick = {
                context.startActivity(Intent(Settings.ACTION_APP_NOTIFICATION_SETTINGS)
                    .putExtra(Settings.EXTRA_APP_PACKAGE, context.packageName))
            })
        }
    }
    val material = selectedMaterial?.let { profile.materials.getOrNull(it) }
    if (material != null) {
        AccountSheet(material.title, onDismiss = { selectedMaterial = null }) {
            Spacer(Modifier.height(12.dp))
            Text(material.summary, fontFamily = Inter, fontSize = 16.sp, lineHeight = 24.sp)
        }
    }
}

@Composable
private fun ProfileCard(user: ProfileUser) {
    Column(
        modifier = Modifier.fillMaxWidth().heightIn(min = 136.dp)
            .background(Leaf, AccountShape).border(1.dp, ProfileBorder, AccountShape).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(52.dp).background(Pine, CircleShape), contentAlignment = Alignment.Center) {
                val initials = user.name.split(' ').filter { it.isNotBlank() }.take(2)
                    .joinToString("") { it.first().uppercase() }
                Text(initials, color = Leaf, fontSize = 20.sp, fontWeight = FontWeight.Medium, letterSpacing = 0.sp)
            }
            Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
                Text(user.name, color = Ink, fontFamily = PtSerif, fontSize = 17.sp, lineHeight = 24.sp,
                    letterSpacing = 0.sp)
                Text(stringResource(R.string.profile_home_region, user.homeRegion), color = MutedInk, fontFamily = Inter,
                    fontSize = 12.sp, lineHeight = 18.sp, letterSpacing = 0.sp)
            }
        }
        if (user.hasActivePermit) {
            Row(
                modifier = Modifier.fillMaxWidth().heightIn(min = 32.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(stringResource(R.string.profile_permit_checkmark), color = Pine, fontFamily = Inter,
                    fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                Text(stringResource(R.string.profile_permit_active), color = Pine, fontSize = 11.5.sp, lineHeight = 16.sp,
                    fontWeight = FontWeight.Medium, letterSpacing = 0.sp)
            }
        }
    }
}

@Composable
private fun ProfileFilter(label: String, selected: Boolean, onClick: () -> Unit) {
    Box(
        modifier = Modifier.heightIn(min = 32.dp).clip(CircleShape)
            .background(if (selected) Pine else Paper)
            .border(1.dp, if (selected) Pine else ProfileBorder, CircleShape)
            .selectable(selected = selected, role = Role.Tab, onClick = onClick)
            .padding(horizontal = 10.dp, vertical = 4.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(label, color = if (selected) Leaf else Pine, fontSize = 12.sp, lineHeight = 16.sp,
            fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Medium, letterSpacing = 0.sp)
    }
}

@Composable
private fun MaterialCard(material: ProfileMaterial, onClick: () -> Unit) {
    val isGround = material.type == MaterialType.GROUND
    val typeBackground = if (isGround) Pine else colorResource(R.color.lesnik_wood)
    Box(
        modifier = Modifier.fillMaxWidth().heightIn(min = 116.dp).clip(AccountShape)
            .background(Leaf).border(1.dp, ProfileBorder, AccountShape).clickable(onClick = onClick)
    ) {
        Box(Modifier.matchParentSize()) {
            Spacer(Modifier.width(72.dp).fillMaxHeight().background(typeBackground))
        }
        Row(
            modifier = Modifier.fillMaxWidth().heightIn(min = 116.dp).padding(end = 38.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(Modifier.width(72.dp), contentAlignment = Alignment.Center) {
                Text(stringResource(material.type.label), color = if (isGround) Leaf else Ink, fontSize = 10.sp, lineHeight = 14.sp,
                    fontWeight = FontWeight.Medium, letterSpacing = 1.1.sp)
            }
            Column(Modifier.padding(start = 13.dp, top = 12.dp, bottom = 12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(material.title, color = Ink, fontSize = 15.sp, lineHeight = 20.sp,
                    fontWeight = FontWeight.Bold, letterSpacing = (-0.2).sp)
                Text(material.summary, color = Ink, fontSize = 11.5.sp, lineHeight = 16.sp, letterSpacing = 0.sp)
            }
        }
        Image(painterResource(R.drawable.profile_bookmark), contentDescription = stringResource(R.string.material_saved),
            modifier = Modifier.align(Alignment.TopEnd).padding(top = 9.dp, end = 6.dp).size(28.dp, 32.dp))
    }
}
