package com.example.ui.sections

import androidx.annotation.DrawableRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.WeddingConfig
import com.example.ui.components.FloralGarlandTop
import com.example.ui.components.GoldCornerFiligree
import com.example.ui.components.MughalArchShape
import com.example.ui.components.OrnateGoldDivider
import com.example.ui.components.RotatingMandalaWatermark
import com.example.ui.components.WeddingAsyncImage
import com.example.ui.theme.AntiqueGold
import com.example.ui.theme.BlushDeep
import com.example.ui.theme.BlushPetal
import com.example.ui.theme.CardIvory
import com.example.ui.theme.ChampagneGold
import com.example.ui.theme.DevanagariHeadingStyle
import com.example.ui.theme.DevanagariSubStyle
import com.example.ui.theme.LavenderDeep
import com.example.ui.theme.LavenderSilk
import com.example.ui.theme.LightGoldFoil
import com.example.ui.theme.PlumMuted
import com.example.ui.theme.RosewoodInk
import com.example.ui.theme.SoftGoldBorder
import com.example.ui.theme.WarmCream

@Composable
fun HeroSection(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(top = 12.dp, bottom = 16.dp),
        contentAlignment = Alignment.Center,
    ) {
        // Rotating mandala watermark anchored behind the hero blessing
        RotatingMandalaWatermark(
            modifier = Modifier
                .size(340.dp)
                .align(Alignment.TopCenter),
            primaryColor = ChampagneGold,
            secondaryColor = LavenderDeep,
            alpha = 0.16f,
        )

        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            FloralGarlandTop(modifier = Modifier.fillMaxWidth())

            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                shape = RoundedCornerShape(30.dp),
                color = CardIvory.copy(alpha = 0.94f),
                border = BorderStroke(1.5.dp, SoftGoldBorder),
                shadowElevation = 6.dp,
            ) {
                Box {
                    GoldCornerFiligree(
                        modifier = Modifier.matchParentSize(),
                        color = ChampagneGold.copy(alpha = 0.7f),
                        cornerSize = 28.dp,
                    )

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 24.dp, vertical = 32.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Text(
                            text = WeddingConfig.BLESSING_DEVA,
                            style = DevanagariSubStyle,
                            color = AntiqueGold,
                            textAlign = TextAlign.Center,
                        )
                        Text(
                            text = WeddingConfig.BLESSING_EN.uppercase(),
                            style = MaterialTheme.typography.labelMedium,
                            color = LavenderDeep,
                            letterSpacing = 2.sp,
                            textAlign = TextAlign.Center,
                        )

                        OrnateGoldDivider()

                        // Hero Couple Illustration in scalloped window
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .aspectRatio(4f / 3f),
                            shape = RoundedCornerShape(22.dp),
                            border = BorderStroke(2.dp, SoftGoldBorder),
                            shadowElevation = 4.dp,
                        ) {
                            WeddingAsyncImage(
                                resId = WeddingConfig.COUPLE_IMAGE_RES,
                                overrideUrl = WeddingConfig.COUPLE_HERO_IMAGE_URL,
                                contentDescription = "Illustrated portrait of Divya and Vinod exchanging garlands",
                                modifier = Modifier.fillMaxSize(),
                            )
                        }

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = WeddingConfig.SHUBH_VIVAH_DEVA,
                            style = DevanagariHeadingStyle,
                            color = BlushDeep,
                            textAlign = TextAlign.Center,
                        )

                        Text(
                            text = "${WeddingConfig.BRIDE_SHORT} \u2764\uFE0F ${WeddingConfig.GROOM_SHORT}",
                            style = MaterialTheme.typography.displayLarge.copy(
                                fontSize = 38.sp,
                                lineHeight = 44.sp,
                            ),
                            color = RosewoodInk,
                            textAlign = TextAlign.Center,
                        )

                        Text(
                            text = WeddingConfig.HERO_INVITE_TEXT,
                            style = MaterialTheme.typography.bodyLarge.copy(fontStyle = FontStyle.Italic),
                            color = PlumMuted,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(horizontal = 4.dp),
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        // Highlighted Date & Venue Banner
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(18.dp),
                            color = WarmCream,
                            border = BorderStroke(1.dp, SoftGoldBorder.copy(alpha = 0.85f)),
                        ) {
                            Column(
                                modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(6.dp),
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.Center,
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.CalendarMonth,
                                        contentDescription = null,
                                        tint = AntiqueGold,
                                        modifier = Modifier.size(18.dp),
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = WeddingConfig.MAIN_DATE_DISPLAY,
                                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                        color = RosewoodInk,
                                    )
                                }
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.Center,
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.LocationOn,
                                        contentDescription = null,
                                        tint = BlushDeep,
                                        modifier = Modifier.size(18.dp),
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = WeddingConfig.MAIN_VENUE_SHORT,
                                        style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
                                        color = PlumMuted,
                                        textAlign = TextAlign.Center,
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
fun CoupleSection(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        SectionHeader(
            devanagari = "वर एवं वधू",
            eyebrow = "THE HAPPY COUPLE",
            title = "Two Souls, One Destiny",
        )

        Spacer(modifier = Modifier.height(18.dp))

        BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
            val useSideBySide = maxWidth >= 500.dp
            if (useSideBySide) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalAlignment = Alignment.Top,
                ) {
                    CouplePortraitCard(
                        role = "THE BRIDE",
                        name = WeddingConfig.BRIDE_NAME,
                        parentsLine = "Daughter of\n${WeddingConfig.BRIDE_FATHER} &\n${WeddingConfig.BRIDE_MOTHER}",
                        imageRes = WeddingConfig.BRIDE_IMAGE_RES,
                        overrideUrl = WeddingConfig.BRIDE_IMAGE_URL,
                        contentDescription = stringResource(R.string.cd_bride_portrait),
                        tintBrush = Brush.verticalGradient(listOf(BlushPetal.copy(alpha = 0.6f), CardIvory)),
                        modifier = Modifier.weight(1f),
                    )
                    CouplePortraitCard(
                        role = "THE GROOM",
                        name = WeddingConfig.GROOM_NAME,
                        parentsLine = "Son of\n${WeddingConfig.GROOM_FATHER} &\n${WeddingConfig.GROOM_MOTHER}",
                        imageRes = WeddingConfig.GROOM_IMAGE_RES,
                        overrideUrl = WeddingConfig.GROOM_IMAGE_URL,
                        contentDescription = stringResource(R.string.cd_groom_portrait),
                        tintBrush = Brush.verticalGradient(listOf(LavenderSilk.copy(alpha = 0.65f), CardIvory)),
                        modifier = Modifier.weight(1f),
                    )
                }
            } else {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(14.dp),
                ) {
                    CouplePortraitCard(
                        role = "THE BRIDE",
                        name = WeddingConfig.BRIDE_NAME,
                        parentsLine = "Daughter of ${WeddingConfig.BRIDE_FATHER}\n& ${WeddingConfig.BRIDE_MOTHER}",
                        imageRes = WeddingConfig.BRIDE_IMAGE_RES,
                        overrideUrl = WeddingConfig.BRIDE_IMAGE_URL,
                        contentDescription = stringResource(R.string.cd_bride_portrait),
                        tintBrush = Brush.verticalGradient(listOf(BlushPetal.copy(alpha = 0.55f), CardIvory)),
                        modifier = Modifier.fillMaxWidth(),
                    )

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center,
                        modifier = Modifier.padding(vertical = 2.dp),
                    ) {
                        Box(
                            modifier = Modifier
                                .width(44.dp)
                                .height(1.dp)
                                .background(SoftGoldBorder),
                        )
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = BlushPetal,
                            border = BorderStroke(1.dp, SoftGoldBorder),
                            modifier = Modifier.padding(horizontal = 10.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Favorite,
                                contentDescription = null,
                                tint = BlushDeep,
                                modifier = Modifier
                                    .padding(8.dp)
                                    .size(18.dp),
                            )
                        }
                        Box(
                            modifier = Modifier
                                .width(44.dp)
                                .height(1.dp)
                                .background(SoftGoldBorder),
                        )
                    }

                    CouplePortraitCard(
                        role = "THE GROOM",
                        name = WeddingConfig.GROOM_NAME,
                        parentsLine = "Son of ${WeddingConfig.GROOM_FATHER}\n& ${WeddingConfig.GROOM_MOTHER}",
                        imageRes = WeddingConfig.GROOM_IMAGE_RES,
                        overrideUrl = WeddingConfig.GROOM_IMAGE_URL,
                        contentDescription = stringResource(R.string.cd_groom_portrait),
                        tintBrush = Brush.verticalGradient(listOf(LavenderSilk.copy(alpha = 0.6f), CardIvory)),
                        modifier = Modifier.fillMaxWidth(),
                    )
                }
            }
        }
    }
}

