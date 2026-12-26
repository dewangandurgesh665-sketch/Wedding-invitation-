package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowLeft
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.R
import com.example.data.AttendanceOption
import com.example.data.GalleryItem
import com.example.data.RsvpState
import com.example.data.WeddingConfig
import com.example.data.WeddingEvent
import com.example.ui.sections.eventSymbolIcon
import com.example.ui.theme.AntiqueGold
import com.example.ui.theme.BlushDeep
import com.example.ui.theme.BlushPetal
import com.example.ui.theme.CardIvory
import com.example.ui.theme.ChampagneGold
import com.example.ui.theme.DevanagariSubStyle
import com.example.ui.theme.LavenderDeep
import com.example.ui.theme.LavenderSilk
import com.example.ui.theme.LightGoldFoil
import com.example.ui.theme.PlumMuted
import com.example.ui.theme.RosewoodInk
import com.example.ui.theme.SoftGoldBorder
import com.example.ui.theme.SuccessSage
import com.example.ui.theme.SuccessSageSoft
import com.example.ui.theme.WarmCream

/**
 * Royal expanded ceremony card displaying exact Date, optional Time, and optional Venue.
 */
@Composable
fun EventDetailModal(
    event: WeddingEvent,
    onDismiss: () -> Unit,
) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false),
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(0.9f)
                .testTag("event_detail_modal"),
            shape = RoundedCornerShape(28.dp),
            color = CardIvory,
            border = BorderStroke(1.8.dp, ChampagneGold),
            shadowElevation = 16.dp,
        ) {
            Box {
                GoldCornerFiligree(
                    modifier = Modifier.matchParentSize(),
                    color = ChampagneGold.copy(alpha = 0.7f),
                    cornerSize = 24.dp,
                )

                val closeCd = stringResource(R.string.cd_close_modal)
                IconButton(
                    onClick = onDismiss,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(6.dp)
                        .testTag("event_modal_close"),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Close,
                        contentDescription = closeCd,
                        tint = PlumMuted,
                    )
                }

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.verticalGradient(
                                listOf(event.accentColor.copy(alpha = 0.45f), CardIvory),
                            ),
                        )
                        .padding(horizontal = 24.dp, vertical = 28.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Surface(
                        shape = CircleShape,
                        color = LightGoldFoil.copy(alpha = 0.65f),
                        border = BorderStroke(1.2.dp, ChampagneGold),
                        modifier = Modifier.size(62.dp),
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = eventSymbolIcon(event.symbol),
                                contentDescription = null,
                                tint = AntiqueGold,
                                modifier = Modifier.size(30.dp),
                            )
                        }
                    }

                    Text(
                        text = event.devanagariLabel,
                        style = DevanagariSubStyle,
                        color = AntiqueGold,
                        textAlign = TextAlign.Center,
                    )
                    Text(
                        text = event.title,
                        style = MaterialTheme.typography.headlineMedium,
                        color = RosewoodInk,
                        textAlign = TextAlign.Center,
                    )
                    Text(
                        text = event.hindiSubtitle,
                        style = MaterialTheme.typography.titleMedium.copy(fontStyle = FontStyle.Italic),
                        color = LavenderDeep,
                        textAlign = TextAlign.Center,
                    )

                    OrnateGoldDivider()

                    // Exact verified fields only (never invent missing timing or venue)
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(18.dp),
                        color = WarmCream.copy(alpha = 0.75f),
                        border = BorderStroke(1.dp, SoftGoldBorder.copy(alpha = 0.7f)),
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            EventDetailRow(
                                icon = Icons.Rounded.CalendarMonth,
                                label = "Date",
                                value = event.date,
                            )
                            if (event.time != null) {
                                EventDetailRow(
                                    icon = Icons.Rounded.Schedule,
                                    label = "Time",
                                    value = event.time,
                                )
                            }
                            if (event.venue != null) {
                                EventDetailRow(
                                    icon = Icons.Rounded.LocationOn,
                                    label = "Venue",
                                    value = event.venue,
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    Button(
                        onClick = onDismiss,
                        shape = RoundedCornerShape(24.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = AntiqueGold,
                            contentColor = CardIvory,
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp),
                    ) {
                        Text(
                            text = "Close",
                            style = MaterialTheme.typography.labelLarge,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun EventDetailRow(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    value: String,
) {
    Row(
        verticalAlignment = Alignment.Top,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = AntiqueGold,
            modifier = Modifier
                .padding(top = 2.dp)
                .size(20.dp),
        )
        Column {
            Text(
                text = label.uppercase(),
                style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 1.4.sp),
                color = PlumMuted,
            )
            Text(
                text = value,
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = RosewoodInk,
            )
        }
    }
}

/**
 * Full-screen Polaroid lightbox modal with previous/next controls.
 */
@Composable
fun GalleryLightboxModal(
    item: GalleryItem,
    currentIndex: Int,
    totalCount: Int,
    onPrevious: () -> Unit,
    onNext: () -> Unit,
    onDismiss: () -> Unit,
) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false),
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(0.92f)
                .testTag("gallery_lightbox_modal"),
            shape = RoundedCornerShape(16.dp),
            color = CardIvory,
            border = BorderStroke(1.5.dp, ChampagneGold),
            shadowElevation = 20.dp,
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(14.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = "${currentIndex + 1} / $totalCount",
                        style = MaterialTheme.typography.labelMedium,
                        color = AntiqueGold,
                        modifier = Modifier.padding(start = 8.dp),
                    )
                    val closeCd = stringResource(R.string.cd_close_modal)
                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier.testTag("lightbox_close_button"),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Close,
                            contentDescription = closeCd,
                            tint = RosewoodInk,
                        )
                    }
                }

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(4f / 4.2f)
                        .clip(RoundedCornerShape(10.dp))
                        .background(WarmCream),
                ) {
                    WeddingAsyncImage(
                        resId = item.imageRes,
                        overrideUrl = item.imageUrl,
                        contentDescription = item.category,
                        contentScale = ContentScale.Crop,
                        alignment = item.alignment,
                        modifier = Modifier.fillMaxSize(),
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                Text(
                    text = item.category,
                    style = MaterialTheme.typography.headlineSmall,
                    color = RosewoodInk,
                    textAlign = TextAlign.Center,
                )
                Text(
                    text = item.caption,
                    style = MaterialTheme.typography.bodyMedium.copy(fontStyle = FontStyle.Italic),
                    color = PlumMuted,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 6.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    val prevCd = stringResource(R.string.cd_previous_photo)
                    IconButton(
                        onClick = onPrevious,
                        modifier = Modifier.testTag("lightbox_prev_button"),
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowLeft,
                            contentDescription = prevCd,
                            tint = AntiqueGold,
                            modifier = Modifier.size(32.dp),
                        )
                    }

                    Icon(
                        imageVector = Icons.Rounded.Favorite,
                        contentDescription = null,
                        tint = BlushDeep,
                        modifier = Modifier.size(18.dp),
                    )

                    val nextCd = stringResource(R.string.cd_next_photo)
                    IconButton(
                        onClick = onNext,
                        modifier = Modifier.testTag("lightbox_next_button"),
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight,
                            contentDescription = nextCd,
                            tint = AntiqueGold,
                            modifier = Modifier.size(32.dp),
                        )
                    }
                }
            }
        }
    }
}

