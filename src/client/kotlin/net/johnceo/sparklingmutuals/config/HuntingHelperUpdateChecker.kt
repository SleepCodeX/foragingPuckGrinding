// Hunting Helper: Hunting Helper's own release check. SM 5.x's full-no-auto-update edition drops upstream's
// ReleaseUpdateChecker (it is tied to SM's GitHub releases, beta channel and auto-updater), so this keeps the
// stable-only check that SM 4.3.7 had, pointed at Hunting Helper's releases by ModUpdates.
package net.johnceo.sparklingmutuals.config

import com.google.gson.JsonParser

/** Stable public release metadata only; independent of Minecraft and network scheduling for regression tests. */
class HuntingHelperUpdateChecker(
    private val installed: String,
    private val minecraft: String,
    private val fetch: () -> String,
    private val execute: (() -> Unit) -> Unit,
    private val clock: () -> Long = System::currentTimeMillis,
) {
    data class Release(val tag: String, val name: String, val notes: String)
    data class State(val label: String = "Check updates", val release: Release? = null)
    @Volatile var state = State(); private set
    private var running = false
    private var nextCheck = Long.MIN_VALUE

    @Synchronized fun check(force: Boolean = false) {
        if (running || !force && clock() < nextCheck) return
        running = true
        state = state.copy(label = "Checking…")
        execute {
            var success = false
            try {
                val found = newest(fetch(), minecraft) ?: error("No compatible stable release")
                val comparison = compareVersions(found.tag, installed) ?: error("Unknown installed version")
                state = State(when {
                    comparison > 0 -> "Update available"
                    comparison < 0 -> "Development build"
                    else -> "Up to Date"
                }, found)
                success = true
            } catch (_: Exception) {
                state = state.copy(label = "Couldn't check")
            } finally {
                synchronized(this) {
                    nextCheck = clock() + if (success) 300_000L else 60_000L
                    running = false
                }
            }
        }
    }

    companion object {
        fun asset(version: String, minecraft: String) = "hunting-helper-$version+mc$minecraft.jar"

        /** Newest non-draft, non-prerelease release that ships a Hunting Helper JAR for [minecraft]. */
        fun newest(body: String, minecraft: String): Release? = JsonParser.parseString(body).asJsonArray
            .map { it.asJsonObject }.mapNotNull { row ->
                val tag = row.get("tag_name")?.takeUnless { it.isJsonNull }?.asString ?: return@mapNotNull null
                if (compareVersions(tag, tag) == null || row.get("draft")?.asBoolean == true ||
                    row.get("prerelease")?.asBoolean == true) return@mapNotNull null
                val version = tag.removePrefix("v")
                if (row.getAsJsonArray("assets")?.any { it.asJsonObject.get("name")?.asString == asset(version, minecraft) } != true)
                    return@mapNotNull null
                Release(tag, row.get("name")?.takeUnless { it.isJsonNull }?.asString.orEmpty(),
                    row.get("body")?.takeUnless { it.isJsonNull }?.asString.orEmpty())
            }.maxWithOrNull { a, b -> compareVersions(a.tag, b.tag)!! }

        fun compareVersions(a: String, b: String): Int? = ReleaseVersion.compareVersions(a, b)
    }
}
