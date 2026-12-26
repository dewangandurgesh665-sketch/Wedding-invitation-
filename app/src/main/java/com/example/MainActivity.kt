package com.example

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.InvitationSection
import com.example.data.WeddingConfig
import com.example.ui.components.EventDetailModal
import com.example.ui.components.FloatingBottomNavPill
import com.example.ui.components.FloatingMusicButton
import com.example.ui.components.FloatingPetalsOverlay
import com.example.ui.components.GalleryLightboxModal
import com.example.ui.components.RsvpConfirmationModal
import com.example.ui.components.RsvpPreviewModal
import com.example.ui.sections.CoupleSection
import com.example.ui.sections.EventsSection
import com.example.ui.sections.FamilySection
import com.example.ui.sections.GallerySection
import com.example.ui.sections.HeroSection
import com.example.ui.sections.OpeningCurtainOverlay
import com.example.ui.sections.RsvpSection
import com.example.ui.sections.SaveTheDateSection
import com.example.ui.sections.VenueSection
import com.example.ui.theme.BlushPetal
import com.example.ui.theme.IvoryCanvas
import com.example.ui.theme.LavenderSilk
import com.example.ui.theme.WarmCream
import com.example.ui.theme.WeddingInvitationTheme
import com.example.viewmodel.InvitationViewModel
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {

    private val viewModel: InvitationViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            WeddingInvitationTheme {
                WeddingInvitationApp(viewModel = viewModel)
            }
        }
    }
}

