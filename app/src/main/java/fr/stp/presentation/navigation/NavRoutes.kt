package fr.stp.presentation.navigation

/**
 * Navigation routes
 *
 * @param route String
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
sealed class NavRoutes(val route: String) {
    // Splash
    data object Splash : NavRoutes("splash")

    // Offline
    data object Offline : NavRoutes("offline")

    // Login
    data object LogIn : NavRoutes("login")

    // Signup
    data object SignUp : NavRoutes("signup")

    // Main routes
    data object Main : NavRoutes("main") {
        // Around Me
        data object AroundMe : NavRoutes("main/aroundme")

        // Collection
        data object Collection : NavRoutes("main/collection")

        // Community
        data object Community : NavRoutes("main/community")

        // Profile
        data object Profile : NavRoutes("main/profile")

        // Bug report
        data object BugReport : NavRoutes("main/profile/bugreport")

        // Routes for navigation bar
        val navBarRoutes = listOf(
            AroundMe.route,
            Collection.route,
            Community.route,
            Profile.route
        )
    }
}
