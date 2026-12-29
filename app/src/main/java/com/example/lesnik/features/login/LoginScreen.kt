package com.example.lesnik.features.login

import android.util.Patterns
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.error
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lesnik.R
import com.example.lesnik.features.common.AppBackButton
import com.example.lesnik.features.AccountButton
import com.example.lesnik.features.AccountLoading
import com.example.lesnik.features.AccountMockData
import com.example.lesnik.features.AccountShape
import com.example.lesnik.features.Fiber
import com.example.lesnik.features.Ink
import com.example.lesnik.features.Inter
import com.example.lesnik.features.Leaf
import com.example.lesnik.features.LoginFieldData
import com.example.lesnik.features.LoginScreenData
import com.example.lesnik.features.MutedInk
import com.example.lesnik.features.Paper
import com.example.lesnik.features.Pine

private val InputError: Color
    @Composable get() = colorResource(R.color.lesnik_input_error)

@Composable
fun LoginScreen(
    onLogin: (String?) -> Unit,
    onContinueAsGuest: () -> Unit,
    startWithRegistration: Boolean = false,
    onBackClick: (() -> Unit)? = null
) {
    val focusManager = LocalFocusManager.current
    var registering by rememberSaveable { mutableStateOf(startWithRegistration) }
    var name by rememberSaveable { mutableStateOf("") }
    var email by rememberSaveable { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var submitted by rememberSaveable { mutableStateOf(false) }
    val loadedData by produceState<LoginScreenData?>(initialValue = null) {
        value = AccountMockData.loadLogin()
    }
    val data = loadedData
    if (data == null) {
        AccountLoading()
        return
    }

    val form = if (registering) data.registration else data.signIn
    val passwordLengthHint = stringResource(R.string.account_password_min_length, data.registrationPasswordLength)
    val nameError = if (registering && name.isBlank()) stringResource(R.string.account_name_required) else null
    val emailError = if (!Patterns.EMAIL_ADDRESS.matcher(email.trim()).matches()) {
        stringResource(R.string.account_email_invalid)
    } else null
    val passwordError = when {
        password.isBlank() -> stringResource(R.string.account_password_required)
        registering && password.length < data.registrationPasswordLength -> passwordLengthHint
        else -> null
    }

    fun showRegistration(show: Boolean) {
        focusManager.clearFocus()
        registering = show
        password = ""
        submitted = false
    }

    fun submit() {
        submitted = true
        if (nameError == null && emailError == null && passwordError == null) {
            focusManager.clearFocus()
            onLogin(name.trim().takeIf { registering })
        }
    }

    BackHandler(enabled = registering || onBackClick != null) {
        if (registering && !startWithRegistration) {
            showRegistration(false)
        } else {
            onBackClick?.invoke()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Paper)
            .statusBarsPadding()
            .navigationBarsPadding()
            .imePadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp)
            .padding(top = 16.dp, bottom = 24.dp)
    ) {
        if (registering || onBackClick != null) {
            AppBackButton(
                onClick = {
                    if (registering && !startWithRegistration) {
                        showRegistration(false)
                    } else if (onBackClick != null) {
                        onBackClick()
                    } else {
                        showRegistration(false)
                    }
                },
                modifier = Modifier.padding(bottom = 8.dp)
            )
        }

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
            Image(painterResource(R.drawable.lesnik_mark), contentDescription = null, modifier = Modifier.size(48.dp))
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(stringResource(R.string.brand_name), color = Ink, fontFamily = Inter, fontSize = 21.sp, lineHeight = 26.sp,
                    fontWeight = FontWeight.Bold, letterSpacing = 1.8.sp)
                Text(stringResource(R.string.brand_subtitle), color = colorResource(R.color.lesnik_brand_subtitle),
                    fontFamily = Inter, fontSize = 10.sp,
                    lineHeight = 14.sp, fontWeight = FontWeight.Medium, letterSpacing = 1.2.sp)
            }
        }
        Spacer(Modifier.height(40.dp))
        Text(
            text = stringResource(form.title),
            modifier = Modifier.semantics { heading() },
            color = Ink,
            fontFamily = Inter,
            fontSize = 32.sp,
            lineHeight = 38.sp,
            fontWeight = FontWeight.SemiBold,
            letterSpacing = (-0.8).sp
        )
        Spacer(Modifier.height(12.dp))
        Text(
            text = stringResource(form.description),
            color = MutedInk,
            fontFamily = Inter,
            fontSize = 16.sp,
            lineHeight = 24.sp,
            letterSpacing = 0.sp
        )
        Spacer(Modifier.height(28.dp))

        if (registering) {
            LoginField(data.nameField, name, { name = it }, nameError.takeIf { submitted })
            Spacer(Modifier.height(16.dp))
        }
        LoginField(data.emailField, email, { email = it },
            emailError.takeIf { submitted }, KeyboardType.Email)
        Spacer(Modifier.height(16.dp))
        LoginField(data.passwordField, password, { password = it },
            passwordError.takeIf { submitted }, KeyboardType.Password, onDone = ::submit)

        if (registering) {
            if (!submitted || passwordError == null) {
                Text(passwordLengthHint, modifier = Modifier.padding(top = 8.dp), color = MutedInk,
                    fontFamily = Inter, fontSize = 12.sp, lineHeight = 18.sp, letterSpacing = 0.sp)
            }
            Spacer(Modifier.height(24.dp))
        } else {
            var showRecovery by rememberSaveable { mutableStateOf(false) }
            TextButton(
                onClick = {
                    focusManager.clearFocus()
                    showRecovery = true
                },
                modifier = Modifier.align(Alignment.End),
                contentPadding = PaddingValues(0.dp)
            ) {
                Text(stringResource(R.string.password_recovery_action), color = Pine, fontFamily = Inter, fontSize = 14.sp,
                    lineHeight = 20.sp, fontWeight = FontWeight.SemiBold, letterSpacing = 0.sp)
            }
            Spacer(Modifier.height(12.dp))
            if (showRecovery) {
                AlertDialog(
                    onDismissRequest = { showRecovery = false },
                    title = { Text(stringResource(R.string.password_recovery_title)) },
                    text = { Text(stringResource(R.string.password_recovery_unavailable)) },
                    confirmButton = {
                        TextButton(onClick = { showRecovery = false }) {
                            Text(stringResource(R.string.action_ok), color = Pine)
                        }
                    },
                    containerColor = Leaf,
                    titleContentColor = Ink,
                    textContentColor = Ink
                )
            }
        }

        AccountButton(stringResource(form.submitLabel), onClick = ::submit, primary = true)
        Spacer(Modifier.height(12.dp))
        AccountButton(stringResource(form.switchFormLabel), onClick = { showRegistration(!registering) })
        if (!registering) {
            Spacer(Modifier.height(8.dp))
            AccountButton(stringResource(R.string.login_guest_action), onClick = onContinueAsGuest)
        }
    }
}

