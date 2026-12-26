package com.example.ui.sections

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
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
import androidx.compose.material.icons.rounded.Directions
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.Map
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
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
import com.example.data.GalleryItem
import com.example.data.WeddingConfig
import com.example.ui.components.GoldCornerFiligree
import com.example.ui.components.OrnateGoldDivider
import com.example.ui.components.WeddingAsyncImage
import com.example.ui.theme.AntiqueGold
import com.example.ui.theme.BlushDeep
import com.example.ui.theme.BlushPetal
import com.example.ui.theme.CardIvory
import com.example.ui.theme.ChampagneGold
import com.example.ui.theme.LavenderDeep
import com.example.ui.theme.LavenderSilk
import com.example.ui.theme.LightGoldFoil
import com.example.ui.theme.PlumMuted
import com.example.ui.theme.RosewoodInk
import com.example.ui.theme.SoftGoldBorder
import com.example.ui.theme.WarmCream

@Composable
fun FamilySection(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        SectionHeader(
            devanagari = "सस्नेह निमंत्रण",
            eyebrow = "WITH BEST COMPLIMENTS FROM",
            title = "Our Loving Families",
        )

        Spacer(modifier = Modifier.height(16.dp))

        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(28.dp),
            color = CardIvory,
            border = BorderStroke(1.6.dp, ChampagneGold),
            shadowElevation = 5.dp,
        ) {
            Box {
                GoldCornerFiligree(
                    modifier = Modifier.matchParentSize(),
                    color = AntiqueGold.copy(alpha = 0.6f),
                    cornerSize = 26.dp,
                )

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.verticalGradient(
                                listOf(BlushPetal.copy(alpha = 0.3f), CardIvory, LavenderSilk.copy(alpha = 0.3f)),
                            ),
                        )
                        .padding(horizontal = 24.dp, vertical = 28.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(18.dp),
                ) {
                    Text(
                        text = "Together with our families, we warmly invite you to bless the beginning of our forever.",
                        style = MaterialTheme.typography.bodyLarge.copy(fontStyle = FontStyle.Italic),
                        color = PlumMuted,
                        textAlign = TextAlign.Center,
                    )

                    BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
                        val sideBySide = maxWidth >= 460.dp
                        if (sideBySide) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(16.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                FamilyBlock(
                                    label = "BRIDE'S FAMILY",
                                    father = WeddingConfig.BRIDE_FATHER,
                                    mother = WeddingConfig.BRIDE_MOTHER,
                                    accent = BlushPetal,
                                    modifier = Modifier.weight(1f),
                                )
                                Icon(
                                    imageVector = Icons.Rounded.Favorite,
                                    contentDescription = null,
                                    tint = ChampagneGold,
                                    modifier = Modifier.size(20.dp),
                                )
                                FamilyBlock(
                                    label = "GROOM'S FAMILY",
                                    father = WeddingConfig.GROOM_FATHER,
                                    mother = WeddingConfig.GROOM_MOTHER,
                                    accent = LavenderSilk,
                                    modifier = Modifier.weight(1f),
                                )
                            }
                        } else {
                            Column(
                                modifier = Modifier.fillMaxWidth(),
                                verticalArrangement = Arrangement.spacedBy(14.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                            ) {
                                FamilyBlock(
                                    label = "BRIDE'S FAMILY",
                                    father = WeddingConfig.BRIDE_FATHER,
                                    mother = WeddingConfig.BRIDE_MOTHER,
                                    accent = BlushPetal,
                                    modifier = Modifier.fillMaxWidth(),
                                )
                                OrnateGoldDivider()
                                FamilyBlock(
                                    label = "GROOM'S FAMILY",
                                    father = WeddingConfig.GROOM_FATHER,
                                    mother = WeddingConfig.GROOM_MOTHER,
                                    accent = LavenderSilk,
                                    modifier = Modifier.fillMaxWidth(),
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun FamilyBlock(
    label: String,
    father: String,
    mother: String,
    accent: androidx.compose.ui.graphics.Color,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(20.dp),
        color = accent.copy(alpha = 0.45f),
        border = BorderStroke(1.dp, SoftGoldBorder.copy(alpha = 0.7f)),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 18.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium.copy(letterSpacing = 1.8.sp),
                color = AntiqueGold,
                textAlign = TextAlign.Center,
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = father,
                style = MaterialTheme.typography.titleLarge.copy(fontSize = 19.sp),
                color = RosewoodInk,
                textAlign = TextAlign.Center,
            )
            Text(
                text = "&",
                style = MaterialTheme.typography.bodyLarge.copy(fontStyle = FontStyle.Italic),
                color = BlushDeep,
            )
            Text(
                text = mother,
                style = MaterialTheme.typography.titleLarge.copy(fontSize = 19.sp),
                color = RosewoodInk,
                textAlign = TextAlign.Center,
            )
        }
    }
}

@Composable
fun GallerySection(
    items: List<GalleryItem>,
    onPhotoClick: (GalleryItem) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        SectionHeader(
            devanagari = "मधुर स्मृतियाँ",
            eyebrow = "LITTLE MOMENTS",
            title = "Polaroid Gallery",
        )
        Text(
            text = "Tap any cherished keepsake to view full screen",
            style = MaterialTheme.typography.bodyMedium,
            color = PlumMuted,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(top = 6.dp, bottom = 18.dp),
        )

        Column(verticalArrangement = Arrangement.spacedBy(18.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                items.getOrNull(0)?.let {
                    PolaroidCard(
                        item = it,
                        onClick = { onPhotoClick(it) },
                        modifier = Modifier.weight(1f),
                    )
                }
                items.getOrNull(1)?.let {
                    PolaroidCard(
                        item = it,
                        onClick = { onPhotoClick(it) },
                        modifier = Modifier.weight(1f),
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                items.getOrNull(2)?.let {
                    PolaroidCard(
                        item = it,
                        onClick = { onPhotoClick(it) },
                        modifier = Modifier.weight(1f),
                    )
                }
                items.getOrNull(3)?.let {
                    PolaroidCard(
                        item = it,
                        onClick = { onPhotoClick(it) },
                        modifier = Modifier.weight(1f),
                    )
                }
            }
        }
    }
}

@Composable
private fun PolaroidCard(
    item: GalleryItem,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val angle by animateFloatAsState(
        targetValue = if (isPressed) 0f else item.tiltDegrees,
        animationSpec = spring(dampingRatio = 0.65f),
        label = "polaroid_tilt_${item.id}",
    )
    val scale by animateFloatAsState(
        targetValue = if (isPressed) 1.04f else 1f,
        animationSpec = spring(dampingRatio = 0.65f),
        label = "polaroid_scale_${item.id}",
    )

    Surface(
        modifier = modifier
            .graphicsLayer {
                rotationZ = angle
                scaleX = scale
                scaleY = scale
            }
            .testTag("polaroid_${item.id}")
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                onClick = onClick,
            ),
        shape = RoundedCornerShape(8.dp),
        color = CardIvory,
        border = BorderStroke(0.8.dp, SoftGoldBorder.copy(alpha = 0.6f)),
        shadowElevation = if (isPressed) 10.dp else 5.dp,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 10.dp, end = 10.dp, top = 10.dp, bottom = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1f)
                    .clip(RoundedCornerShape(4.dp)),
            ) {
                WeddingAsyncImage(
                    resId = item.imageRes,
                    overrideUrl = item.imageUrl,
                    contentDescription = item.category,
                    alignment = item.alignment,
                    modifier = Modifier.fillMaxSize(),
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = item.category,
                style = MaterialTheme.typography.titleMedium.copy(
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                ),
                color = RosewoodInk,
                textAlign = TextAlign.Center,
                maxLines = 1,
            )
            Text(
                text = item.caption,
                style = MaterialTheme.typography.labelSmall.copy(fontStyle = FontStyle.Italic),
                color = PlumMuted,
                textAlign = TextAlign.Center,
                maxLines = 2,
                modifier = Modifier.padding(top = 2.dp),
            )
        }
    }
}

