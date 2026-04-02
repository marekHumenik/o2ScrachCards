package com.devtechlogix.notesapplication

import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.devtechlogix.notesapplication.api.APIService
import com.devtechlogix.notesapplication.models.ScratchCard
import com.devtechlogix.notesapplication.models.ScratchCardNavType
import com.devtechlogix.notesapplication.ui.theme.NotesApplicationTheme
import com.google.gson.Gson
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    @Inject
    lateinit var apiService: APIService

    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Scaffold(topBar = {
                TopAppBar(
                    title = { Text(text = "List", color = Color.White) },
                    colors = TopAppBarDefaults.smallTopAppBarColors(containerColor = Color.Black)
                )
            }) {
                Box(modifier = Modifier.padding(it)) {
                    App()
                }
            }
        }
    }
}

private const val CARD_ARG = "contributer"

@Composable
fun App() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = PAGES.LIST.name
    ) {
        composable(
            route = PAGES.LIST.name
        ) {
            NotesApplicationTheme {
                ShowScratchCardsList(
                    navToDetail = {
                        val cardUri = Uri.encode(Gson().toJson(it))
                        navController.navigate("${PAGES.DETAIL.name}/$cardUri")
                    }
                )
            }
        }
        composable(
            route = "${PAGES.DETAIL.name}/{contributer}",
            arguments = listOf(navArgument(CARD_ARG) {
                type = ScratchCardNavType()
            })
        ) {
            val cardUri = it.arguments?.getParcelable<ScratchCard>(CARD_ARG)
            ShowDetailPage(
                cardUri!!, navController,
                navAfterClick = {
                    navController.navigate(PAGES.LIST.name)
                }
            )
        }

        composable(
            route = "${PAGES.SCRATCH.name}/{contributer}",
            arguments = listOf(navArgument(CARD_ARG) {
                type = ScratchCardNavType()
            })
        ) {
            val cardUri = it.arguments?.getParcelable<ScratchCard>(CARD_ARG)
            ShowDetailPage(
                cardUri!!, navController,
                navAfterClick = {
                    navController.navigate(PAGES.LIST.name)
                }
            )
        }

        composable(
            route = "${PAGES.ACTIVATION.name}/{contributer}",
            arguments = listOf(navArgument(CARD_ARG) {
                type = ScratchCardNavType()
            })
        ) {
            val contributers = it.arguments?.getParcelable<ScratchCard>(CARD_ARG)
            ShowDetailPage(
                contributers!!, navController,
                navAfterClick = {
                    navController.navigate(PAGES.LIST.name)
                }
            )
        }
    }
}

enum class PAGES {
    LIST,
    DETAIL,
    SCRATCH,
    ACTIVATION,
}
