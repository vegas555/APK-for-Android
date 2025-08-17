package com.dubairealty.ai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.dubairealty.ai.ui.screens.chat.LegalChatScreen
import com.dubairealty.ai.ui.screens.search.SearchScreen
import com.dubairealty.ai.ui.theme.DubaiRealtyTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
	override fun onCreate(savedInstanceState: Bundle?) {
		super.onCreate(savedInstanceState)
		setContent {
			DubaiRealtyTheme {
				AppScaffold()
			}
		}
	}
}

private enum class AppDestination(val route: String, val label: String) {
	Search("search", "Поиск"),
	Chat("chat", "Юр. помощник")
}

@Composable
private fun AppScaffold() {
	val navController = rememberNavController()
	val destinations = listOf(AppDestination.Search, AppDestination.Chat)
	val backStackEntry by navController.currentBackStackEntryAsState()
	val currentRoute = backStackEntry?.destination?.route

	Scaffold(
		bottomBar = {
			NavigationBar {
				destinations.forEach { destination ->
					val selected = currentRoute == destination.route
					NavigationBarItem(
						selected = selected,
						onClick = {
							navController.navigate(destination.route) {
								popUpTo(navController.graph.findStartDestination().id) { saveState = true }
								launchSingleTop = true
								restoreState = true
							}
						},
						icon = {
							when (destination) {
								AppDestination.Search -> Icon(Icons.Default.Search, contentDescription = null)
								AppDestination.Chat -> Icon(Icons.Default.Chat, contentDescription = null)
							}
						},
						label = { Text(destination.label) }
					)
				}
			}
		}
	) { padding ->
		NavHost(
			navController = navController,
			startDestination = AppDestination.Search.route,
			modifier = Modifier.padding(padding)
		) {
			composable(AppDestination.Search.route) { SearchScreen(onOpenChat = { navController.navigate(AppDestination.Chat.route) }) }
			composable(AppDestination.Chat.route) { LegalChatScreen() }
		}
	}
}