@Composable
private fun LoginField(
    field: LoginFieldData,
    value: String,
    onValueChange: (String) -> Unit,
    errorMessage: String?,
    keyboardType: KeyboardType = KeyboardType.Text,
    onDone: (() -> Unit)? = null
) {
    val focusManager = LocalFocusManager.current
    val interactionSource = remember { MutableInteractionSource() }
    val focused by interactionSource.collectIsFocusedAsState()
    val isPassword = keyboardType == KeyboardType.Password
    val label = stringResource(field.label)
    var passwordVisible by remember { mutableStateOf(false) }
    val inputStyle = TextStyle(color = Ink, fontFamily = Inter, fontSize = 16.sp, lineHeight = 24.sp)

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(label, color = Ink, fontFamily = Inter, fontSize = 14.sp, lineHeight = 20.sp,
            fontWeight = FontWeight.Medium, letterSpacing = 0.sp)
        BasicTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth().semantics {
                contentDescription = label
                if (errorMessage != null) error(errorMessage)
            },
            textStyle = inputStyle,
            singleLine = true,
            interactionSource = interactionSource,
            cursorBrush = SolidColor(Pine),
            visualTransformation = if (isPassword && !passwordVisible) PasswordVisualTransformation() else
                VisualTransformation.None,
            keyboardOptions = KeyboardOptions(
                keyboardType = keyboardType,
                imeAction = if (onDone == null) ImeAction.Next else ImeAction.Done
            ),
            keyboardActions = KeyboardActions(
                onNext = { focusManager.moveFocus(FocusDirection.Next) },
                onDone = { onDone?.invoke() }
            ),
            decorationBox = { input ->
                val border = when {
                    errorMessage != null -> InputError
                    focused -> Pine
                    else -> Fiber
                }
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 56.dp)
                        .background(Leaf, AccountShape)
                        .border(if (focused) 2.dp else 1.dp, border, AccountShape)
                        .padding(start = 16.dp, end = if (isPassword) 6.dp else 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(Modifier.weight(1f)) {
                        if (value.isEmpty()) Text(stringResource(field.placeholder), style = inputStyle, color = MutedInk)
                        input()
                    }
                    if (isPassword) {
                        IconButton(onClick = { passwordVisible = !passwordVisible }, modifier = Modifier.size(44.dp)) {
                            if (passwordVisible) {
                                Icon(Icons.Outlined.VisibilityOff,
                                    contentDescription = stringResource(R.string.account_password_hide), tint = MutedInk)
                            } else {
                                Icon(painterResource(R.drawable.password_eye),
                                    contentDescription = stringResource(R.string.account_password_show),
                                    tint = Color.Unspecified, modifier = Modifier.size(44.dp))
                            }
                        }
                    }
                }
            }
        )
        if (errorMessage != null) {
            Text(errorMessage, color = InputError, fontFamily = Inter, fontSize = 12.sp,
                lineHeight = 18.sp, letterSpacing = 0.sp)
        }
    }
}
