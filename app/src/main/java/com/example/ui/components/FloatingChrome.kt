package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.InvitationSection
import com.example.ui.theme.AntiqueGold
import com.example.ui.theme.BlushPetal
import com.example.ui.theme.CardIvory
import com.example.ui.theme.ChampagneGold
import com.example.ui.theme.LightGoldFoil
import com.example.ui.theme.PlumMuted
import com.example.ui.theme.RosewoodInk
import com.example.ui.theme.SoftGoldBorder

/**
 * Floating top-right glassmorphic music toggle button with animated equalizer bars.
 */
@Composable
fun FloatingMusicButton(
    isPlaying: Boolean,
    onToggle: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val cd = if (isPlaying) {
        stringResource(R.string.cd_toggle_music_pause)
    } else {
        stringResource(R.string.cd_toggle_music_play)
    }

    Surface(
        modifier = modifier
            .testTag("music_toggle_button")
            .semantics { contentDescription = cd }
            .clickable(onClick = onToggle),
        shape = RoundedCornerShape(28.dp),
        color = CardIvory.copy(alpha = 0.9f),
        border = BorderStroke(1.2.dp, ChampagneGold),
        shadowElevation = 8.dp,
    ) {
        Row(
            modifier = Modifier
                .height(48.dp)
                .padding(horizontal = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
        ) {
            Icon(
                imageVector = if (isPlaying) Icons.Rounded.Pause else Icons.Rounded.PlayArrow,
                contentDescription = null,
                tint = AntiqueGold,
                modifier = Modifier.size(20.dp),
            )
            Spacer(modifier = Modifier.width(6.dp))
            SoundWaveBars(
                isPlaying = isPlaying,
                color = AntiqueGold,
            )
        }
    }
}

/**
 * Floating glassmorphic bottom navigation pill with smooth-scroll links to:
 * Home, Couple, Save Date, Events, Gallery, Venue, RSVP.
 */
@Composable
fun FloatingBottomNavPill(
    activeSection: InvitationSection,
    onSectionClick: (InvitationSection) -> Unit,
    modifier: Modifier = Modifier,
) {
    val navSections = listOf(
        InvitationSection.HOME to "Home",
        InvitationSection.COUPLE to "Couple",
        InvitationSection.DATE to "Save Date",
        InvitationSection.EVENTS to "Events",
        InvitationSection.GALLERY to "Gallery",
        InvitationSection.VENUE to "Venue",
        InvitationSection.RSVP to "RSVP",
    )

    Surface(
        modifier = modifier
            .padding(horizontal = 12.dp)
            .testTag("floating_bottom_nav"),
        shape = RoundedCornerShape(30.dp),
        color = CardIvory.copy(alpha = 0.94f),
        border = BorderStroke(1.2.dp, SoftGoldBorder),
        shadowElevation = 10.dp,
    ) {
        Row(
            modifier = Modifier
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 8.dp, vertical = 4.dp),
            horizontalArrangement = Arrangement.spacedBy(2.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            navSections.forEach { (section, label) ->
                val isActive = section == activeSection ||
                    (activeSection == InvitationSection.FAMILY && section == InvitationSection.EVENTS)
                Box(
                    modifier = Modifier
                        .height(48.dp)
                        .testTag("nav_${section.name.lowercase()}")
                        .clickable { onSectionClick(section) }
                        .padding(horizontal = 2.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = if (isActive) BlushPetal.copy(alpha = 0.85f) else CardIvory.copy(alpha = 0f),
                        border = if (isActive) BorderStroke(1.dp, LightGoldFoil) else null,
                    ) {
                        Text(
                            text = label,
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontWeight = if (isActive) FontWeight.Bold else FontWeight.SemiBold,
                                letterSpacing = 0.6.sp,
                            ),
                            color = if (isActive) RosewoodInk else PlumMuted,
                            maxLines = 1,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                        )
                    }
                }
            }
        }
    }
}
