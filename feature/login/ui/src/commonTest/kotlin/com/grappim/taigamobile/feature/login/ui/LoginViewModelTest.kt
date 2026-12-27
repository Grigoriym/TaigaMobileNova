@file:OptIn(ExperimentalCoroutinesApi::class)

package com.grappim.taigamobile.feature.login.ui

import app.cash.turbine.test
import com.grappim.kit.customheaders.CustomHeader
import com.grappim.kit.domain.PendingCertTrust
import com.grappim.kit.testing.FakeCustomHeadersStorage
import com.grappim.kit.testing.FakeTrustedCertStorage
import com.grappim.kit.testing.MainDispatcherRule
import com.grappim.kit.uikit.NativeText
import com.grappim.taigamobile.core.domain.UntrustedCertificateNetworkException
import com.grappim.taigamobile.feature.login.domain.model.AuthData
import com.grappim.taigamobile.feature.login.domain.model.AuthType
import com.grappim.taigamobile.strings.RString
import com.grappim.taigamobile.strings.generated.resources.login_error_local_network_denied
import com.grappim.taigamobile.testing.repo.FakeAuthRepository
import com.grappim.taigamobile.testing.storage.FakeServerStorage
import com.grappim.taigamobile.testing.utils.getRandomString
import com.grappim.taigamobile.testing.utils.testException
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.advanceTimeBy
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import kotlin.test.AfterTest
import kotlin.test.BeforeTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

internal class LoginViewModelTest {

    private val mainDispatcherRule = MainDispatcherRule()

    private lateinit var sut: LoginViewModel

    private val authRepository = FakeAuthRepository()
    private val defaultServer = getRandomString()
    private val serverStorage = FakeServerStorage(defaultServer)
    private val trustedCertStorage = FakeTrustedCertStorage()
    private val customHeadersStorage = FakeCustomHeadersStorage()

    private val correctServer = "https://10.0.2.2:9000"

    @BeforeTest
    fun setup() {
        mainDispatcherRule.setup()
        sut = LoginViewModel(authRepository, serverStorage, trustedCertStorage, customHeadersStorage)
    }

    @AfterTest
    fun tearDown() {
        mainDispatcherRule.tearDown()
    }

    @Test
    fun `customHeadersCount is zero with nothing stored`() {
        assertEquals(0, sut.state.value.customHeadersCount)
    }

    @Test
    fun `customHeadersCount follows the stored headers`() = runTest {
        customHeadersStorage.setHeaders(listOf(CustomHeader("X-A", "1"), CustomHeader("X-B", "2")))
        assertEquals(2, sut.state.value.customHeadersCount)

        customHeadersStorage.setHeaders(listOf(CustomHeader("X-A", "1")))
        assertEquals(1, sut.state.value.customHeadersCount)

        customHeadersStorage.setHeaders(emptyList())
        assertEquals(0, sut.state.value.customHeadersCount)
    }

    @Test
    fun `customHeadersCount reflects headers stored before the screen opened`() {
        val storage = FakeCustomHeadersStorage(listOf(CustomHeader("X-A", "1")))
        val viewModel = LoginViewModel(authRepository, serverStorage, trustedCertStorage, storage)

        assertEquals(1, viewModel.state.value.customHeadersCount)
    }

    @Test
    fun `onLocalNetworkDenied shows why and sends nothing`() = runTest {
        sut.state.value.onLocalNetworkDenied()

        assertEquals(NativeText.Resource(RString.login_error_local_network_denied), sut.state.value.error)
        assertEquals(0, authRepository.authCallCount)
        assertFalse(sut.state.value.isLoading)
    }

    @Test
    fun `on onActionDialogConfirm without error should login`() = runTest {
        val server = getRandomString()
        val authType = AuthType.LDAP
        val password = getRandomString()
        val username = getRandomString()

        val authData = AuthData(server, authType, password, username)

        sut.state.value.onServerValueChange(server)
        sut.state.value.onAuthTypeChange(authType)
        sut.state.value.onPasswordValueChange(password)
        sut.state.value.onLoginValueChange(username)

        sut.loginSuccessful.test {
            sut.state.value.onActionDialogConfirm()

            assertFalse(sut.state.value.isLoading)
            assertFalse(sut.state.value.isAlertVisible)

            assertTrue(awaitItem())
            assertFalse(sut.state.value.isLoading)

            assertEquals(authData, authRepository.authCalledWith)
        }
    }

