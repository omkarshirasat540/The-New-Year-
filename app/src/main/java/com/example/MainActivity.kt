package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Mail
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Timer
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Mail
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.AppTab
import com.example.ui.components.AddTimerSheet
import com.example.ui.components.AmbientStarfield
import com.example.ui.components.CelebrationModal
import com.example.ui.components.SparkleBurstOverlay
import com.example.ui.screens.CardsScreen
import com.example.ui.screens.CountdownScreen
import com.example.ui.screens.LetterScreen
import com.example.ui.screens.PromisesScreen
import com.example.ui.theme.BerryRose
import com.example.ui.theme.BlushCanvas
import com.example.ui.theme.DearPilyaTheme
import com.example.ui.theme.MutedRose
import com.example.ui.theme.PeachMist
import com.example.ui.theme.PearlWhite
import com.example.ui.theme.SilkBlush
import com.example.ui.theme.SoftPetalPink
import com.example.viewmodel.KeepsakeUiState
import com.example.viewmodel.KeepsakeViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.light(
                android.graphics.Color.TRANSPARENT,
                android.graphics.Color.TRANSPARENT,
            ),
            navigationBarStyle = SystemBarStyle.light(
                android.graphics.Color.TRANSPARENT,
                android.graphics.Color.TRANSPARENT,
            ),
        )
        setContent {
            DearPilyaTheme {
                DearPilyaApp()
            }
        }
    }
}

private data class NavDestination(
    val tab: AppTab,
    val labelRes: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String,
)

private val appDestinations = listOf(
    NavDestination(
        tab = AppTab.COUNTDOWN,
        labelRes = R.string.nav_countdown,
        selectedIcon = Icons.Rounded.Timer,
        unselectedIcon = Icons.Outlined.Timer,
        testTag = "nav_countdown",
    ),
    NavDestination(
        tab = AppTab.CARDS,
        labelRes = R.string.nav_cards,
        selectedIcon = Icons.Rounded.Mail,
        unselectedIcon = Icons.Outlined.Mail,
        testTag = "nav_cards",
    ),
    NavDestination(
        tab = AppTab.PROMISES,
        labelRes = R.string.nav_promises,
        selectedIcon = Icons.Rounded.Favorite,
        unselectedIcon = Icons.Outlined.FavoriteBorder,
        testTag = "nav_promises",
    ),
    NavDestination(
        tab = AppTab.LETTER,
        labelRes = R.string.nav_letter,
        selectedIcon = Icons.Rounded.MenuBook,
        unselectedIcon = Icons.Outlined.MenuBook,
        testTag = "nav_letter",
    ),
)

