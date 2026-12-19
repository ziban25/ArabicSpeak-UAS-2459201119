package com.example.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.ui.components.BottomNavTab
import com.example.ui.screens.DaftarHurufScreen
import com.example.ui.screens.DaftarKategoriScreen
import com.example.ui.screens.DaftarKosakataScreen
import com.example.ui.screens.DashboardScreen
import com.example.ui.screens.DetailHurufScreen
import com.example.ui.screens.DetailKosakataScreen
import com.example.ui.screens.HasilKuisScreen
import com.example.ui.screens.IstirahatScreen
import com.example.ui.screens.KuisMenuScreen
import com.example.ui.screens.KuisScreen
import com.example.ui.screens.LatihanScreen
import com.example.ui.screens.LoginScreen
import com.example.ui.screens.MenuBelajarScreen
import com.example.ui.screens.PanelOrangTuaScreen
import com.example.ui.screens.ProfilScreen
import com.example.ui.screens.ProgresScreen
import com.example.ui.screens.RegisterScreen
import com.example.ui.screens.SplashScreen
import com.example.utils.Constants
import com.example.viewmodel.ArabicSpeakViewModel

object Routes {
    const val SPLASH = "splash"
    const val LOGIN = "login"
    const val REGISTER = "register"
    const val DASHBOARD = "dashboard"
    const val MENU_BELAJAR = "menu_belajar"
    const val DAFTAR_HURUF = "daftar_huruf"
    const val DETAIL_HURUF = "detail_huruf/{hurufId}"
    const val KATEGORI_BELAJAR = "kategori_belajar"
    const val KATEGORI_LATIHAN = "kategori_latihan"
    const val DAFTAR_KOSAKATA = "daftar_kosakata/{materiId}/{mode}"
    const val DETAIL_KOSAKATA = "detail_kosakata/{kosakataId}"
    const val LATIHAN = "latihan"
    const val KUIS_MENU = "kuis_menu"
    const val KUIS = "kuis"
    const val HASIL_KUIS = "hasil_kuis"
    const val PROGRES = "progres"
    const val PROFIL = "profil"
    const val PANEL_ORANG_TUA = "panel_orang_tua"

    fun detailHuruf(id: Int) = "detail_huruf/$id"
    fun daftarKosakata(materiId: Int, mode: String) = "daftar_kosakata/$materiId/$mode"
    fun detailKosakata(id: Int) = "detail_kosakata/$id"
}