    @Test
    fun `on validateAuthData with incorrect server should not login`() {
        val authType = AuthType.LDAP
        val password = getRandomString()
        val username = getRandomString()
        val incorrectServer = getRandomString()

        sut.state.value.onServerValueChange(incorrectServer)
        sut.state.value.onAuthTypeChange(authType)
        sut.state.value.onPasswordValueChange(password)
        sut.state.value.onLoginValueChange(username)

        sut.state.value.validateAuthData(authType)

        assertTrue(sut.state.value.isServerInputError)
        assertFalse(sut.state.value.isLoginInputError)
        assertFalse(sut.state.value.isPasswordInputError)

        assertEquals(0, authRepository.authCallCount)
    }

    @Test
    fun `on validateAuthData with empty login should not login`() {
        val authType = AuthType.LDAP
        val password = getRandomString()
        val username = ""

        sut.state.value.onServerValueChange(correctServer)
        sut.state.value.onAuthTypeChange(authType)
        sut.state.value.onPasswordValueChange(password)
        sut.state.value.onLoginValueChange(username)

        sut.state.value.validateAuthData(authType)

        assertFalse(sut.state.value.isServerInputError)
        assertTrue(sut.state.value.isLoginInputError)
        assertFalse(sut.state.value.isPasswordInputError)

        assertEquals(0, authRepository.authCallCount)
    }

    @Test
    fun `on validateAuthData with empty password should not login`() {
        val authType = AuthType.LDAP
        val password = ""
        val username = getRandomString()

        sut.state.value.onServerValueChange(correctServer)
        sut.state.value.onAuthTypeChange(authType)
        sut.state.value.onPasswordValueChange(password)
        sut.state.value.onLoginValueChange(username)

        sut.state.value.validateAuthData(authType)

        assertFalse(sut.state.value.isServerInputError)
        assertFalse(sut.state.value.isLoginInputError)
        assertTrue(sut.state.value.isPasswordInputError)

        assertEquals(0, authRepository.authCallCount)
    }

    @Test
    fun `on validateAuthData should send the password verbatim keeping leading and trailing spaces`() {
        val authType = AuthType.LDAP
        val password = "  pass word  "
        val username = getRandomString()

        sut.state.value.onServerValueChange(correctServer)
        sut.state.value.onAuthTypeChange(authType)
        sut.state.value.onPasswordValueChange(password)
        sut.state.value.onLoginValueChange(username)

        sut.state.value.validateAuthData(authType)

        assertEquals(password, authRepository.authCalledWith?.password)
    }

    @Test
    fun `on validateAuthData with a whitespace only password should login`() {
        val authType = AuthType.LDAP
        val password = "      "
        val username = getRandomString()

        sut.state.value.onServerValueChange(correctServer)
        sut.state.value.onAuthTypeChange(authType)
        sut.state.value.onPasswordValueChange(password)
        sut.state.value.onLoginValueChange(username)

        sut.state.value.validateAuthData(authType)

        assertFalse(sut.state.value.isPasswordInputError)
        assertEquals(1, authRepository.authCallCount)
        assertEquals(password, authRepository.authCalledWith?.password)
    }

    @Test
    fun `on validateAuthData with valid data but without https in server should not login`() {
        val authType = AuthType.LDAP
        val password = getRandomString()
        val username = getRandomString()
        val server = "http://10.0.2.2:9000"

        sut.state.value.onServerValueChange(server)
        sut.state.value.onAuthTypeChange(authType)
        sut.state.value.onPasswordValueChange(password)
        sut.state.value.onLoginValueChange(username)

        sut.state.value.validateAuthData(authType)

        assertFalse(sut.state.value.isServerInputError)
        assertFalse(sut.state.value.isLoginInputError)
        assertFalse(sut.state.value.isPasswordInputError)

        assertTrue(sut.state.value.isAlertVisible)

        assertEquals(0, authRepository.authCallCount)
    }

    @Test
    fun `on validateAuthData with bare localhost server should not set server error`() {
        val authType = AuthType.LDAP
        val password = getRandomString()
        val username = getRandomString()
        val server = "https://localhost:9000"

        sut.state.value.onServerValueChange(server)
        sut.state.value.onAuthTypeChange(authType)
        sut.state.value.onPasswordValueChange(password)
        sut.state.value.onLoginValueChange(username)

        sut.state.value.validateAuthData(authType)

        assertFalse(sut.state.value.isServerInputError)
    }