@Composable
private fun WeddingInvitationApp(viewModel: InvitationViewModel) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val coroutineScope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }
    val listState = rememberLazyListState()

    val isCurtainOpen by viewModel.isCurtainOpen.collectAsStateWithLifecycle()
    val isMusicPlaying by viewModel.isMusicPlaying.collectAsStateWithLifecycle()
    val countdown by viewModel.countdown.collectAsStateWithLifecycle()
    val selectedEvent by viewModel.selectedEvent.collectAsStateWithLifecycle()
    val lightboxIndex by viewModel.lightboxIndex.collectAsStateWithLifecycle()
    val rsvpState by viewModel.rsvpState.collectAsStateWithLifecycle()

    val nameRequiredMsg = context.getString(R.string.msg_rsvp_name_required)
    val noBrowserMsg = context.getString(R.string.msg_no_browser)

    // Pause / resume ambient instrumental audio cleanly with app lifecycle
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            when (event) {
                Lifecycle.Event.ON_PAUSE -> viewModel.onAppBackground()
                Lifecycle.Event.ON_RESUME -> viewModel.onAppForeground()
                else -> Unit
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }

    // Intercept system back button when any modal is open
    BackHandler(enabled = viewModel.hasOpenModal()) {
        viewModel.dismissTopModal()
    }

    fun openExternalUrl(url: String) {
        try {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            context.startActivity(intent)
        } catch (_: ActivityNotFoundException) {
            coroutineScope.launch { snackbarHostState.showSnackbar(noBrowserMsg) }
        }
    }

    val activeSection by remember {
        derivedStateOf {
            val firstIdx = listState.firstVisibleItemIndex
            InvitationSection.entries.firstOrNull { it.itemIndex == firstIdx }
                ?: InvitationSection.HOME
        }
    }

    val isSaveDateVisible by remember {
        derivedStateOf {
            listState.layoutInfo.visibleItemsInfo.any { it.index == InvitationSection.DATE.itemIndex }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        IvoryCanvas,
                        BlushPetal.copy(alpha = 0.25f),
                        WarmCream,
                        LavenderSilk.copy(alpha = 0.25f),
                        IvoryCanvas,
                    ),
                ),
            ),
    ) {
        // Soft continuous floating rose, lavender & marigold petals across background
        FloatingPetalsOverlay(petalCount = 16)

        // Centered mobile-first luxury card scroll canvas (graceful on phones & tablets)
        LazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.safeDrawing),
            horizontalAlignment = Alignment.CenterHorizontally,
            contentPadding = PaddingValues(top = 56.dp, bottom = 24.dp),
        ) {
            item(key = "home") {
                SectionReveal(isCurtainOpen = isCurtainOpen, delayMs = 150) {
                    HeroSection(modifier = Modifier.widthIn(max = 600.dp))
                }
            }

            item(key = "couple") {
                SectionReveal(isCurtainOpen = isCurtainOpen, delayMs = 260) {
                    CoupleSection(modifier = Modifier.widthIn(max = 600.dp))
                }
            }

            item(key = "date") {
                SectionReveal(isCurtainOpen = isCurtainOpen, delayMs = 100) {
                    SaveTheDateSection(
                        countdown = countdown,
                        isVisibleInViewport = isCurtainOpen && isSaveDateVisible,
                        onAddToGoogleCalendar = {
                            openExternalUrl(WeddingConfig.googleCalendarEventUrl())
                        },
                        modifier = Modifier.widthIn(max = 600.dp),
                    )
                }
            }

            item(key = "events") {
                SectionReveal(isCurtainOpen = isCurtainOpen, delayMs = 100) {
                    EventsSection(
                        events = WeddingConfig.events,
                        onEventClick = { viewModel.selectEvent(it) },
                        modifier = Modifier.widthIn(max = 600.dp),
                    )
                }
            }

            item(key = "family") {
                SectionReveal(isCurtainOpen = isCurtainOpen, delayMs = 100) {
                    FamilySection(modifier = Modifier.widthIn(max = 600.dp))
                }
            }

            item(key = "gallery") {
                SectionReveal(isCurtainOpen = isCurtainOpen, delayMs = 100) {
                    GallerySection(
                        items = WeddingConfig.galleryItems,
                        onPhotoClick = { viewModel.openLightbox(it) },
                        modifier = Modifier.widthIn(max = 600.dp),
                    )
                }
            }

            item(key = "venue") {
                SectionReveal(isCurtainOpen = isCurtainOpen, delayMs = 100) {
                    VenueSection(
                        onViewOnMaps = {
                            openExternalUrl(WeddingConfig.googleMapsSearchUrl())
                        },
                        onGetDirections = {
                            openExternalUrl(WeddingConfig.googleMapsDirectionsUrl())
                        },
                        modifier = Modifier.widthIn(max = 600.dp),
                    )
                }
            }

            item(key = "rsvp") {
                SectionReveal(isCurtainOpen = isCurtainOpen, delayMs = 100) {
                    RsvpSection(
                        state = rsvpState,
                        events = WeddingConfig.events,
                        onNameChange = viewModel::updateRsvpName,
                        onMobileChange = viewModel::updateRsvpMobile,
                        onAttendanceChange = viewModel::updateAttendance,
                        onToggleEvent = viewModel::toggleRsvpEvent,
                        onWishesChange = viewModel::updateRsvpWishes,
                        onPreviewClick = { viewModel.requestPreviewRsvp(nameRequiredMsg) },
                        onConfirmClick = { viewModel.requestConfirmRsvp(nameRequiredMsg) },
                        modifier = Modifier.widthIn(max = 600.dp),
                    )
                }
            }
        }

        // Top-right floating music toggle (visible after curtain opens)
        AnimatedVisibility(
            visible = isCurtainOpen,
            enter = fadeIn(tween(500)),
            modifier = Modifier
                .align(Alignment.TopEnd)
                .windowInsetsPadding(WindowInsets.safeDrawing)
                .padding(top = 8.dp, end = 14.dp),
        ) {
            FloatingMusicButton(
                isPlaying = isMusicPlaying,
                onToggle = viewModel::toggleMusic,
            )
        }

        // Floating glassmorphic bottom navigation pill
        AnimatedVisibility(
            visible = isCurtainOpen,
            enter = fadeIn(tween(550)) + slideInVertically(tween(550)) { it / 2 },
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .navigationBarsPadding()
                .padding(bottom = 12.dp),
        ) {
            FloatingBottomNavPill(
                activeSection = activeSection,
                onSectionClick = { section ->
                    coroutineScope.launch {
                        listState.animateScrollToItem(section.itemIndex)
                    }
                },
            )
        }

        // Snackbar host positioned above bottom navigation pill
        SnackbarHost(
            hostState = snackbarHostState,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .navigationBarsPadding()
                .padding(bottom = 72.dp, start = 16.dp, end = 16.dp),
        )

        // Full-screen silk opening curtain reveal
        OpeningCurtainOverlay(
            isOpen = isCurtainOpen,
            onOpenInvitation = { viewModel.openInvitation(startMusic = true) },
            onSkip = { viewModel.openInvitation(startMusic = false) },
        )

        // Interactive Modals
        selectedEvent?.let { event ->
            EventDetailModal(
                event = event,
                onDismiss = { viewModel.selectEvent(null) },
            )
        }

        lightboxIndex?.let { index ->
            val item = WeddingConfig.galleryItems[index]
            GalleryLightboxModal(
                item = item,
                currentIndex = index,
                totalCount = WeddingConfig.galleryItems.size,
                onPrevious = viewModel::previousLightboxPhoto,
                onNext = viewModel::nextLightboxPhoto,
                onDismiss = viewModel::closeLightbox,
            )
        }

        if (rsvpState.showPreviewModal) {
            RsvpPreviewModal(
                state = rsvpState,
                events = WeddingConfig.events,
                onConfirm = { viewModel.requestConfirmRsvp(nameRequiredMsg) },
                onDismiss = viewModel::dismissRsvpPreview,
            )
        }

        if (rsvpState.showConfirmedModal) {
            RsvpConfirmationModal(
                guestName = rsvpState.fullName,
                attendance = rsvpState.attendance,
                onDismiss = viewModel::dismissRsvpConfirmed,
            )
        }
    }
}

@Composable
private fun SectionReveal(
    isCurtainOpen: Boolean,
    delayMs: Int,
    content: @Composable () -> Unit,
) {
    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(isCurtainOpen) {
        if (isCurtainOpen) visible = true
    }
    AnimatedVisibility(
        visible = visible,
        enter = fadeIn(animationSpec = tween(durationMillis = 650, delayMillis = delayMs)) +
            slideInVertically(animationSpec = tween(durationMillis = 650, delayMillis = delayMs)) { it / 14 },
        modifier = Modifier.fillMaxWidth(),
    ) {
        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center,
        ) {
            content()
        }
    }
}