/**
 * Ornate invitation-style modal previewing how the guest's RSVP reply card looks.
 */
@Composable
fun RsvpPreviewModal(
    state: RsvpState,
    events: List<WeddingEvent>,
    onConfirm: () -> Unit,
    onDismiss: () -> Unit,
) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false),
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(0.92f)
                .testTag("rsvp_preview_modal"),
            shape = RoundedCornerShape(28.dp),
            color = CardIvory,
            border = BorderStroke(2.dp, ChampagneGold),
            shadowElevation = 18.dp,
        ) {
            Box {
                GoldCornerFiligree(
                    modifier = Modifier.matchParentSize(),
                    color = AntiqueGold.copy(alpha = 0.65f),
                    cornerSize = 24.dp,
                )

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.verticalGradient(
                                listOf(BlushPetal.copy(alpha = 0.3f), CardIvory, LavenderSilk.copy(alpha = 0.25f)),
                            ),
                        )
                        .padding(horizontal = 24.dp, vertical = 26.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Text(
                        text = WeddingConfig.BLESSING_DEVA,
                        style = DevanagariSubStyle,
                        color = AntiqueGold,
                    )
                    Text(
                        text = "RSVP Reply Preview",
                        style = MaterialTheme.typography.headlineMedium,
                        color = RosewoodInk,
                    )
                    OrnateGoldDivider()

                    Text(
                        text = "From ${state.fullName.trim()}",
                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                        color = RosewoodInk,
                        textAlign = TextAlign.Center,
                    )
                    if (state.mobileNumber.isNotBlank()) {
                        Text(
                            text = state.mobileNumber.trim(),
                            style = MaterialTheme.typography.bodyMedium,
                            color = PlumMuted,
                        )
                    }

                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = if (state.attendance == AttendanceOption.JOYFULLY_ACCEPTS) {
                            SuccessSageSoft
                        } else {
                            LavenderSilk
                        },
                        border = BorderStroke(1.dp, SoftGoldBorder),
                    ) {
                        Text(
                            text = state.attendance.label,
                            style = MaterialTheme.typography.labelLarge,
                            color = if (state.attendance == AttendanceOption.JOYFULLY_ACCEPTS) {
                                SuccessSage
                            } else {
                                LavenderDeep
                            },
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp),
                        )
                    }

                    if (state.attendance == AttendanceOption.JOYFULLY_ACCEPTS) {
                        val attendingEvents = events.filter { state.selectedEventIds.contains(it.id) }
                        if (attendingEvents.isNotEmpty()) {
                            Surface(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(16.dp),
                                color = WarmCream.copy(alpha = 0.7f),
                                border = BorderStroke(1.dp, SoftGoldBorder.copy(alpha = 0.7f)),
                            ) {
                                Column(
                                    modifier = Modifier.padding(14.dp),
                                    verticalArrangement = Arrangement.spacedBy(4.dp),
                                ) {
                                    Text(
                                        text = "CELEBRATIONS ATTENDING",
                                        style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 1.4.sp),
                                        color = AntiqueGold,
                                    )
                                    attendingEvents.forEach { ev ->
                                        Text(
                                            text = "\u2022 ${ev.title} (${ev.date})",
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = RosewoodInk,
                                        )
                                    }
                                }
                            }
                        }
                    }

                    if (state.wishes.isNotBlank()) {
                        Text(
                            text = "\u201C${state.wishes.trim()}\u201D",
                            style = MaterialTheme.typography.bodyLarge.copy(fontStyle = FontStyle.Italic),
                            color = PlumMuted,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 4.dp),
                        )
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        OutlinedButton(
                            onClick = onDismiss,
                            shape = RoundedCornerShape(24.dp),
                            border = BorderStroke(1.2.dp, SoftGoldBorder),
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = RosewoodInk),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp),
                        ) {
                            Text("Edit", style = MaterialTheme.typography.labelLarge)
                        }
                        Button(
                            onClick = onConfirm,
                            shape = RoundedCornerShape(24.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = AntiqueGold,
                                contentColor = CardIvory,
                            ),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("preview_confirm_button"),
                        ) {
                            Text("Confirm RSVP", style = MaterialTheme.typography.labelLarge)
                        }
                    }
                }
            }
        }
    }
}

