package com.example.ui.sections

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.Celebration
import androidx.compose.material.icons.rounded.Diamond
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.LocalFlorist
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.WbSunny
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathMeasure
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.CountdownState
import com.example.data.EventSymbol
import com.example.data.WeddingConfig
import com.example.data.WeddingEvent
import com.example.ui.components.GoldCornerFiligree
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
import com.example.ui.theme.WarmCream
import java.util.Locale

/**
 * Save The Date with accurate January 2027 calendar grid (Jan 1 = Friday),
 * self-drawing animated heart around January 27, live countdown, and Add to Google Calendar button.
 */
@Composable
fun SaveTheDateSection(
    countdown: CountdownState,
    isVisibleInViewport: Boolean,
    onAddToGoogleCalendar: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val heartProgress = remember { Animatable(0f) }
    LaunchedEffect(isVisibleInViewport) {
        if (isVisibleInViewport && heartProgress.value < 1f) {
            heartProgress.animateTo(
                targetValue = 1f,
                animationSpec = tween(durationMillis = 1600, easing = FastOutSlowInEasing),
            )
        }
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        SectionHeader(
            devanagari = "शुभ तिथि",
            eyebrow = "SAVE THE DATE",
            title = "January 2027",
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Live Countdown Timer
        if (countdown.isEventDayOrPast) {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                color = BlushPetal,
                border = BorderStroke(1.2.dp, SoftGoldBorder),
            ) {
                Row(
                    modifier = Modifier.padding(20.dp),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Icon(
                        imageVector = Icons.Rounded.AutoAwesome,
                        contentDescription = null,
                        tint = AntiqueGold,
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Celebrating the union of Divya & Vinod",
                        style = MaterialTheme.typography.titleMedium,
                        color = RosewoodInk,
                        textAlign = TextAlign.Center,
                    )
                }
            }
        } else {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                CountdownTile(value = countdown.days.toString(), label = "DAYS", modifier = Modifier.weight(1f))
                CountdownTile(
                    value = String.format(Locale.US, "%02d", countdown.hours),
                    label = "HOURS",
                    modifier = Modifier.weight(1f),
                )
                CountdownTile(
                    value = String.format(Locale.US, "%02d", countdown.minutes),
                    label = "MINS",
                    modifier = Modifier.weight(1f),
                )
                CountdownTile(
                    value = String.format(Locale.US, "%02d", countdown.seconds),
                    label = "SECS",
                    modifier = Modifier.weight(1f),
                )
            }
        }

        Spacer(modifier = Modifier.height(18.dp))

        // Custom January 2027 Calendar Card (Accurate: Jan 1, 2027 is Friday!)
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(26.dp),
            color = CardIvory,
            border = BorderStroke(1.4.dp, SoftGoldBorder),
            shadowElevation = 5.dp,
        ) {
            Box {
                GoldCornerFiligree(
                    modifier = Modifier.matchParentSize(),
                    color = ChampagneGold.copy(alpha = 0.55f),
                    cornerSize = 22.dp,
                )

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 18.dp, vertical = 22.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Text(
                        text = "JANUARY 2027",
                        style = MaterialTheme.typography.headlineSmall.copy(letterSpacing = 2.2.sp),
                        color = RosewoodInk,
                    )
                    Text(
                        text = "Wednesday, the Twenty-Seventh",
                        style = MaterialTheme.typography.bodyMedium,
                        color = PlumMuted,
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    val dayHeaders = listOf("Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat")
                    Row(modifier = Modifier.fillMaxWidth()) {
                        dayHeaders.forEach { d ->
                            Text(
                                text = d.uppercase(),
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = AntiqueGold,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.weight(1f),
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // January 2027 starts on Friday (column index 5 in Sun..Sat) and has 31 days
                    val leadingBlanks = 5
                    val totalCells = leadingBlanks + 31
                    val rows = (totalCells + 6) / 7

                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        for (row in 0 until rows) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                for (col in 0 until 7) {
                                    val cellIdx = row * 7 + col
                                    val dayNum = cellIdx - leadingBlanks + 1
                                    Box(
                                        modifier = Modifier
                                            .weight(1f)
                                            .height(44.dp),
                                        contentAlignment = Alignment.Center,
                                    ) {
                                        if (dayNum in 1..31) {
                                            val isWeddingDay = dayNum == 27
                                            val isCeremonyDay = dayNum == 25 || dayNum == 26
                                            if (isWeddingDay) {
                                                // Self-drawing animated heart around January 27
                                                SelfDrawingHeartRing(
                                                    progress = heartProgress.value,
                                                    modifier = Modifier.size(44.dp),
                                                )
                                                Text(
                                                    text = "27",
                                                    style = MaterialTheme.typography.titleMedium.copy(
                                                        fontWeight = FontWeight.Bold,
                                                        fontSize = 16.sp,
                                                    ),
                                                    color = BlushDeep,
                                                )
                                            } else if (isCeremonyDay) {
                                                Box(
                                                    modifier = Modifier
                                                        .size(34.dp)
                                                        .background(LavenderSilk.copy(alpha = 0.7f), CircleShape),
                                                    contentAlignment = Alignment.Center,
                                                ) {
                                                    Text(
                                                        text = dayNum.toString(),
                                                        style = MaterialTheme.typography.bodyMedium.copy(
                                                            fontWeight = FontWeight.SemiBold,
                                                        ),
                                                        color = LavenderDeep,
                                                    )
                                                }
                                            } else {
                                                Text(
                                                    text = dayNum.toString(),
                                                    style = MaterialTheme.typography.bodyMedium,
                                                    color = if (col == 0) BlushDeep.copy(alpha = 0.85f) else RosewoodInk.copy(alpha = 0.82f),
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // Subtle legend
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(10.dp)
                                    .background(LavenderSilk, CircleShape),
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "Tel & Haldi (25–26)",
                                style = MaterialTheme.typography.labelSmall,
                                color = PlumMuted,
                            )
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Rounded.Favorite,
                                contentDescription = null,
                                tint = BlushDeep,
                                modifier = Modifier.size(12.dp),
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "Wedding Day (27)",
                                style = MaterialTheme.typography.labelSmall,
                                color = PlumMuted,
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(18.dp))

                    Button(
                        onClick = onAddToGoogleCalendar,
                        shape = RoundedCornerShape(26.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = AntiqueGold,
                            contentColor = CardIvory,
                        ),
                        modifier = Modifier
                            .height(48.dp)
                            .testTag("add_to_calendar_button"),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.CalendarMonth,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp),
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = stringResource(R.string.btn_add_calendar),
                            style = MaterialTheme.typography.labelLarge,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun CountdownTile(
    value: String,
    label: String,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(18.dp),
        color = CardIvory,
        border = BorderStroke(1.2.dp, SoftGoldBorder),
        shadowElevation = 3.dp,
    ) {
        Column(
            modifier = Modifier
                .background(Brush.verticalGradient(listOf(WarmCream, CardIvory)))
                .padding(vertical = 14.dp, horizontal = 6.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.displaySmall.copy(
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold,
                ),
                color = RosewoodInk,
                maxLines = 1,
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 1.4.sp),
                color = AntiqueGold,
                maxLines = 1,
            )
        }
    }
}

@Composable
private fun SelfDrawingHeartRing(
    progress: Float,
    modifier: Modifier = Modifier,
) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height
        val heartPath = Path().apply {
            moveTo(w * 0.5f, h * 0.86f)
            cubicTo(w * 0.14f, h * 0.62f, w * 0.04f, h * 0.28f, w * 0.27f, h * 0.17f)
            cubicTo(w * 0.39f, h * 0.11f, w * 0.47f, h * 0.20f, w * 0.5f, h * 0.28f)
            cubicTo(w * 0.53f, h * 0.20f, w * 0.61f, h * 0.11f, w * 0.73f, h * 0.17f)
            cubicTo(w * 0.96f, h * 0.28f, w * 0.86f, h * 0.62f, w * 0.5f, h * 0.86f)
            close()
        }

        val measure = PathMeasure()
        measure.setPath(heartPath, false)
        val drawPath = Path()
        measure.getSegment(0f, measure.length * progress.coerceIn(0f, 1f), drawPath, true)

        if (progress > 0.2f) {
            drawPath(
                path = heartPath,
                color = BlushPetal.copy(alpha = 0.5f * ((progress - 0.2f) / 0.8f)),
            )
        }
        drawPath(
            path = drawPath,
            color = BlushDeep,
            style = Stroke(width = 2.4.dp.toPx(), cap = StrokeCap.Round, join = StrokeJoin.Round),
        )
    }
}

/**
 * Interactive Wedding Celebrations displayed as 5 circular/medallion cards
 * suspended from fine golden threads with delicate pendulum sway.
 */
@Composable
fun EventsSection(
    events: List<WeddingEvent>,
    onEventClick: (WeddingEvent) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        SectionHeader(
            devanagari = "मांगलिक कार्यक्रम",
            eyebrow = "WEDDING CELEBRATIONS",
            title = "Sacred Gatherings",
        )
        Text(
            text = "Tap any medallion to open the royal ceremony card",
            style = MaterialTheme.typography.bodyMedium,
            color = PlumMuted,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(top = 6.dp, bottom = 14.dp),
        )

        // Top golden horizontal rod suspending the hanging medallions
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(4.dp)
                .background(
                    Brush.horizontalGradient(
                        listOf(SoftGoldBorder.copy(alpha = 0.2f), ChampagneGold, AntiqueGold, ChampagneGold, SoftGoldBorder.copy(alpha = 0.2f)),
                    ),
                    shape = RoundedCornerShape(4.dp),
                ),
        )

        // Arrange 2 - 2 - 1 gracefully hanging from golden threads
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            events.getOrNull(0)?.let {
                HangingEventMedallion(
                    event = it,
                    threadHeightDp = 28,
                    swayDegrees = 2.0f,
                    swayDurationMs = 3600,
                    onClick = { onEventClick(it) },
                    modifier = Modifier.weight(1f),
                )
            }
            events.getOrNull(1)?.let {
                HangingEventMedallion(
                    event = it,
                    threadHeightDp = 44,
                    swayDegrees = -1.8f,
                    swayDurationMs = 4100,
                    onClick = { onEventClick(it) },
                    modifier = Modifier.weight(1f),
                )
            }
        }

        Spacer(modifier = Modifier.height(6.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            events.getOrNull(2)?.let {
                HangingEventMedallion(
                    event = it,
                    threadHeightDp = 36,
                    swayDegrees = 1.6f,
                    swayDurationMs = 3900,
                    onClick = { onEventClick(it) },
                    modifier = Modifier.weight(1f),
                )
            }
            events.getOrNull(3)?.let {
                HangingEventMedallion(
                    event = it,
                    threadHeightDp = 24,
                    swayDegrees = -2.2f,
                    swayDurationMs = 3400,
                    onClick = { onEventClick(it) },
                    modifier = Modifier.weight(1f),
                )
            }
        }

        Spacer(modifier = Modifier.height(6.dp))

        events.getOrNull(4)?.let {
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center,
            ) {
                HangingEventMedallion(
                    event = it,
                    threadHeightDp = 32,
                    swayDegrees = 1.5f,
                    swayDurationMs = 4300,
                    onClick = { onEventClick(it) },
                    modifier = Modifier.fillMaxWidth(0.76f),
                )
            }
        }
    }
}

@Composable
private fun HangingEventMedallion(
    event: WeddingEvent,
    threadHeightDp: Int,
    swayDegrees: Float,
    swayDurationMs: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val swayTransition = rememberInfiniteTransition(label = "sway_${event.id}")
    val rotation by swayTransition.animateFloat(
        initialValue = -swayDegrees,
        targetValue = swayDegrees,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = swayDurationMs, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "rot_${event.id}",
    )

    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val pressScale = if (isPressed) 0.96f else 1f

    Column(
        modifier = modifier
            .graphicsLayer {
                transformOrigin = TransformOrigin(0.5f, 0f)
                rotationZ = rotation
            },
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        // Golden hanging thread + clasp bead
        Box(
            modifier = Modifier
                .width(2.dp)
                .height(threadHeightDp.dp)
                .background(
                    Brush.verticalGradient(listOf(AntiqueGold, ChampagneGold)),
                ),
        )
        Box(
            modifier = Modifier
                .size(10.dp)
                .background(ChampagneGold, CircleShape),
        )

        // Ornate medallion card
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .scale(pressScale)
                .testTag("event_medallion_${event.id}")
                .clickable(
                    interactionSource = interactionSource,
                    indication = null,
                    onClick = onClick,
                ),
            shape = RoundedCornerShape(percent = 50),
            color = CardIvory,
            border = BorderStroke(1.8.dp, ChampagneGold),
            shadowElevation = 6.dp,
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.radialGradient(
                            colors = listOf(event.accentColor.copy(alpha = 0.55f), CardIvory),
                        ),
                    )
                    .padding(horizontal = 14.dp, vertical = 18.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                Surface(
                    shape = CircleShape,
                    color = LightGoldFoil.copy(alpha = 0.45f),
                    border = BorderStroke(1.dp, SoftGoldBorder),
                    modifier = Modifier.size(38.dp),
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = eventSymbolIcon(event.symbol),
                            contentDescription = null,
                            tint = AntiqueGold,
                            modifier = Modifier.size(20.dp),
                        )
                    }
                }

                Text(
                    text = event.devanagariLabel,
                    style = DevanagariSubStyle.copy(fontSize = 13.sp, lineHeight = 18.sp),
                    color = AntiqueGold,
                    textAlign = TextAlign.Center,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )

                Text(
                    text = event.title,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        lineHeight = 18.sp,
                    ),
                    color = RosewoodInk,
                    textAlign = TextAlign.Center,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )

                Text(
                    text = event.date,
                    style = MaterialTheme.typography.labelMedium.copy(letterSpacing = 0.6.sp),
                    color = LavenderDeep,
                    textAlign = TextAlign.Center,
                )

                if (event.time != null) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center,
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Schedule,
                            contentDescription = null,
                            tint = BlushDeep,
                            modifier = Modifier.size(12.dp),
                        )
                        Spacer(modifier = Modifier.width(3.dp))
                        Text(
                            text = event.time,
                            style = MaterialTheme.typography.labelSmall,
                            color = PlumMuted,
                            maxLines = 1,
                        )
                    }
                }
            }
        }
    }
}

fun eventSymbolIcon(symbol: EventSymbol) = when (symbol) {
    EventSymbol.RING -> Icons.Rounded.Diamond
    EventSymbol.SUN -> Icons.Rounded.WbSunny
    EventSymbol.FLOWER -> Icons.Rounded.LocalFlorist
    EventSymbol.HEART -> Icons.Rounded.Favorite
    EventSymbol.CELEBRATION -> Icons.Rounded.Celebration
}
