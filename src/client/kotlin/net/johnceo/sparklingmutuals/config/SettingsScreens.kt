// Hunting Helper: lets Hunting Helper's settings UI replace SafariConfigScreen everywhere it is opened.
package net.johnceo.sparklingmutuals.config

import net.minecraft.client.gui.screens.Screen

/** Opens the settings workspace. Hunting Helper installs [factory]; upstream's screen is the fallback. */
object SettingsScreens {
    @JvmField var factory: ((Screen?, SettingsTarget?) -> Screen)? = null
    fun create(returnTo: Screen?, target: SettingsTarget?): Screen =
        factory?.invoke(returnTo, target) ?: SafariConfigScreen(initialTarget = target, returnTo = returnTo)

    /** A settings screen other than [SafariConfigScreen] that upstream sub-editors can return to. */
    interface Host {
        /** A new copy of this screen on the same page, reading the saved settings again. */
        fun freshForReturn(): Screen
    }

    /**
     * The open settings screen, when it is one. Upstream runnables (hotspot preferences, custom celebration, Reset)
     * only ran from [SafariConfigScreen]; Hunting Helper's screen is a [Host] too.
     */
    fun host(screen: Screen?): Screen? = screen?.takeIf { it is SafariConfigScreen || it is Host }

    /** The screen to show after a sub-editor saved: a fresh settings screen, so stale values are not applied again. */
    fun fresh(screen: Screen): Screen = when (screen) {
        is SafariConfigScreen -> screen.freshForReturn()
        is Host -> screen.freshForReturn()
        else -> screen
    }
}