    @Test
    fun `on onAuthTypeChange should change the authType`() {
        assertEquals(AuthType.NORMAL, sut.state.value.authType)

        sut.state.value.onAuthTypeChange(AuthType.LDAP)

        assertEquals(AuthType.LDAP, sut.state.value.authType)
    }

    @Test
    fun `on setIsAlertVisible should change the isAlertVisible`() {
        assertFalse(sut.state.value.isAlertVisible)

        sut.state.value.setIsAlertVisible(true)

        assertTrue(sut.state.value.isAlertVisible)
    }

    @Test
    fun `on changePasswordVisibility should change the isPasswordVisible`() {
        assertFalse(sut.state.value.isPasswordVisible)

        sut.state.value.setIsPasswordVisible(true)

        assertTrue(sut.state.value.isPasswordVisible)
    }

    @Test
    fun `on setPassword should change the password`() {
        assertFalse(sut.state.value.isPasswordInputError)
        assertEquals("", sut.state.value.password)

        sut.state.value.onPasswordValueChange("password")

        assertEquals("password", sut.state.value.password)
        assertFalse(sut.state.value.isPasswordInputError)
    }

    @Test
    fun `on setLogin should change the login`() {
        assertFalse(sut.state.value.isLoginInputError)
        assertEquals("", sut.state.value.login)

        sut.state.value.onLoginValueChange("login")

        assertEquals("login", sut.state.value.login)
        assertFalse(sut.state.value.isLoginInputError)
    }

    @Test
    fun `on onGithubLoginClick with invalid server should set server error`() {
        sut.state.value.onServerValueChange(getRandomString())

        sut.state.value.onGithubLoginClick()

        assertTrue(sut.state.value.isServerInputError)
    }

    @Test
    fun `on onGithubLoginClick with http server should show alert`() {
        sut.state.value.onServerValueChange("http://10.0.2.2:9000")

        sut.state.value.onGithubLoginClick()

        assertFalse(sut.state.value.isServerInputError)
        assertTrue(sut.state.value.isAlertVisible)
    }

    @Test
    fun `on onGithubLoginClick with valid server should emit webview url with client id`() = runTest {
        val clientId = getRandomString()
        authRepository.githubClientIdResult = Result.success(clientId)
        sut.state.value.onServerValueChange(correctServer)

        sut.openGithubWebView.test {
            sut.state.value.onGithubLoginClick()
            val url = awaitItem()
            assertTrue(url.contains(clientId))
        }
    }

    @Test
    fun `on github oauth success should emit login successful`() = runTest {
        val code = getRandomString()
        val clientId = getRandomString()
        authRepository.githubClientIdResult = Result.success(clientId)
        authRepository.authWithGithubResult = Result.success(Unit)
        sut.state.value.onServerValueChange(correctServer)

        sut.loginSuccessful.test {
            sut.state.value.onGithubLoginClick()
            sut.onGithubCodeReceived(code)
            assertTrue(awaitItem())
            assertEquals(code, authRepository.authWithGithubCalls.single())
        }
    }

    @Test
    fun `on github oauth auth failure should update error state`() = runTest {
        val clientId = getRandomString()
        authRepository.githubClientIdResult = Result.success(clientId)
        authRepository.authWithGithubResult = Result.failure(RuntimeException("auth failed"))
        sut.state.value.onServerValueChange(correctServer)

        sut.state.value.onGithubLoginClick()
        sut.onGithubCodeReceived(getRandomString())

        assertFalse(sut.state.value.error.isEmpty())
    }

    @Test
    fun `on setServer should change the server`() {
        val newServerValue = getRandomString()

        assertFalse(sut.state.value.isServerInputError)
        assertEquals(defaultServer, sut.state.value.server)

        sut.state.value.onServerValueChange(newServerValue)

        assertEquals(newServerValue, sut.state.value.server)
        assertFalse(sut.state.value.isServerInputError)
    }

    private fun pendingCertTrust(host: String = "taiga.example.com") = PendingCertTrust(
        host = host,
        subject = "CN=$host",
        issuer = "CN=Home Lab CA",
        notBefore = "2026-01-01",
        notAfter = "2027-01-01",
        sha256Fingerprint = "AA:BB:CC"
    )

