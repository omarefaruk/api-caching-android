package com.example.apicachingapplication

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AutoGraph
import androidx.compose.material.icons.filled.Brush
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.apicachingapplication.core.ui.theme.APICachingApplicationTheme
import com.example.apicachingapplication.feature_reading.presentation.Screen
import com.example.apicachingapplication.feature_reading.presentation.quran_reader.SurahDetailScreen
import com.example.apicachingapplication.feature_reading.presentation.quran_surah_list.SurahListScreen
import dagger.hilt.android.AndroidEntryPoint
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LibraryAdd
import androidx.compose.material.icons.filled.LightbulbCircle
import androidx.compose.material.icons.filled.Payments
import androidx.compose.material.icons.filled.PrivacyTip
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material.icons.outlined.AutoGraph
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Download
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.LibraryAdd
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.apicachingapplication.feature_reading.presentation.TextSizeViewModel
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.runtime.rememberCoroutineScope
import com.example.apicachingapplication.feature_reading.presentation.MenuItem
import kotlinx.coroutines.launch
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.ui.platform.LocalUriHandler
import com.example.apicachingapplication.core.ui.rememberPatternBrush
import com.example.apicachingapplication.core.ui.theme.Cream
import com.example.apicachingapplication.core.ui.theme.Gold
import com.example.apicachingapplication.feature_reading.presentation.DrawerBody
import com.example.apicachingapplication.feature_reading.presentation.DrawerBrown
import com.example.apicachingapplication.feature_reading.presentation.DrawerHeader
import com.example.apicachingapplication.feature_reading.presentation.quran_contributors.ContributorScreen

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(
        savedInstanceState: Bundle?
    ) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            APICachingApplicationTheme {
                val navController = rememberNavController()
                var cacheAction by remember { mutableStateOf<() -> Unit>({}) }
                var isCurrentSurahCached by remember { mutableStateOf(false) }
                var cacheAllAction by remember { mutableStateOf<() -> Unit>({}) }
                var isAllSurahsCached by remember { mutableStateOf(false) }
                val textSizeViewModel: TextSizeViewModel = hiltViewModel()
                val textSizeState by textSizeViewModel.textsize
                val uriHandler = LocalUriHandler.current
                val drawerState = rememberDrawerState(DrawerValue.Closed)
                val scope = rememberCoroutineScope()
                val patternBrush = rememberPatternBrush()
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color(0xFFF5EBDD))
                )
                {
                    ModalNavigationDrawer (
                        drawerState = drawerState,
                        drawerContent = {
                            ModalDrawerSheet(
                                drawerContainerColor = DrawerBrown
                            ) {
                                DrawerHeader()
                                DrawerBody(
                                    listOf(
                                        MenuItem(
                                            "creator",
                                            "Creator - Naveed Hafeez",
                                            Icons.Default.LightbulbCircle
                                        ),
                                        MenuItem(
                                            "designer",
                                            "Designer - Bawaqar Haider",
                                            Icons.Default.Brush
                                        ),
                                        MenuItem(
                                            "developer",
                                            "Developer - Omare Faruk",
                                            Icons.Default.Code
                                        ),
                                        MenuItem(
                                            "translation",
                                            "Translation - The Clear Quran® by Dr. Mustafa Khattab",
                                            Icons.Default.Translate
                                        ),
                                        MenuItem(
                                            "privacy",
                                            "Privacy Policy",
                                            Icons.Default.PrivacyTip
                                        ),
                                    ),
                                    onMenuItemClicked = { menuItem ->
                                        Log.d("NavDrawerComposeTutorial", menuItem.title)
                                        scope.launch {
                                            drawerState.close()
                                        }
                                        when(menuItem.id) {
                                            "privacy" -> uriHandler.openUri("https://omarefar.uk/privacy-noble-quran.html")
                                            "translation" -> uriHandler.openUri("https://theclearquran.org")
                                            else -> navController.navigate(Screen.ContributorScreen.route + "/${menuItem.id}")
                                        }
                                    }
                                )
                            }
                        },
                        content = {
                            Scaffold (
                                modifier = Modifier
                                    .fillMaxSize(),
                                containerColor = Color.Transparent,
                                topBar = {
                                    CenterAlignedTopAppBar(
                                        modifier = Modifier.
                                        background(patternBrush),
                                        navigationIcon = {
                                            IconButton(
                                                onClick = { },

                                                ) {
                                                Icon(
                                                    imageVector = Icons.Default.Menu,
                                                    contentDescription = "Open Navigation Drawer",
                                                    tint = Color(0xFFc9d1c7),
                                                    modifier = Modifier
                                                        .size(30.dp)
                                                        .clickable {
                                                            scope.launch {
                                                                drawerState.open()
                                                            }
                                                        }
                                                )
                                            }
                                        },
                                        title = {
                                            Column(
                                                horizontalAlignment = Alignment.CenterHorizontally,
                                            ) {
                                                Text(
                                                    text = "The Noble Quran",
                                                    color = Color(0xFFc9d1c7),
                                                    fontWeight = FontWeight.Bold,
                                                    style = MaterialTheme.typography.headlineLarge
                                                )
                                            }
                                        },
                                        colors = TopAppBarDefaults.mediumTopAppBarColors(
                                            containerColor = Color.Transparent
                                        )
                                    )
                                },

                                bottomBar = {
                                    val backStackEntryState = navController.currentBackStackEntryAsState()
                                    val currentRoute = backStackEntryState.value?.destination?.route

                                    // New bottom bar code, copy and paste  if else code from above for the different nav bars without A.I tomorrow.

                                    NavigationBar(
                                        containerColor = Color.Transparent,
                                        modifier = Modifier.background(patternBrush)
                                    ) {

                                        when (currentRoute) {
                                            Screen.SurahListScreen.route -> {
                                                NavigationBarItem(
                                                    selected = currentRoute == Screen.SurahListScreen.route,
                                                    onClick = {
                                                        navController.popBackStack(Screen.SurahListScreen.route, inclusive = false)
                                                    },
                                                    icon = {
                                                        Icon(
                                                            imageVector = if (currentRoute == Screen.SurahListScreen.route)
                                                                Icons.Filled.Home else Icons.Outlined.Home,
                                                            contentDescription = null
                                                        )
                                                    },
                                                    label = { Text("Home") },
                                                    colors = NavigationBarItemDefaults.colors(
                                                        selectedIconColor = Gold,
                                                        selectedTextColor = Gold,
                                                        unselectedIconColor = Cream.copy(alpha = 0.7f),
                                                        unselectedTextColor = Cream.copy(alpha = 0.7f),
                                                        indicatorColor = Color.Transparent
                                                    )
                                                )

                                                NavigationBarItem(
                                                    selected = currentRoute == Screen.LibraryScreen.route,
                                                    onClick = {
                                                        navController.popBackStack(Screen.LibraryScreen.route, inclusive = false)
                                                    },
                                                    icon = {
                                                        Icon(
                                                            imageVector = if (currentRoute == Screen.LibraryScreen.route)
                                                                Icons.Filled.LibraryAdd else Icons.Outlined.LibraryAdd,
                                                            contentDescription = null
                                                        )
                                                    },
                                                    label = { Text("Library") },
                                                    colors = NavigationBarItemDefaults.colors(
                                                        selectedIconColor = Gold,
                                                        selectedTextColor = Gold,
                                                        unselectedIconColor = Cream.copy(alpha = 0.7f),
                                                        unselectedTextColor = Cream.copy(alpha = 0.7f),
                                                        indicatorColor = Color.Transparent
                                                    )
                                                )

                                                NavigationBarItem(
                                                    selected = currentRoute == Screen.StatsScreen.route,
                                                    onClick = {
                                                        navController.popBackStack(Screen.StatsScreen.route, inclusive = false)
                                                    },
                                                    icon = {
                                                        Icon(
                                                            imageVector = if (currentRoute == Screen.StatsScreen.route)
                                                                Icons.Filled.AutoGraph else Icons.Outlined.AutoGraph,
                                                            contentDescription = null
                                                        )
                                                    },
                                                    label = { Text("Stats") },
                                                    colors = NavigationBarItemDefaults.colors(
                                                        selectedIconColor = Gold,
                                                        selectedTextColor = Gold,
                                                        unselectedIconColor = Cream.copy(alpha = 0.7f),
                                                        unselectedTextColor = Cream.copy(alpha = 0.7f),
                                                        indicatorColor = Color.Transparent
                                                    )
                                                )

                                                NavigationBarItem(
                                                    selected = currentRoute == Screen.SettingsScreen.route,
                                                    onClick = {
                                                        navController.popBackStack(Screen.SettingsScreen.route, inclusive = false)
                                                    },
                                                    icon = {
                                                        Icon(
                                                            imageVector = if (currentRoute == Screen.SettingsScreen.route)
                                                                Icons.Filled.Settings else Icons.Outlined.Settings,
                                                            contentDescription = null
                                                        )
                                                    },
                                                    label = { Text("Setting") },
                                                    colors = NavigationBarItemDefaults.colors(
                                                        selectedIconColor = Gold,
                                                        selectedTextColor = Gold,
                                                        unselectedIconColor = Cream.copy(alpha = 0.7f),
                                                        unselectedTextColor = Cream.copy(alpha = 0.7f),
                                                        indicatorColor = Color.Transparent
                                                    )
                                                )

                                            }

                                            Screen.SurahDetailScreen.route + "/{surahId}" -> {
                                                NavigationBarItem(
                                                    selected = if (currentRoute == Screen.SurahListScreen.route) true else false,
                                                    onClick = {
                                                        navController.popBackStack(Screen.SurahListScreen.route, inclusive = false)
                                                    },
                                                    icon = {
                                                        Icon(
                                                            imageVector = if (currentRoute == Screen.SurahListScreen.route)
                                                                Icons.Filled.Home else Icons.Outlined.Home,
                                                            contentDescription = null
                                                        )
                                                    },
                                                    label = { Text("Home") },
                                                    colors = NavigationBarItemDefaults.colors(
                                                        selectedIconColor = Gold,
                                                        selectedTextColor = Gold,
                                                        unselectedIconColor = Cream.copy(alpha = 0.7f),
                                                        unselectedTextColor = Cream.copy(alpha = 0.7f),
                                                        indicatorColor = Color.Transparent
                                                    )
                                                )

                                            }


                                            Screen.SurahListScreen.route + "/{contributorRole}" -> {

                                            }
                                            else -> {}
                                        }
                                    }

                                }

                            )  { paddingValues  ->
                                NavHost(
                                    modifier = Modifier.padding(paddingValues),
                                    navController = navController,
                                    startDestination = Screen.SurahListScreen.route
                                ) {
                                    composable(
                                        route = Screen.SurahListScreen.route
                                    ) {
                                        SurahListScreen(
                                            navController,
                                            textSize = textSizeState.textSize,
                                            registerAction = { action -> cacheAllAction = action },
                                            onCacheStatusChanged = { cached -> isAllSurahsCached = cached }
                                        )
                                    }
                                    composable(
                                        route = Screen.SurahDetailScreen.route + "/{surahId}"
                                    ) {
                                        SurahDetailScreen(
                                            registerAction = { action -> cacheAction = action },
                                            textSize = textSizeState.textSize,
                                            onCacheStatusChanged = { cached -> isCurrentSurahCached = cached }
                                        )
                                    }
                                    composable(
                                        route = Screen.ContributorScreen.route + "/{contributorRole}"
                                    ) {
                                        ContributorScreen()
                                    }
                                }
                            }
                        }
                    )
                }
            }
        }
    }
}



@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    APICachingApplicationTheme {
        Greeting("Android")
    }
}