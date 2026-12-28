package com.lostf1sh.pixelplayeross.data.listenbrainz

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey
import com.lostf1sh.pixelplayeross.data.database.ListenBrainzDao
import com.lostf1sh.pixelplayeross.data.database.ListenBrainzPendingListenEntity
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

/** Connecting failed because the entered server URL is not a usable http(s) URL. */
class InvalidServerUrlException : IllegalArgumentException("Invalid ListenBrainz server URL")

/**
 * Compatibility facade retained for existing dependency-injection and playback callers.
 * Outbound ListenBrainz activity is disabled in this offline-player build.
 */
@Singleton
class ListenBrainzRepository @Inject constructor(
    @Suppress("unused") private val api: ListenBrainzApiService,
    private val listenBrainzDao: ListenBrainzDao,
    @Suppress("unused") private val workManager: androidx.work.WorkManager,
    @Suppress("unused") private val endpoint: ListenBrainzEndpoint,
    @ApplicationContext private val context: Context
) {
    companion object {
        private const val PREFS_NAME = "listenbrainz_prefs"
        private const val KEY_TOKEN = "token"
        private const val KEY_USER_NAME = "user_name"
        private const val KEY_AUTH_INVALID = "auth_invalid"
        private const val KEY_SERVER_URL = "server_url"
    }

    private val prefs: SharedPreferences = createCredentialPrefs()
    private val _accountState = MutableStateFlow(ListenBrainzAccountState())
    val accountState: StateFlow<ListenBrainzAccountState> = _accountState.asStateFlow()
    val pendingListenCount = listenBrainzDao.countFlow()

    private fun createCredentialPrefs(): SharedPreferences = try {
        val masterKey = MasterKey.Builder(context)
            .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
            .build()
        EncryptedSharedPreferences.create(
            context,
            PREFS_NAME,
            masterKey,
            EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
            EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
        )
    } catch (_: Exception) {
        context.getSharedPreferences("${PREFS_NAME}_plain", Context.MODE_PRIVATE)
    }

    fun hasToken(): Boolean = false

    fun isAuthorized(): Boolean = false

    suspend fun enqueueListen(listen: ListenBrainzPendingListenEntity): Boolean = false

    suspend fun connect(token: String, serverUrl: String? = null): Result<String> =
        Result.failure(IllegalStateException("Online scrobbling is disabled in this offline build"))

    suspend fun disconnect() {
        prefs.edit {
            remove(KEY_TOKEN)
            remove(KEY_USER_NAME)
            remove(KEY_AUTH_INVALID)
            remove(KEY_SERVER_URL)
        }
        listenBrainzDao.clear()
        _accountState.value = ListenBrainzAccountState()
    }

    suspend fun fetchProfileStats(): ListenBrainzProfileStats? = null

    suspend fun submitListens(
        listens: List<ListenBrainzPendingListenEntity>
    ): ListenBrainzSubmitResult = ListenBrainzSubmitResult.AuthFailed

    suspend fun submitPlayingNow(
        trackName: String,
        artistName: String,
        releaseName: String?,
        durationMs: Long?,
        recordingMbid: String?
    ): ListenBrainzSubmitResult = ListenBrainzSubmitResult.AuthFailed

    fun scheduleFlush() = Unit

    fun scheduleFlushAfter(delaySeconds: Long) = Unit
}
