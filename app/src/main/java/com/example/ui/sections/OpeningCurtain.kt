package com.example.ui.sections

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.WeddingConfig
import com.example.ui.components.FloralGarlandTop
import com.example.ui.components.OrnateGoldDivider
import com.example.ui.components.RotatingMandalaWatermark
import com.example.ui.theme.AntiqueGold
import com.example.ui.theme.BlushPetal
import com.example.ui.theme.CardIvory
import com.example.ui.theme.ChampagneGold
import com.example.ui.theme.CurtainBlush
import com.example.ui.theme.CurtainLavender
import com.example.ui.theme.CurtainPlum
import com.example.ui.theme.DevanagariHeadingStyle
import com.example.ui.theme.DevanagariSubStyle
import com.example.ui.theme.GoldShimmer
import com.example.ui.theme.LavenderMist
import com.example.ui.theme.LightGoldFoil
import com.example.ui.theme.RosewoodInk

/**
 * Full-screen luxury silk/velvet horizontal curtain parting reveal.
 * Strictly triggers soft background music only upon clicking Open Invitation.
 */
@Composable
fun OpeningCurtainOverlay(
    isOpen: Boolean,
    onOpenInvitation: () -> Unit,
    onSkip: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val curtainProgress by animateFloatAsState(
        targetValue = if (isOpen) 1f else 0f,
        animationSpec = tween(durationMillis = 1250, easing = FastOutSlowInEasing),
        label = "curtain_part",
    )

    val contentAlpha by animateFloatAsState(
        targetValue = if (isOpen) 0f else 1f,
        animationSpec = tween(durationMillis = 420, easing = FastOutSlowInEasing),
        label = "curtain_content_alpha",
    )

    // Avoid keeping invisible overlay intercepting touches once animation completes
    if (curtainProgress >= 0.999f) return

    val pulseTransition = rememberInfiniteTransition(label = "cta_glow")
    val buttonPulse by pulseTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.045f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1600, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "pulse_scale",
    )
    val glowAlpha by pulseTransition.animateFloat(
        initialValue = 0.25f,
        targetValue = 0.58f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1600, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "glow_alpha",
    )

    Box(
        modifier = modifier
            .fillMaxSize()
            .clickable(
                enabled = !isOpen,
                indication = null,
                interactionSource = remember { MutableInteractionSource() },
                onClick = {},
            ),
    ) {
        // Left & Right velvet/silk split panels with pleat folds and gold foil trim
        Row(modifier = Modifier.fillMaxSize()) {
            // Left panel
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .graphicsLayer {
                        translationX = -size.width * curtainProgress
                    }
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(CurtainPlum, CurtainLavender, CurtainBlush),
                        ),
                    ),
            ) {
                SilkPleatOverlay(isLeft = true)
                // Gold vertical edge trim
                Box(
                    modifier = Modifier
                        .align(Alignment.CenterEnd)
                        .width(4.dp)
                        .fillMaxHeight()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(LightGoldFoil, ChampagneGold, AntiqueGold, LightGoldFoil),
                            ),
                        ),
                )
            }

            // Right panel
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .graphicsLayer {
                        translationX = size.width * curtainProgress
                    }
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(CurtainBlush, CurtainLavender, CurtainPlum),
                        ),
                    ),
            ) {
                SilkPleatOverlay(isLeft = false)
                Box(
                    modifier = Modifier
                        .align(Alignment.CenterStart)
                        .width(4.dp)
                        .fillMaxHeight()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(LightGoldFoil, ChampagneGold, AntiqueGold, LightGoldFoil),
                            ),
                        ),
                )
            }
        }

        // Top floral garlands cascading across the curtain
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .graphicsLayer {
                    alpha = (1f - curtainProgress * 1.4f).coerceIn(0f, 1f)
                    translationY = -80f * curtainProgress
                }
                .windowInsetsPadding(WindowInsets.safeDrawing),
        ) {
            FloralGarlandTop(modifier = Modifier.fillMaxWidth())
        }

        // Subtle Skip button in top-right safe area
        val skipCd = stringResource(R.string.cd_skip_curtain)
        TextButton(
            onClick = onSkip,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .windowInsetsPadding(WindowInsets.safeDrawing)
                .padding(top = 12.dp, end = 12.dp)
                .alpha(contentAlpha)
                .testTag("skip_curtain_button")
                .semantics { contentDescription = skipCd },
        ) {
            Text(
                text = stringResource(R.string.btn_skip),
                style = MaterialTheme.typography.labelLarge,
                color = LightGoldFoil.copy(alpha = 0.9f),
            )
        }

        // Center auspicious monogram & glowing CTA
        Box(
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.safeDrawing)
                .padding(horizontal = 24.dp)
                .alpha(contentAlpha),
            contentAlignment = Alignment.Center,
        ) {
            RotatingMandalaWatermark(
                modifier = Modifier.size(300.dp),
                primaryColor = LightGoldFoil,
                secondaryColor = BlushPetal,
                alpha = 0.14f,
                durationMs = 55000,
            )

            Surface(
                shape = RoundedCornerShape(32.dp),
                color = CurtainPlum.copy(alpha = 0.72f),
                border = BorderStroke(1.5.dp, LightGoldFoil.copy(alpha = 0.55f)),
                shadowElevation = 18.dp,
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = 28.dp, vertical = 34.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Text(
                        text = WeddingConfig.BLESSING_DEVA,
                        style = DevanagariSubStyle,
                        color = LightGoldFoil,
                        textAlign = TextAlign.Center,
                    )
                    Text(
                        text = WeddingConfig.BLESSING_EN.uppercase(),
                        style = MaterialTheme.typography.labelMedium,
                        color = BlushPetal.copy(alpha = 0.9f),
                        letterSpacing = 2.sp,
                        textAlign = TextAlign.Center,
                    )

                    Spacer(modifier = Modifier.height(6.dp))
                    OrnateGoldDivider(color = LightGoldFoil)
                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = WeddingConfig.SHUBH_VIVAH_DEVA,
                        style = DevanagariHeadingStyle,
                        color = GoldShimmer,
                        textAlign = TextAlign.Center,
                    )
                    Text(
                        text = WeddingConfig.SHUBH_VIVAH_EN,
                        style = MaterialTheme.typography.titleMedium.copy(fontStyle = FontStyle.Italic),
                        color = LavenderMist,
                        textAlign = TextAlign.Center,
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = "${WeddingConfig.BRIDE_SHORT} \u2764\uFE0F ${WeddingConfig.GROOM_SHORT}",
                        style = MaterialTheme.typography.displayLarge.copy(
                            fontSize = 36.sp,
                            lineHeight = 42.sp,
                        ),
                        color = CardIvory,
                        textAlign = TextAlign.Center,
                    )

                    Text(
                        text = WeddingConfig.MAIN_DATE_DISPLAY,
                        style = MaterialTheme.typography.titleMedium,
                        color = LightGoldFoil,
                        letterSpacing = 1.6.sp,
                        textAlign = TextAlign.Center,
                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    // Glowing prominent Open Invitation button
                    Box(contentAlignment = Alignment.Center) {
                        Surface(
                            modifier = Modifier
                                .scale(buttonPulse * 1.04f)
                                .height(56.dp)
                                .width(232.dp)
                                .alpha(glowAlpha),
                            shape = RoundedCornerShape(28.dp),
                            color = LightGoldFoil,
                        ) {}

                        val openCd = stringResource(R.string.cd_open_invitation)
                        Button(
                            onClick = onOpenInvitation,
                            shape = RoundedCornerShape(28.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = LightGoldFoil,
                                contentColor = RosewoodInk,
                            ),
                            elevation = ButtonDefaults.buttonElevation(defaultElevation = 8.dp),
                            modifier = Modifier
                                .scale(buttonPulse)
                                .height(52.dp)
                                .testTag("open_invitation_button")
                                .semantics { contentDescription = openCd },
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.AutoAwesome,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp),
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                text = stringResource(R.string.btn_open_invitation),
                                style = MaterialTheme.typography.labelLarge.copy(
                                    fontWeight = FontWeight.Bold,
                                    letterSpacing = 1.2.sp,
                                ),
                            )
                        }
                    }

                    Text(
                        text = "Tap to unveil with gentle music",
                        style = MaterialTheme.typography.labelSmall,
                        color = CardIvory.copy(alpha = 0.72f),
                        textAlign = TextAlign.Center,
                    )
                }
            }
        }
    }
}

@Composable
private fun SilkPleatOverlay(isLeft: Boolean) {
    Canvas(modifier = Modifier.fillMaxSize()) {
        val pleatCount = 6
        val step = size.width / pleatCount
        for (i in 0..pleatCount) {
            val x = i * step
            val alpha = if (isLeft) {
                if (i % 2 == 0) 0.14f else 0.05f
            } else {
                if (i % 2 == 1) 0.14f else 0.05f
            }
            drawLine(
                color = Color.Black.copy(alpha = alpha),
                start = Offset(x, 0f),
                end = Offset(x + (if (isLeft) -10f else 10f), size.height),
                strokeWidth = step * 0.45f,
            )
            drawLine(
                color = Color.White.copy(alpha = 0.04f),
                start = Offset(x + step * 0.25f, 0f),
                end = Offset(x + step * 0.25f, size.height),
                strokeWidth = step * 0.16f,
            )
        }
    }
}
