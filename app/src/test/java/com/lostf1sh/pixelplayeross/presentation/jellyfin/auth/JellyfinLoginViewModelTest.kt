package com.lostf1sh.pixelplayeross.presentation.jellyfin.auth

import com.google.common.truth.Truth.assertThat
import com.lostf1sh.pixelplayeross.data.jellyfin.JellyfinRepository
import io.mockk.coVerify
import io.mockk.mockk
import org.junit.jupiter.api.Test

class JellyfinLoginViewModelTest {

    private val repository = mockk<JellyfinRepository>(relaxed = true)
    private val workManager = mockk<androidx.work.WorkManager>(relaxed = true)

    @Test
    fun `login is blocked in offline player build`() {
        val viewModel = JellyfinLoginViewModel(repository, workManager)

        viewModel.login("http://server", "user", "password")

        assertThat(viewModel.state.value)
            .isEqualTo(
                JellyfinLoginState.Error(
                    "Jellyfin is unavailable in this offline-player build."
                )
            )
        coVerify(exactly = 0) { repository.login(any(), any(), any()) }
    }
}
