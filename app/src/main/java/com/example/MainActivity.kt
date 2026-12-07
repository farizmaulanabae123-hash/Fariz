package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Brush
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Brush
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.credentials.CredentialManager
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.data.DrawingRepository
import com.example.data.PremiumAiGenerator
import com.example.firebase.configureAppCheck
import com.example.model.DifficultyMode
import com.example.model.UserCanvasStroke
import com.example.ui.auth.AuthScreen
import com.example.ui.auth.signOut
import com.example.ui.screens.ExploreScreen
import com.example.ui.screens.FavoritesScreen
import com.example.ui.screens.PremiumAiScreen
import com.example.ui.screens.TutorialPlayerScreen
import com.example.ui.theme.DrawingRizzTheme
import com.example.viewmodel.DataUiState
import com.example.viewmodel.StudioViewModel
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestore

private const val ROUTE_EXPLORE = "explore"
private const val ROUTE_PREMIUM = "premium"
private const val ROUTE_FAVORITES = "favorites"
private const val ROUTE_PLAYER = "player/{tutorialId}/{modeName}"

private data class TopTabItem(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // STEP 1: Configure App Check with launch intent before any UI, ViewModels, or Firebase operations
        configureAppCheck(this, intent)

        enableEdgeToEdge()
        setContent {
            DrawingRizzTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation()
                }
            }
        }
    }
}

@Composable
fun AppNavigation() {
    var currentUser by remember { mutableStateOf(Firebase.auth.currentUser) }

    DisposableEffect(Unit) {
        val listener = FirebaseAuth.AuthStateListener { auth ->
            currentUser = auth.currentUser
        }
        Firebase.auth.addAuthStateListener(listener)
        onDispose { Firebase.auth.removeAuthStateListener(listener) }
    }

    val user = currentUser
    if (user == null) {
        AuthScreen(
            onAuthSuccess = {
                currentUser = Firebase.auth.currentUser
            }
        )
    } else {
        val uid = user.uid
        key(uid) {
            DrawingRizzStudioHost(currentUserId = uid)
        }
    }
}