/**
 * Graceful demo confirmation explicitly clarifying frontend preview mode.
 */
@Composable
fun RsvpConfirmationModal(
    guestName: String,
    attendance: AttendanceOption,
    onDismiss: () -> Unit,
) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false),
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(0.9f)
                .testTag("rsvp_confirmation_modal"),
            shape = RoundedCornerShape(28.dp),
            color = CardIvory,
            border = BorderStroke(1.8.dp, ChampagneGold),
            shadowElevation = 18.dp,
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Brush.verticalGradient(listOf(SuccessSageSoft.copy(alpha = 0.65f), CardIvory)))
                    .padding(horizontal = 24.dp, vertical = 28.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Surface(
                    shape = CircleShape,
                    color = SuccessSageSoft,
                    border = BorderStroke(1.5.dp, SuccessSage),
                    modifier = Modifier.size(64.dp),
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Rounded.CheckCircle,
                            contentDescription = null,
                            tint = SuccessSage,
                            modifier = Modifier.size(34.dp),
                        )
                    }
                }

                Text(
                    text = "Thank You, ${guestName.trim()}!",
                    style = MaterialTheme.typography.headlineMedium,
                    color = RosewoodInk,
                    textAlign = TextAlign.Center,
                )

                Text(
                    text = if (attendance == AttendanceOption.JOYFULLY_ACCEPTS) {
                        "We look forward to celebrating this joyous occasion with you on ${WeddingConfig.MAIN_DATE_DISPLAY}."
                    } else {
                        "Your warm blessings mean the world to ${WeddingConfig.BRIDE_SHORT} & ${WeddingConfig.GROOM_SHORT}. You will be dearly missed."
                    },
                    style = MaterialTheme.typography.bodyLarge,
                    color = PlumMuted,
                    textAlign = TextAlign.Center,
                )

                // Explicit preview-only disclosure banner
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    color = WarmCream,
                    border = BorderStroke(1.dp, SoftGoldBorder),
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.Top,
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Info,
                            contentDescription = null,
                            tint = AntiqueGold,
                            modifier = Modifier
                                .padding(top = 2.dp)
                                .size(18.dp),
                        )
                        Text(
                            text = stringResource(R.string.msg_rsvp_demo_note),
                            style = MaterialTheme.typography.bodyMedium,
                            color = RosewoodInk,
                        )
                    }
                }

                Button(
                    onClick = onDismiss,
                    shape = RoundedCornerShape(24.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = AntiqueGold,
                        contentColor = CardIvory,
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("rsvp_done_button"),
                ) {
                    Text("Return to Invitation", style = MaterialTheme.typography.labelLarge)
                }
            }
        }
    }
}