@Composable
fun ArabicSpeakApp(
    viewModel: ArabicSpeakViewModel,
    navController: NavHostController = rememberNavController()
) {
    val isBreakLocked by viewModel.isBreakLocked.collectAsStateWithLifecycle()
    val currentUserId by viewModel.currentUserId.collectAsStateWithLifecycle()

    val onBottomTabSelected: (BottomNavTab) -> Unit = { tab ->
        val target = when (tab) {
            BottomNavTab.BERANDA -> Routes.DASHBOARD
            BottomNavTab.BELAJAR -> Routes.MENU_BELAJAR
            BottomNavTab.LATIHAN -> Routes.KATEGORI_LATIHAN
            BottomNavTab.PROGRES -> Routes.PROGRES
        }
        navController.navigate(target) {
            popUpTo(Routes.DASHBOARD) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        NavHost(
            navController = navController,
            startDestination = Routes.SPLASH
        ) {
            composable(Routes.SPLASH) {
                SplashScreen(
                    viewModel = viewModel,
                    onNavigateToLogin = {
                        navController.navigate(Routes.LOGIN) {
                            popUpTo(Routes.SPLASH) { inclusive = true }
                        }
                    },
                    onNavigateToDashboard = {
                        navController.navigate(Routes.DASHBOARD) {
                            popUpTo(Routes.SPLASH) { inclusive = true }
                        }
                    }
                )
            }

            composable(Routes.LOGIN) {
                LoginScreen(
                    viewModel = viewModel,
                    onLoginSuccess = {
                        navController.navigate(Routes.DASHBOARD) {
                            popUpTo(Routes.LOGIN) { inclusive = true }
                        }
                    },
                    onNavigateToRegister = {
                        navController.navigate(Routes.REGISTER)
                    }
                )
            }

            composable(Routes.REGISTER) {
                RegisterScreen(
                    viewModel = viewModel,
                    onBack = { navController.popBackStack() },
                    onRegisterSuccess = {
                        navController.navigate(Routes.DASHBOARD) {
                            popUpTo(Routes.LOGIN) { inclusive = true }
                        }
                    }
                )
            }

            composable(Routes.DASHBOARD) {
                DashboardScreen(
                    viewModel = viewModel,
                    onOpenBelajar = { navController.navigate(Routes.MENU_BELAJAR) },
                    onOpenLatihan = { navController.navigate(Routes.KATEGORI_LATIHAN) },
                    onOpenPermainan = { navController.navigate(Routes.KUIS_MENU) },
                    onOpenProgres = { navController.navigate(Routes.PROGRES) },
                    onOpenProfil = { navController.navigate(Routes.PROFIL) },
                    onBottomTabSelected = onBottomTabSelected
                )
            }

            composable(Routes.MENU_BELAJAR) {
                MenuBelajarScreen(
                    onBack = { navController.popBackStack() },
                    onOpenHuruf = { navController.navigate(Routes.DAFTAR_HURUF) },
                    onOpenKosakata = { navController.navigate(Routes.KATEGORI_BELAJAR) },
                    onBottomTabSelected = onBottomTabSelected
                )
            }

            composable(Routes.DAFTAR_HURUF) {
                DaftarHurufScreen(
                    viewModel = viewModel,
                    onBack = { navController.popBackStack() },
                    onSelectHuruf = { hurufId ->
                        navController.navigate(Routes.detailHuruf(hurufId))
                    }
                )
            }

            composable(
                route = Routes.DETAIL_HURUF,
                arguments = listOf(navArgument("hurufId") { type = NavType.IntType })
            ) { backStackEntry ->
                val hurufId = backStackEntry.arguments?.getInt("hurufId") ?: 1
                DetailHurufScreen(
                    viewModel = viewModel,
                    hurufId = hurufId,
                    onBack = { navController.popBackStack() },
                    onNavigateHuruf = { nextId ->
                        navController.navigate(Routes.detailHuruf(nextId)) {
                            popUpTo(Routes.DETAIL_HURUF) { inclusive = true }
                        }
                    },
                    onPracticeHuruf = { huruf ->
                        viewModel.setupLatihanHuruf(huruf)
                        navController.navigate(Routes.LATIHAN)
                    }
                )
            }

            composable(Routes.KATEGORI_BELAJAR) {
                DaftarKategoriScreen(
                    viewModel = viewModel,
                    mode = Constants.MODE_BELAJAR,
                    onBack = { navController.popBackStack() },
                    onSelectKategori = { materiId ->
                        navController.navigate(Routes.daftarKosakata(materiId, Constants.MODE_BELAJAR))
                    },
                    onBottomTabSelected = onBottomTabSelected
                )
            }

            composable(Routes.KATEGORI_LATIHAN) {
                DaftarKategoriScreen(
                    viewModel = viewModel,
                    mode = Constants.MODE_LATIHAN,
                    onBack = { navController.popBackStack() },
                    onSelectKategori = { materiId ->
                        navController.navigate(Routes.daftarKosakata(materiId, Constants.MODE_LATIHAN))
                    },
                    onBottomTabSelected = onBottomTabSelected
                )
            }

            composable(
                route = Routes.DAFTAR_KOSAKATA,
                arguments = listOf(
                    navArgument("materiId") { type = NavType.IntType },
                    navArgument("mode") { type = NavType.StringType }
                )
            ) { backStackEntry ->
                val materiId = backStackEntry.arguments?.getInt("materiId") ?: 2
                val mode = backStackEntry.arguments?.getString("mode") ?: Constants.MODE_BELAJAR
                DaftarKosakataScreen(
                    viewModel = viewModel,
                    materiId = materiId,
                    mode = mode,
                    onBack = { navController.popBackStack() },
                    onSelectKosakata = { word ->
                        if (mode == Constants.MODE_LATIHAN) {
                            viewModel.setupLatihanKosakata(word)
                            navController.navigate(Routes.LATIHAN)
                        } else {
                            navController.navigate(Routes.detailKosakata(word.id))
                        }
                    }
                )
            }

            composable(
                route = Routes.DETAIL_KOSAKATA,
                arguments = listOf(navArgument("kosakataId") { type = NavType.IntType })
            ) { backStackEntry ->
                val kosakataId = backStackEntry.arguments?.getInt("kosakataId") ?: 1
                DetailKosakataScreen(
                    viewModel = viewModel,
                    kosakataId = kosakataId,
                    onBack = { navController.popBackStack() },
                    onNavigateWord = { nextId ->
                        navController.navigate(Routes.detailKosakata(nextId)) {
                            popUpTo(Routes.DETAIL_KOSAKATA) { inclusive = true }
                        }
                    },
                    onPracticeWord = { word ->
                        viewModel.setupLatihanKosakata(word)
                        navController.navigate(Routes.LATIHAN)
                    }
                )
            }

            composable(Routes.LATIHAN) {
                LatihanScreen(
                    viewModel = viewModel,
                    onBack = { navController.popBackStack() }
                )
            }

            composable(Routes.KUIS_MENU) {
                KuisMenuScreen(
                    viewModel = viewModel,
                    onBack = { navController.popBackStack() },
                    onStartQuiz = { navController.navigate(Routes.KUIS) }
                )
            }

            composable(Routes.KUIS) {
                KuisScreen(
                    viewModel = viewModel,
                    onBack = { navController.popBackStack() },
                    onQuizFinished = {
                        navController.navigate(Routes.HASIL_KUIS) {
                            popUpTo(Routes.KUIS) { inclusive = true }
                        }
                    }
                )
            }

            composable(Routes.HASIL_KUIS) {
                HasilKuisScreen(
                    viewModel = viewModel,
                    onRetryQuiz = {
                        navController.navigate(Routes.KUIS) {
                            popUpTo(Routes.HASIL_KUIS) { inclusive = true }
                        }
                    },
                    onBackHome = {
                        navController.navigate(Routes.DASHBOARD) {
                            popUpTo(Routes.DASHBOARD) { inclusive = false }
                            launchSingleTop = true
                        }
                    }
                )
            }

            composable(Routes.PROGRES) {
                ProgresScreen(
                    viewModel = viewModel,
                    onBack = { navController.popBackStack() },
                    onBottomTabSelected = onBottomTabSelected
                )
            }

            composable(Routes.PROFIL) {
                ProfilScreen(
                    viewModel = viewModel,
                    onBack = { navController.popBackStack() },
                    onOpenParentPanel = { navController.navigate(Routes.PANEL_ORANG_TUA) },
                    onLoggedOut = {
                        navController.navigate(Routes.LOGIN) {
                            popUpTo(navController.graph.id) { inclusive = true }
                        }
                    }
                )
            }

            composable(Routes.PANEL_ORANG_TUA) {
                PanelOrangTuaScreen(
                    viewModel = viewModel,
                    onBack = { navController.popBackStack() }
                )
            }
        }

        if (currentUserId > 0 && isBreakLocked) {
            IstirahatScreen(viewModel = viewModel)
        }
    }
}