@Composable
private fun DrawingRizzStudioHost(currentUserId: String) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val credentialManager = remember { CredentialManager.create(context) }

    val viewModel: StudioViewModel = viewModel(
        key = currentUserId,
        factory = viewModelFactory {
            initializer {
                val app = checkNotNull(this[APPLICATION_KEY]) {
                    "APPLICATION_KEY missing from CreationExtras"
                }
                val databaseId = app.getString(R.string.firestore_database_id)
                val db = FirebaseFirestore.getInstance(databaseId)
                StudioViewModel(
                    repository = DrawingRepository(db),
                    aiGenerator = PremiumAiGenerator(),
                    currentUserId = currentUserId
                )
            }
        }
    )

    val dashboardState by viewModel.dashboardState.collectAsStateWithLifecycle()
    val selectedCategory by viewModel.selectedCategory.collectAsStateWithLifecycle()
    val selectedMode by viewModel.selectedMode.collectAsStateWithLifecycle()
    val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()
    val aiState by viewModel.aiState.collectAsStateWithLifecycle()
    val selectedImageUri by viewModel.selectedImageUri.collectAsStateWithLifecycle()
    val customImageUris by viewModel.customImageUris.collectAsStateWithLifecycle()
    val statusMessage by viewModel.statusMessage.collectAsStateWithLifecycle()

    val snackbarHostState = remember { SnackbarHostState() }
    LaunchedEffect(statusMessage) {
        val msg = statusMessage
        if (!msg.isNullOrBlank()) {
            snackbarHostState.showSnackbar(msg)
            viewModel.clearStatusMessage()
        }
    }

    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    val showBottomNav = currentRoute != ROUTE_PLAYER

    var pendingInitialStrokes by remember { mutableStateOf<List<UserCanvasStroke>>(emptyList()) }

    val tabs = listOf(
        TopTabItem(
            route = ROUTE_EXPLORE,
            label = stringResource(R.string.nav_explore),
            selectedIcon = Icons.Filled.Brush,
            unselectedIcon = Icons.Outlined.Brush
        ),
        TopTabItem(
            route = ROUTE_PREMIUM,
            label = stringResource(R.string.nav_premium),
            selectedIcon = Icons.Filled.AutoAwesome,
            unselectedIcon = Icons.Outlined.AutoAwesome
        ),
        TopTabItem(
            route = ROUTE_FAVORITES,
            label = stringResource(R.string.nav_favorites),
            selectedIcon = Icons.Filled.Favorite,
            unselectedIcon = Icons.Outlined.FavoriteBorder
        )
    )

    val navigateToTab: (String) -> Unit = { route ->
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useRail = maxWidth >= 640.dp

        Scaffold(
            snackbarHost = { SnackbarHost(snackbarHostState) },
            contentWindowInsets = WindowInsets(0, 0, 0, 0),
            bottomBar = {
                if (showBottomNav && !useRail) {
                    NavigationBar {
                        tabs.forEach { tab ->
                            val selected = currentRoute == tab.route
                            NavigationBarItem(
                                selected = selected,
                                onClick = { navigateToTab(tab.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = tab.label
                                    )
                                },
                                label = { Text(tab.label) }
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .statusBarsPadding()
            ) {
                if (showBottomNav && useRail) {
                    NavigationRail {
                        tabs.forEach { tab ->
                            val selected = currentRoute == tab.route
                            NavigationRailItem(
                                selected = selected,
                                onClick = { navigateToTab(tab.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = tab.label
                                    )
                                },
                                label = { Text(tab.label) }
                            )
                        }
                    }
                }

                when (val state = dashboardState) {
                    is DataUiState.Loading -> {
                        Column(
                            modifier = Modifier.fillMaxSize(),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = androidx.compose.foundation.layout.Arrangement.Center
                        ) {
                            CircularProgressIndicator()
                            Text(
                                text = "Menyiapkan studio menggambar...",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(top = 12.dp)
                            )
                        }
                    }

                    is DataUiState.Error -> {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = androidx.compose.foundation.layout.Arrangement.Center
                        ) {
                            Text(
                                text = "Terjadi Kendala Studio",
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.error
                            )
                            Text(
                                text = state.message,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(top = 8.dp)
                            )
                        }
                    }

                    is DataUiState.Success -> {
                        val data = state.data
                        val favoriteIds = remember(data.favorites) {
                            data.favorites.map { it.tutorialId }.toSet()
                        }

                        NavHost(
                            navController = navController,
                            startDestination = ROUTE_EXPLORE,
                            modifier = Modifier.fillMaxSize()
                        ) {
                            composable(ROUTE_EXPLORE) {
                                ExploreScreen(
                                    profile = data.profile,
                                    favoriteIds = favoriteIds,
                                    customTutorials = data.customTutorials,
                                    selectedCategory = selectedCategory,
                                    selectedMode = selectedMode,
                                    searchQuery = searchQuery,
                                    onSelectCategory = viewModel::selectCategory,
                                    onSelectMode = viewModel::selectMode,
                                    onSearchChange = viewModel::updateSearchQuery,
                                    onOpenTutorial = { tutorial, mode ->
                                        pendingInitialStrokes = emptyList()
                                        navController.navigate("player/${tutorial.id}/${mode.name}")
                                    },
                                    onToggleFavorite = viewModel::toggleFavorite,
                                    onOpenPremium = { navigateToTab(ROUTE_PREMIUM) },
                                    onSignOutClick = {
                                        signOut(credentialManager, scope)
                                    }
                                )
                            }

                            composable(ROUTE_PREMIUM) {
                                PremiumAiScreen(
                                    isPremiumActive = data.profile?.premiumActive == true,
                                    selectedImageUri = selectedImageUri,
                                    aiState = aiState,
                                    customTutorials = data.customTutorials,
                                    onActivatePremium = { viewModel.activatePremium(true) },
                                    onPhotoPicked = viewModel::onPhotoPicked,
                                    onGenerateTutorial = { mode ->
                                        viewModel.generateTutorialFromPickedPhoto(context, mode)
                                    },
                                    onOpenTutorial = { tutorial, mode ->
                                        pendingInitialStrokes = emptyList()
                                        navController.navigate("player/${tutorial.id}/${mode.name}")
                                    },
                                    onDeleteCustomTutorial = viewModel::deleteCustomTutorial
                                )
                            }

                            composable(ROUTE_FAVORITES) {
                                FavoritesScreen(
                                    favorites = data.favorites,
                                    savedDrawings = data.savedDrawings,
                                    customTutorials = data.customTutorials,
                                    resolveTutorial = viewModel::resolveTutorial,
                                    onOpenTutorial = { tutorial, mode ->
                                        pendingInitialStrokes = emptyList()
                                        navController.navigate("player/${tutorial.id}/${mode.name}")
                                    },
                                    onResumeSavedDrawing = { tutorial, savedDoc ->
                                        pendingInitialStrokes = savedDoc.toUserCanvasStrokes()
                                        val mode = DifficultyMode.fromRaw(savedDoc.difficultyMode)
                                        navController.navigate("player/${tutorial.id}/${mode.name}")
                                    },
                                    onRemoveFavorite = { tutorial, mode ->
                                        viewModel.toggleFavorite(tutorial, mode, currentlyFavorite = true)
                                    },
                                    onDeleteSavedDrawing = viewModel::deleteSavedDrawing
                                )
                            }

                            composable(
                                route = ROUTE_PLAYER,
                                arguments = listOf(
                                    navArgument("tutorialId") { type = NavType.StringType },
                                    navArgument("modeName") { type = NavType.StringType }
                                )
                            ) { backStackEntry ->
                                val tutId = backStackEntry.arguments?.getString("tutorialId").orEmpty()
                                val modeName = backStackEntry.arguments?.getString("modeName")
                                val mode = DifficultyMode.fromRaw(modeName)
                                val tutorial = viewModel.resolveTutorial(tutId, data.customTutorials)
                                if (tutorial == null) {
                                    LaunchedEffect(Unit) {
                                        navController.popBackStack()
                                    }
                                } else {
                                    val isFav = favoriteIds.contains(tutorial.id)
                                    TutorialPlayerScreen(
                                        tutorial = tutorial,
                                        initialMode = mode,
                                        initialStrokes = pendingInitialStrokes,
                                        isFavorite = isFav,
                                        referencePhotoUri = customImageUris[tutorial.id],
                                        onBack = { navController.popBackStack() },
                                        onToggleFavorite = { activeMode ->
                                            viewModel.toggleFavorite(tutorial, activeMode, isFav)
                                        },
                                        onSaveDrawing = { activeMode, completedSteps, strokes ->
                                            viewModel.saveDrawing(tutorial, activeMode, completedSteps, strokes)
                                        }
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
