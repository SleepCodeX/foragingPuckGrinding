// Hunting Helper: SM 4.3.7's ReleaseUpdateCheckerTest, ported to Hunting Helper's own release check.
package net.johnceo.sparklingmutuals.config

import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class HuntingHelperUpdateCheckerTest {
    private fun row(version: String, mc: String = "26.2", flags: String = "", asset: String = "hunting-helper-$version+mc$mc.jar") =
        """{"tag_name":"v$version","name":"v$version","body":null,"assets":[{"name":"$asset"}]$flags}"""

    @Test fun `only Hunting Helper jars count and upstream Sparkling Mutuals assets are ignored`() {
        val body = "[${row("9.0.0", asset = "sparkling-mutuals-9.0.0+mc26.2.jar")}," +
            "${row("9.0.1", asset = "sparkling-mutuals-9.0.1-full+mc26.2.jar")},${row("1.8.0")}]"
        assertEquals("v1.8.0", HuntingHelperUpdateChecker.newest(body, "26.2")?.tag)
        assertEquals("hunting-helper-1.8.0+mc26.2.jar", HuntingHelperUpdateChecker.asset("1.8.0", "26.2"))
    }

    @Test fun `final stable release upgrades the matching installed beta while preview releases remain excluded`() {
        val body = "[${row("1.8.0")},${row("1.9.0-beta.1", flags = ",\"prerelease\":true")}]"
        val checker = HuntingHelperUpdateChecker("1.8.0-beta.1", "26.2", { body }, { it() })
        checker.check()
        assertEquals("Update available", checker.state.label)
        assertEquals("v1.8.0", checker.state.release?.tag)
    }

    @Test fun `new release replaces current status without reopening settings and manual check bypasses TTL`() {
        var now = 0L
        var body = "[${row("1.8.0")}]"
        val tasks = mutableListOf<() -> Unit>()
        val checker = HuntingHelperUpdateChecker("1.8.0", "26.2", { body }, { tasks.add(it) }, { now })
        checker.check(); checker.check(force = true)
        assertEquals(1, tasks.size)
        tasks.removeAt(0)()
        assertEquals("Up to Date", checker.state.label)
        body = "[${row("1.8.1")}]"
        now = 299_999
        checker.check(); assertTrue(tasks.isEmpty())
        now++
        checker.check(); tasks.removeAt(0)()
        assertEquals("Update available", checker.state.label)
        assertEquals("v1.8.1", checker.state.release?.tag)
    }

    @Test fun `failed refresh cannot leave up to date status and retries after one minute`() {
        var now = 0L
        var fail = false
        var calls = 0
        val checker = HuntingHelperUpdateChecker("1.8.0", "26.2", {
            calls++; if (fail) error("HTTP failure") else "[${row("1.8.0")}]"
        }, { it() }, { now })
        checker.check(); fail = true
        checker.check(force = true)
        assertEquals("Couldn't check", checker.state.label)
        now = 59_999; checker.check(); assertEquals(2, calls)
        fail = false; now++; checker.check()
        assertEquals(3, calls); assertEquals("Up to Date", checker.state.label)
    }

    @Test fun `release selection rejects drafts previews missing targets malformed tags and sorts numerically`() {
        val body = "[${row("1.10.0")},${row("1.9.9")},${row("5.0.0", flags = ",\"draft\":true")}," +
            "${row("6.0.0", flags = ",\"prerelease\":true")},${row("7.0.0", "26.1.2")},${row("invalid")}]"
        assertEquals("v1.10.0", HuntingHelperUpdateChecker.newest(body, "26.2")?.tag)
        assertNull(HuntingHelperUpdateChecker.newest("[${row("1.8.0", "26.1.2")}]", "26.2"))
    }
}