    @Test
    fun `login failing with an untrusted certificate shows the cert trust dialog instead of the error state`() =
        runTest {
            val certTrust = pendingCertTrust()
            authRepository.authResult = Result.failure(UntrustedCertificateNetworkException(certTrust))
            sut.state.value.onServerValueChange(correctServer)
            sut.state.value.onAuthTypeChange(AuthType.LDAP)
            sut.state.value.onPasswordValueChange(getRandomString())
            sut.state.value.onLoginValueChange(getRandomString())

            sut.state.value.onActionDialogConfirm()

            assertTrue(sut.state.value.isCertTrustDialogVisible)
            assertEquals(certTrust, sut.state.value.pendingCertTrust)
            assertTrue(sut.state.value.error.isEmpty())
            assertFalse(sut.state.value.isLoading)
        }

    @Test
    fun `dismissing the cert trust dialog clears it without trusting or retrying`() = runTest {
        val certTrust = pendingCertTrust()
        authRepository.authResult = Result.failure(UntrustedCertificateNetworkException(certTrust))
        sut.state.value.onServerValueChange(correctServer)
        sut.state.value.onAuthTypeChange(AuthType.LDAP)
        sut.state.value.onPasswordValueChange(getRandomString())
        sut.state.value.onLoginValueChange(getRandomString())
        sut.state.value.onActionDialogConfirm()

        sut.state.value.onDismissCertTrust()

        assertFalse(sut.state.value.isCertTrustDialogVisible)
        assertNull(sut.state.value.pendingCertTrust)
        assertEquals(1, authRepository.authCallCount)
        assertFalse(trustedCertStorage.isTrusted(certTrust.host, certTrust.sha256Fingerprint))
    }

    @Test
    fun `confirming the cert trust dialog persists the pin and retries the login`() = runTest {
        val server = correctServer
        val authType = AuthType.LDAP
        val password = getRandomString()
        val username = getRandomString()
        val certTrust = pendingCertTrust(host = server.removePrefix("https://").substringBefore(":"))
        authRepository.authResult = Result.failure(UntrustedCertificateNetworkException(certTrust))
        sut.state.value.onServerValueChange(server)
        sut.state.value.onAuthTypeChange(authType)
        sut.state.value.onPasswordValueChange(password)
        sut.state.value.onLoginValueChange(username)
        sut.state.value.onActionDialogConfirm()

        authRepository.authResult = Result.success(Unit)

        sut.loginSuccessful.test {
            sut.state.value.onConfirmCertTrust()

            assertTrue(awaitItem())
        }

        assertFalse(sut.state.value.isCertTrustDialogVisible)
        assertNull(sut.state.value.pendingCertTrust)
        assertEquals(2, authRepository.authCallCount)
        assertTrue(trustedCertStorage.isTrusted(certTrust.host, certTrust.sha256Fingerprint))
    }

    @Test
    fun `typing a valid server saves it once the user stops typing`() = runTest {
        sut.state.value.onServerValueChange("$correctServer/")

        advanceTimeBy(SERVER_SAVE_DEBOUNCE_MS - 1)
        assertTrue(authRepository.saveServerCalls.isEmpty())

        advanceTimeBy(2)
        assertEquals(listOf("$correctServer/"), authRepository.saveServerCalls)
    }

    @Test
    fun `typing several characters quickly saves only the last value`() = runTest {
        sut.state.value.onServerValueChange("https://10.0.2.2")
        advanceTimeBy(SERVER_SAVE_DEBOUNCE_MS / 2)
        sut.state.value.onServerValueChange(correctServer)

        advanceUntilIdle()

        assertEquals(listOf(correctServer), authRepository.saveServerCalls)
    }

    @Test
    fun `typing an invalid server does not save it`() = runTest {
        sut.state.value.onServerValueChange(getRandomString())

        advanceUntilIdle()

        assertTrue(authRepository.saveServerCalls.isEmpty())
    }

    @Test
    fun `a failed server save keeps the typed value in state`() = runTest {
        authRepository.saveServerResult = Result.failure(testException)

        sut.state.value.onServerValueChange(correctServer)
        advanceUntilIdle()

        assertEquals(listOf(correctServer), authRepository.saveServerCalls)
        assertEquals(correctServer, sut.state.value.server)
    }
}
