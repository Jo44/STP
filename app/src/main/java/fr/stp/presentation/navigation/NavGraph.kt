package fr.stp.presentation.navigation

import androidx.activity.compose.BackHandler
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.runtime.Composable
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import fr.stp.domain.platform.ILogger
import fr.stp.presentation.core.main.MainScreen
import fr.stp.presentation.feature.aroundme.AroundMeScreen
import fr.stp.presentation.feature.auth.login.LogInScreen
import fr.stp.presentation.feature.auth.signup.SignUpScreen
import fr.stp.presentation.feature.collection.CollectionScreen
import fr.stp.presentation.feature.community.CommunityScreen
import fr.stp.presentation.feature.offline.OfflineScreen
import fr.stp.presentation.feature.profile.ProfileScreen
import fr.stp.presentation.feature.profile.bugreport.BugReportScreen
import fr.stp.presentation.feature.splash.SplashScreen
import org.koin.compose.koinInject

/**
 * Navigation graph
 *
 * @param navController NavHostController
 *
 * @author Jo44
 * @version 1.0 (24/05/2026)
 * @since 24/05/2026
 */
@Composable
fun NavGraph(
    navController: NavHostController
) {
    val tag = "Nav_Graph"
    val logger = koinInject<ILogger>()

    /**
     * Main screen helper
     */
    fun NavGraphBuilder.mainScreen(
        route: String,
        arguments: List<androidx.navigation.NamedNavArgument> = emptyList(),
        hasBackHandler: Boolean = true,
        content: @Composable (NavBackStackEntry) -> Unit
    ) {
        composable(
            route = route,
            arguments = arguments
        ) { backStackEntry ->
            // Back handler
            if (hasBackHandler) BackHandler { /* No-op */ }
            // Main screen
            MainScreen(
                navController = navController,
                navigateToMainScreen = { targetRoute ->
                    logger.i(
                        tag,
                        "NavBar -> ${
                            targetRoute.split("/").last().replaceFirstChar { it.uppercase() }
                        }"
                    )
                    navController.navigate(targetRoute) {
                        popUpTo(0) { inclusive = true }
                        launchSingleTop = true
                    }
                }
            ) {
                content(backStackEntry)
            }
        }
    }

    /**
     * Navigation host
     */
    NavHost(
        navController = navController,
        startDestination = NavRoutes.Splash.route,
        enterTransition = { fadeIn(tween(250, easing = FastOutSlowInEasing)) },
        exitTransition = { fadeOut(tween(250, easing = FastOutSlowInEasing)) }
    ) {
        // Splash
        composable(route = NavRoutes.Splash.route) {
            SplashScreen(
                onNavigateToAroundMe = {
                    logger.i(tag, "Splash -> AroundMe")
                    navController.navigate("${NavRoutes.Main.AroundMe.route}?showWelcome=true") {
                        popUpTo(NavRoutes.Splash.route) { inclusive = true }
                    }
                },
                onNavigateToOffline = {
                    logger.i(tag, "Splash -> Offline")
                    navController.navigate(NavRoutes.Offline.route) {
                        popUpTo(NavRoutes.Splash.route) { inclusive = true }
                    }
                },
                onNavigateToLogIn = {
                    logger.i(tag, "Splash -> LogIn")
                    navController.navigate(NavRoutes.LogIn.route) {
                        popUpTo(NavRoutes.Splash.route) { inclusive = true }
                    }
                }
            )
        }

        // Offline
        composable(route = NavRoutes.Offline.route) {
            OfflineScreen(
                onNavigateToSplash = {
                    logger.i(tag, "Offline -> Splash")
                    navController.navigate(NavRoutes.Splash.route) {
                        popUpTo(NavRoutes.Offline.route) { inclusive = true }
                    }
                }
            )
        }

        // Login
        composable(route = NavRoutes.LogIn.route) {
            LogInScreen(
                onNavigateToSignUp = {
                    logger.i(tag, "LogIn -> SignUp")
                    navController.navigate(NavRoutes.SignUp.route)
                },
                onNavigateToAroundMe = {
                    logger.i(tag, "LogIn -> AroundMe")
                    navController.navigate("${NavRoutes.Main.AroundMe.route}?showWelcome=true") {
                        popUpTo(NavRoutes.LogIn.route) { inclusive = true }
                    }
                }
            )
        }

        // Signup
        composable(route = NavRoutes.SignUp.route) {
            SignUpScreen(
                onNavigateToAroundMe = {
                    logger.i(tag, "SignUp -> AroundMe")
                    navController.navigate("${NavRoutes.Main.AroundMe.route}?showWelcome=true") {
                        popUpTo(NavRoutes.SignUp.route) { inclusive = true }
                    }
                },
                onNavigateToLogIn = {
                    logger.i(tag, "SignUp -> LogIn")
                    navController.popBackStack()
                }
            )
        }

        // Around Me
        mainScreen(
            route = "${NavRoutes.Main.AroundMe.route}?showWelcome={showWelcome}",
            arguments = listOf(navArgument("showWelcome") {
                type = NavType.BoolType
                defaultValue = false
            })
        ) { backStackEntry ->
            AroundMeScreen(
                onNavigateToLogIn = {
                    logger.i(tag, "AroundMe -> LogIn")
                    navController.navigate(NavRoutes.LogIn.route) {
                        popUpTo(0) { inclusive = true }
                    }
                },
                showWelcome = backStackEntry.arguments?.getBoolean("showWelcome") ?: false
            )
        }

        // Collection
        mainScreen(NavRoutes.Main.Collection.route) {
            CollectionScreen(
                onNavigateToLogIn = {
                    logger.i(tag, "Collection -> LogIn")
                    navController.navigate(NavRoutes.LogIn.route) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }

        // Community
        mainScreen(NavRoutes.Main.Community.route) {
            CommunityScreen(
                onNavigateToLogIn = {
                    logger.i(tag, "Community -> LogIn")
                    navController.navigate(NavRoutes.LogIn.route) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }

        // Profile
        mainScreen(
            route = "${NavRoutes.Main.Profile.route}?showReportSuccess={showReportSuccess}",
            arguments = listOf(navArgument("showReportSuccess") {
                type = NavType.BoolType
                defaultValue = false
            })
        ) { backStackEntry ->
            ProfileScreen(
                onNavigateToBugReport = {
                    logger.i(tag, "Profile -> BugReport")
                    navController.navigate(NavRoutes.Main.BugReport.route) {
                        popUpTo(NavRoutes.Main.Profile.route)
                    }
                },
                onNavigateToLogIn = {
                    logger.i(tag, "Profile -> LogIn")
                    navController.navigate(NavRoutes.LogIn.route) {
                        popUpTo(0) { inclusive = true }
                    }
                },
                showReportSuccess = backStackEntry.arguments?.getBoolean("showReportSuccess")
                    ?: false
            )
        }

        // Bug report
        mainScreen(NavRoutes.Main.BugReport.route, hasBackHandler = false) {
            BugReportScreen(
                onNavigateToAroundMe = {
                    logger.i(tag, "BugReport -> AroundMe")
                    navController.navigate(NavRoutes.Main.AroundMe.route) {
                        popUpTo(0) { inclusive = true }
                        launchSingleTop = true
                    }
                },
                onNavigateToCollection = {
                    logger.i(tag, "BugReport -> Collection")
                    navController.navigate(NavRoutes.Main.Collection.route) {
                        popUpTo(0) { inclusive = true }
                        launchSingleTop = true
                    }
                },
                onNavigateToCommunity = {
                    logger.i(tag, "BugReport -> Community")
                    navController.navigate(NavRoutes.Main.Community.route) {
                        popUpTo(0) { inclusive = true }
                        launchSingleTop = true
                    }
                },
                onNavigateToProfile = { success ->
                    if (success) {
                        logger.i(tag, "BugReport -> Profile (Success)")
                        navController.navigate("${NavRoutes.Main.Profile.route}?showReportSuccess=true") {
                            popUpTo(NavRoutes.Main.Profile.route) { inclusive = true }
                        }
                    } else {
                        logger.i(tag, "BugReport -> Profile (Back)")
                        navController.popBackStack()
                    }
                },
                onNavigateToLogIn = {
                    logger.i(tag, "BugReport -> LogIn")
                    navController.navigate(NavRoutes.LogIn.route) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }
    }
}