@Composable
private fun CouplePortraitCard(
    role: String,
    name: String,
    parentsLine: String,
    @DrawableRes imageRes: Int,
    overrideUrl: String?,
    contentDescription: String,
    tintBrush: Brush,
    modifier: Modifier = Modifier,
) {
    val archShape = remember { MughalArchShape() }

    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(26.dp),
        color = CardIvory,
        border = BorderStroke(1.2.dp, SoftGoldBorder),
        shadowElevation = 5.dp,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(tintBrush)
                .padding(horizontal = 20.dp, vertical = 22.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                text = role,
                style = MaterialTheme.typography.labelMedium,
                color = AntiqueGold,
                letterSpacing = 2.sp,
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Ornate scalloped Mughal arch portrait frame
            Box(
                modifier = Modifier
                    .fillMaxWidth(0.78f)
                    .aspectRatio(3f / 4f)
                    .background(LightGoldFoil.copy(alpha = 0.45f), archShape)
                    .border(2.5.dp, ChampagneGold, archShape)
                    .padding(5.dp)
                    .clip(archShape),
            ) {
                WeddingAsyncImage(
                    resId = imageRes,
                    overrideUrl = overrideUrl,
                    contentDescription = contentDescription,
                    alignment = Alignment.TopCenter,
                    modifier = Modifier.fillMaxSize(),
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = name,
                style = MaterialTheme.typography.displaySmall.copy(fontSize = 25.sp),
                color = RosewoodInk,
                textAlign = TextAlign.Center,
            )

            OrnateGoldDivider(modifier = Modifier.padding(vertical = 4.dp))

            Text(
                text = parentsLine,
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontWeight = FontWeight.Medium,
                    lineHeight = 22.sp,
                ),
                color = PlumMuted,
                textAlign = TextAlign.Center,
            )
        }
    }
}

@Composable
fun SectionHeader(
    devanagari: String,
    eyebrow: String,
    title: String,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        Text(
            text = devanagari,
            style = DevanagariSubStyle,
            color = AntiqueGold,
            textAlign = TextAlign.Center,
        )
        Text(
            text = eyebrow,
            style = MaterialTheme.typography.labelMedium,
            color = LavenderDeep,
            letterSpacing = 2.2.sp,
            textAlign = TextAlign.Center,
        )
        Text(
            text = title,
            style = MaterialTheme.typography.displayMedium.copy(fontSize = 29.sp),
            color = RosewoodInk,
            textAlign = TextAlign.Center,
        )
        OrnateGoldDivider(modifier = Modifier.padding(top = 2.dp))
    }
}
