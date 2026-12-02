package net.johnceo.sparklingmutuals.config

import net.fabricmc.loader.api.FabricLoader
import java.net.URI
import java.net.http.HttpClient
import java.net.http.HttpRequest
import java.net.http.HttpResponse
import java.time.Duration
import java.util.concurrent.CompletableFuture

/**
 * Version information for the welcome message, the settings footer and the update screen.
 *
 * Hunting Helper: this replaces the full-no-auto-update edition's ModUpdates (SM src/noUpdates), which turns the
 * check off. Hunting Helper checks its own releases (SleepCodeX/foragingPuckGrinding) against the installed Hunting
 * Helper version and asset `hunting-helper-<version>+mc<minecraft>.jar`, so players are never sent to upstream SM
 * builds. Only public release metadata is read; no credentials, player identifiers, downloads, auto update or update
 * channels, and no HTTP on the game thread.
 */
object ModUpdates {
    const val REPOSITORY = "https://github.com/SleepCodeX/foragingPuckGrinding"
    const val canCheck = true
    val installed: String = FabricLoader.getInstance().getModContainer("foragingpuckgrinding")
        .map { it.metadata.version.friendlyString }.orElse("dev")
    val minecraftVersion: String = FabricLoader.getInstance().getModContainer("minecraft")
        .map { it.metadata.version.friendlyString }.orElse("")
    private val checker = HuntingHelperUpdateChecker(installed, minecraftVersion, fetch = {
        val request = HttpRequest.newBuilder(URI.create("https://api.github.com/repos/SleepCodeX/foragingPuckGrinding/releases?per_page=100"))
            .header("Accept", "application/vnd.github+json")
            .header("User-Agent", "Hunting-Helper-Update-Check")
            .header("Cache-Control", "no-cache")
            .timeout(Duration.ofSeconds(10)).GET().build()
        val response = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10)).build()
            .send(request, HttpResponse.BodyHandlers.ofString())
        kotlin.check(response.statusCode() == 200)
        response.body()
    }, execute = { task -> CompletableFuture.runAsync { task() }; Unit })
    val release get() = checker.state.release
    val label get() = checker.state.label
    fun initialize(@Suppress("UNUSED_PARAMETER") configDirectory: java.nio.file.Path) = Unit
    fun check(force: Boolean = false) = checker.check(force)
    fun compareVersions(a: String, b: String) = ReleaseVersion.compareVersions(a, b)
}
