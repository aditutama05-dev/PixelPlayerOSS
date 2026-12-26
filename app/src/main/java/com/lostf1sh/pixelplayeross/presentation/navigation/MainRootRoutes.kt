package com.lostf1sh.pixelplayeross.presentation.navigation

/** Only Library remains a primary root destination; Search is opened from Library's header. */
internal fun isMainRootRoute(route: String?): Boolean = route == Screen.Library.route

internal fun mainRootRouteIndex(route: String?): Int? = when (route) {
    Screen.Library.route -> 0
    else -> null
}
