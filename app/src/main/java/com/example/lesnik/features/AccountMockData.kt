package com.example.lesnik.features

import androidx.annotation.StringRes
import com.example.lesnik.R
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.seconds

private val screenDataDelay = 2.seconds
internal const val DEMO_PROFILE_NAME = "Алексей Смирнов"

internal data class LoginFieldData(
    @param:StringRes val label: Int,
    @param:StringRes val placeholder: Int
)

internal data class LoginFormData(
    @param:StringRes val title: Int,
    @param:StringRes val description: Int,
    @param:StringRes val submitLabel: Int,
    @param:StringRes val switchFormLabel: Int
)

internal data class LoginScreenData(
    val signIn: LoginFormData,
    val registration: LoginFormData,
    val nameField: LoginFieldData,
    val emailField: LoginFieldData,
    val passwordField: LoginFieldData,
    val registrationPasswordLength: Int
)

internal enum class MaterialType(@param:StringRes val label: Int) {
    GROUND(R.string.material_ground),
    BOOK(R.string.material_book),
    ARTICLE(R.string.material_article)
}

internal data class ProfileMaterial(val type: MaterialType, val title: String, val summary: String)

internal data class ProfileUser(val name: String, val homeRegion: String, val hasActivePermit: Boolean)

internal data class ProfileData(val user: ProfileUser?, val materials: List<ProfileMaterial>)

internal object AccountMockData {
    suspend fun loadLogin(): LoginScreenData {
        delay(screenDataDelay)
        return LoginScreenData(
            signIn = LoginFormData(
                R.string.login_title,
                R.string.login_intro,
                R.string.login_action,
                R.string.register_action
            ),
            registration = LoginFormData(
                R.string.register_title,
                R.string.register_intro,
                R.string.register_submit,
                R.string.login_existing_account
            ),
            nameField = LoginFieldData(R.string.account_name_label, R.string.account_name_placeholder),
            emailField = LoginFieldData(R.string.account_email_label, R.string.account_email_placeholder),
            passwordField = LoginFieldData(R.string.account_password_label, R.string.account_password_required),
            registrationPasswordLength = 8
        )
    }

    suspend fun loadProfile(name: String?): ProfileData {
        delay(screenDataDelay)
        if (name == null) return ProfileData(user = null, materials = emptyList())

        return ProfileData(
            user = ProfileUser(name, homeRegion = "Тверская область", hasActivePermit = true),
            materials = listOf(
                ProfileMaterial(
                    MaterialType.GROUND,
                    "Селигерское ООУ • Тверская обл.",
                    "Косуля, лось • Контакты сохранены"
                ),
                ProfileMaterial(
                    MaterialType.BOOK,
                    "Выслеживание косули",
                    "Полевой справочник • 25 мин чтения"
                ),
                ProfileMaterial(
                    MaterialType.GROUND,
                    "Охотхозяйство «Селигер»",
                    "Тверская область · Контакты владельца"
                ),
                ProfileMaterial(
                    MaterialType.ARTICLE,
                    "Перед выходом на лесной маршрут",
                    "Безопасность · 8 мин чтения"
                )
            )
        )
    }
}
