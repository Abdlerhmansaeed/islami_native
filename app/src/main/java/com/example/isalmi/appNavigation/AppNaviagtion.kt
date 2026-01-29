import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.isalmi.on_boarding.UI.OnBoardingScreen
import com.example.isalmi.ui.layout.AppLayout
import com.example.isalmi.ui.quran_view.quranView

@Composable
fun RootNavigation(startDestination: String = "onboarding") {
    val rootNavController = rememberNavController()

    NavHost(
        navController = rootNavController,
        startDestination = startDestination
    ) {
        composable("onboarding") {
            OnBoardingScreen(navController = rootNavController)
        }

        composable("main_app") {
            AppLayout(
                onItemClick = { suraId ->
                    rootNavController.navigate("quran_view/$suraId")
                }
            )
        }

        composable(
            route = "quran_view/{surahId}",
            arguments = listOf(navArgument("surahId") { type = NavType.IntType })
        ) { backStackEntry ->
            val surahId = backStackEntry.arguments?.getInt("surahId") ?: 1
            quranView()
        }
    }
}