@Composable
fun VenueSection(
    onViewOnMaps: () -> Unit,
    onGetDirections: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        SectionHeader(
            devanagari = "विवाह स्थल",
            eyebrow = "THE VENUE",
            title = "Where We Gather",
        )

        Spacer(modifier = Modifier.height(16.dp))

        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(28.dp),
            color = CardIvory,
            border = BorderStroke(1.5.dp, ChampagneGold),
            shadowElevation = 6.dp,
        ) {
            Column(modifier = Modifier.fillMaxWidth()) {
                // Venue illustration hero banner
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(16f / 9f),
                ) {
                    WeddingAsyncImage(
                        resId = WeddingConfig.CELEBRATION_IMAGE_RES,
                        overrideUrl = WeddingConfig.CELEBRATION_IMAGE_URL,
                        contentDescription = "Illustrated wedding mandap courtyard at twilight",
                        modifier = Modifier.fillMaxSize(),
                    )
                }

                Box(modifier = Modifier.fillMaxWidth()) {
                    GoldCornerFiligree(
                        modifier = Modifier.matchParentSize(),
                        color = SoftGoldBorder.copy(alpha = 0.7f),
                        cornerSize = 22.dp,
                    )

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Brush.verticalGradient(listOf(WarmCream.copy(alpha = 0.65f), CardIvory)))
                            .padding(horizontal = 22.dp, vertical = 24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        val pinCd = stringResource(R.string.cd_venue_pin)
                        Surface(
                            shape = CircleShape,
                            color = BlushPetal,
                            border = BorderStroke(1.2.dp, ChampagneGold),
                            modifier = Modifier
                                .size(52.dp)
                                .semantics { contentDescription = pinCd },
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Rounded.LocationOn,
                                    contentDescription = null,
                                    tint = BlushDeep,
                                    modifier = Modifier.size(26.dp),
                                )
                            }
                        }

                        Text(
                            text = WeddingConfig.MAIN_VENUE_NAME,
                            style = MaterialTheme.typography.headlineMedium,
                            color = RosewoodInk,
                            textAlign = TextAlign.Center,
                        )
                        Text(
                            text = WeddingConfig.WEDDING_LOCATION,
                            style = MaterialTheme.typography.bodyLarge,
                            color = PlumMuted,
                            textAlign = TextAlign.Center,
                        )
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = LavenderSilk.copy(alpha = 0.55f),
                            border = BorderStroke(1.dp, SoftGoldBorder.copy(alpha = 0.6f)),
                        ) {
                            Text(
                                text = WeddingConfig.MAIN_DATE_DISPLAY,
                                style = MaterialTheme.typography.labelLarge,
                                color = LavenderDeep,
                                modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp),
                            )
                        }

                        Spacer(modifier = Modifier.height(6.dp))

                        BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
                            val sideBySide = maxWidth >= 420.dp
                            if (sideBySide) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                                ) {
                                    VenueMapsButtons(
                                        onViewOnMaps = onViewOnMaps,
                                        onGetDirections = onGetDirections,
                                        primaryModifier = Modifier.weight(1f),
                                        secondaryModifier = Modifier.weight(1f),
                                    )
                                }
                            } else {
                                Column(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalArrangement = Arrangement.spacedBy(10.dp),
                                ) {
                                    VenueMapsButtons(
                                        onViewOnMaps = onViewOnMaps,
                                        onGetDirections = onGetDirections,
                                        primaryModifier = Modifier.fillMaxWidth(),
                                        secondaryModifier = Modifier.fillMaxWidth(),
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

@Composable
private fun VenueMapsButtons(
    onViewOnMaps: () -> Unit,
    onGetDirections: () -> Unit,
    primaryModifier: Modifier,
    secondaryModifier: Modifier,
) {
    Button(
        onClick = onViewOnMaps,
        shape = RoundedCornerShape(24.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = AntiqueGold,
            contentColor = CardIvory,
        ),
        modifier = primaryModifier
            .height(48.dp)
            .testTag("view_maps_button"),
    ) {
        Icon(
            imageVector = Icons.Rounded.Map,
            contentDescription = null,
            modifier = Modifier.size(18.dp),
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = stringResource(R.string.btn_view_maps),
            style = MaterialTheme.typography.labelLarge.copy(letterSpacing = 0.6.sp),
            maxLines = 1,
        )
    }

    OutlinedButton(
        onClick = onGetDirections,
        shape = RoundedCornerShape(24.dp),
        border = BorderStroke(1.4.dp, AntiqueGold),
        colors = ButtonDefaults.outlinedButtonColors(
            contentColor = AntiqueGold,
        ),
        modifier = secondaryModifier
            .height(48.dp)
            .testTag("get_directions_button"),
    ) {
        Icon(
            imageVector = Icons.Rounded.Directions,
            contentDescription = null,
            modifier = Modifier.size(18.dp),
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = stringResource(R.string.btn_get_directions),
            style = MaterialTheme.typography.labelLarge.copy(letterSpacing = 0.6.sp),
            maxLines = 1,
        )
    }
}