@Composable
private fun DearPilyaApp(
    viewModel: KeepsakeViewModel = viewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    BackHandler(
        enabled = uiState.currentTab != AppTab.COUNTDOWN ||
            uiState.isCelebrationVisible ||
            uiState.isAddTimerSheetVisible,
    ) {
        viewModel.navigateBack()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(
                        BlushCanvas,
                        SilkBlush,
                        PeachMist,
                    )
                )
            ),
    ) {
        AmbientStarfield()

        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val useNavRail = maxWidth >= 600.dp

            if (useNavRail) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .windowInsetsPadding(WindowInsets.safeDrawing),
                ) {
                    NavigationRail(
                        containerColor = PearlWhite.copy(alpha = 0.94f),
                        contentColor = MutedRose,
                    ) {
                        appDestinations.forEach { dest ->
                            val selected = uiState.currentTab == dest.tab
                            NavigationRailItem(
                                selected = selected,
                                onClick = { viewModel.selectTab(dest.tab) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                        contentDescription = stringResource(dest.labelRes),
                                    )
                                },
                                label = { Text(stringResource(dest.labelRes)) },
                                modifier = Modifier.testTag(dest.testTag),
                                colors = NavigationRailItemDefaults.colors(
                                    selectedIconColor = BerryRose,
                                    selectedTextColor = BerryRose,
                                    indicatorColor = SoftPetalPink,
                                    unselectedIconColor = MutedRose,
                                    unselectedTextColor = MutedRose,
                                ),
                            )
                        }
                    }
                    ScreenContentHost(
                        uiState = uiState,
                        viewModel = viewModel,
                        modifier = Modifier.weight(1f),
                    )
                }
            } else {
                Scaffold(
                    containerColor = Color.Transparent,
                    contentWindowInsets = WindowInsets.safeDrawing,
                    bottomBar = {
                        NavigationBar(
                            containerColor = PearlWhite.copy(alpha = 0.96f),
                            tonalElevation = 4.dp,
                            windowInsets = WindowInsets.navigationBars,
                        ) {
                            appDestinations.forEach { dest ->
                                val selected = uiState.currentTab == dest.tab
                                NavigationBarItem(
                                    selected = selected,
                                    onClick = { viewModel.selectTab(dest.tab) },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                            contentDescription = stringResource(dest.labelRes),
                                        )
                                    },
                                    label = { Text(stringResource(dest.labelRes)) },
                                    modifier = Modifier.testTag(dest.testTag),
                                    colors = NavigationBarItemDefaults.colors(
                                        selectedIconColor = BerryRose,
                                        selectedTextColor = BerryRose,
                                        indicatorColor = SoftPetalPink,
                                        unselectedIconColor = MutedRose,
                                        unselectedTextColor = MutedRose,
                                    ),
                                )
                            }
                        }
                    },
                ) { innerPadding ->
                    ScreenContentHost(
                        uiState = uiState,
                        viewModel = viewModel,
                        modifier = Modifier.padding(innerPadding),
                    )
                }
            }
        }

        SparkleBurstOverlay(triggerToken = uiState.sparklerOverlayToken)

        if (uiState.isAddTimerSheetVisible) {
            AddTimerSheet(
                onSave = viewModel::addCustomTimer,
                onDismiss = viewModel::dismissAddTimerSheet,
            )
        }

        if (uiState.isCelebrationVisible) {
            CelebrationModal(
                yearNumber = uiState.targetYearNumber,
                burstToken = uiState.celebrationBurstToken,
                onMoreFireworks = viewModel::triggerMoreFireworks,
                onDismiss = viewModel::dismissCelebration,
            )
        }
    }
}

@Composable
private fun ScreenContentHost(
    uiState: KeepsakeUiState,
    viewModel: KeepsakeViewModel,
    modifier: Modifier = Modifier,
) {
    AnimatedContent(
        targetState = uiState.currentTab,
        transitionSpec = { fadeIn() togetherWith fadeOut() },
        modifier = modifier.fillMaxSize(),
        label = "tab_content_transition",
    ) { tab ->
        when (tab) {
            AppTab.COUNTDOWN -> CountdownScreen(
                uiState = uiState,
                onCelebrateClick = viewModel::showCelebration,
                onAddTimerClick = viewModel::showAddTimerSheet,
                onDeleteTimerClick = viewModel::deleteCustomTimer,
                onOpenCardsTab = { viewModel.selectTab(AppTab.CARDS) },
            )
            AppTab.CARDS -> CardsScreen(
                uiState = uiState,
                onFilterChange = viewModel::setCardFilter,
                onToggleFlip = viewModel::toggleCardFlip,
                onToggleFavorite = viewModel::toggleFavoriteCard,
                onSendHug = viewModel::sendHug,
            )
            AppTab.PROMISES -> PromisesScreen(
                uiState = uiState,
                onPickNote = viewModel::pickRandomJoyNote,
                onPulseMeter = viewModel::pulseHeartMeter,
            )
            AppTab.LETTER -> LetterScreen(
                uiState = uiState,
                onUnsealLetter = viewModel::unsealLetter,
                onLightSparkler = viewModel::triggerSparklerOverlay,
                onAddWish = viewModel::addWish,
                onToggleWish = viewModel::toggleWishCompleted,
                onDeleteWish = viewModel::deleteWish,
            )
        }
    }
}
