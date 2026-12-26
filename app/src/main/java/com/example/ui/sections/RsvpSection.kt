package com.example.ui.sections

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.MailOutline
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Phone
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.AttendanceOption
import com.example.data.RsvpState
import com.example.data.WeddingConfig
import com.example.data.WeddingEvent
import com.example.ui.components.GoldCornerFiligree
import com.example.ui.theme.AntiqueGold
import com.example.ui.theme.BlushDeep
import com.example.ui.theme.BlushPetal
import com.example.ui.theme.CardIvory
import com.example.ui.theme.ChampagneGold
import com.example.ui.theme.ErrorGarnet
import com.example.ui.theme.LavenderDeep
import com.example.ui.theme.LavenderSilk
import com.example.ui.theme.PlumMuted
import com.example.ui.theme.RosewoodInk
import com.example.ui.theme.SoftGoldBorder
import com.example.ui.theme.WarmCream

@Composable
fun RsvpSection(
    state: RsvpState,
    events: List<WeddingEvent>,
    onNameChange: (String) -> Unit,
    onMobileChange: (String) -> Unit,
    onAttendanceChange: (AttendanceOption) -> Unit,
    onToggleEvent: (String) -> Unit,
    onWishesChange: (String) -> Unit,
    onPreviewClick: () -> Unit,
    onConfirmClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        SectionHeader(
            devanagari = "प्रत्युत्तर एवं आशीर्वाद",
            eyebrow = "KINDLY RESPOND",
            title = "RSVP & Blessings",
        )
        Text(
            text = "Share your presence & heartfelt blessings with the couple",
            style = MaterialTheme.typography.bodyMedium,
            color = PlumMuted,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(top = 6.dp, bottom = 16.dp),
        )

        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(28.dp),
            color = CardIvory,
            border = BorderStroke(1.5.dp, ChampagneGold),
            shadowElevation = 6.dp,
        ) {
            Box {
                GoldCornerFiligree(
                    modifier = Modifier.matchParentSize(),
                    color = SoftGoldBorder.copy(alpha = 0.65f),
                    cornerSize = 24.dp,
                )

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 22.dp, vertical = 26.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                ) {
                    val fieldColors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = AntiqueGold,
                        unfocusedBorderColor = SoftGoldBorder,
                        focusedLabelColor = AntiqueGold,
                        unfocusedLabelColor = PlumMuted,
                        cursorColor = AntiqueGold,
                        focusedContainerColor = WarmCream.copy(alpha = 0.4f),
                        unfocusedContainerColor = WarmCream.copy(alpha = 0.25f),
                    )

                    // Full Name (Required)
                    OutlinedTextField(
                        value = state.fullName,
                        onValueChange = onNameChange,
                        label = { Text("Your Full Name *") },
                        placeholder = { Text("e.g., Ramesh Sharma & Family") },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Rounded.Person,
                                contentDescription = null,
                                tint = AntiqueGold,
                            )
                        },
                        isError = state.nameError != null,
                        supportingText = state.nameError?.let { errorMsg ->
                            {
                                Text(
                                    text = errorMsg,
                                    color = ErrorGarnet,
                                    style = MaterialTheme.typography.bodyMedium,
                                )
                            }
                        },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Words),
                        shape = RoundedCornerShape(16.dp),
                        colors = fieldColors,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("rsvp_name_input"),
                    )

                    // Mobile Number (Optional)
                    OutlinedTextField(
                        value = state.mobileNumber,
                        onValueChange = onMobileChange,
                        label = { Text("Mobile Number (Optional)") },
                        placeholder = { Text("For wedding updates") },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Rounded.Phone,
                                contentDescription = null,
                                tint = AntiqueGold,
                            )
                        },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                        shape = RoundedCornerShape(16.dp),
                        colors = fieldColors,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("rsvp_mobile_input"),
                    )

                    // Will you attend?
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            text = "Will you attend?",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = RosewoodInk,
                        )
                        AttendanceOption.entries.forEach { option ->
                            val selected = state.attendance == option
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("rsvp_attendance_${option.name.lowercase()}")
                                    .clickable { onAttendanceChange(option) },
                                shape = RoundedCornerShape(14.dp),
                                color = if (selected) {
                                    if (option == AttendanceOption.JOYFULLY_ACCEPTS) BlushPetal.copy(alpha = 0.65f) else LavenderSilk.copy(alpha = 0.65f)
                                } else {
                                    WarmCream.copy(alpha = 0.35f)
                                },
                                border = BorderStroke(
                                    width = if (selected) 1.4.dp else 1.dp,
                                    color = if (selected) AntiqueGold else SoftGoldBorder.copy(alpha = 0.6f),
                                ),
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 8.dp, vertical = 4.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                ) {
                                    RadioButton(
                                        selected = selected,
                                        onClick = { onAttendanceChange(option) },
                                        colors = RadioButtonDefaults.colors(
                                            selectedColor = AntiqueGold,
                                            unselectedColor = PlumMuted,
                                        ),
                                    )
                                    Text(
                                        text = option.label,
                                        style = MaterialTheme.typography.bodyLarge.copy(
                                            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                                        ),
                                        color = RosewoodInk,
                                    )
                                }
                            }
                        }
                    }

                    // Event Checkboxes (only show when Joyfully Accepts)
                    if (state.attendance == AttendanceOption.JOYFULLY_ACCEPTS) {
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text(
                                text = "Select Events Attending",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                color = RosewoodInk,
                            )
                            events.forEach { event ->
                                val checked = state.selectedEventIds.contains(event.id)
                                Surface(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("rsvp_event_${event.id}")
                                        .clickable { onToggleEvent(event.id) },
                                    shape = RoundedCornerShape(14.dp),
                                    color = if (checked) WarmCream else CardIvory,
                                    border = BorderStroke(
                                        width = 1.dp,
                                        color = if (checked) ChampagneGold else SoftGoldBorder.copy(alpha = 0.5f),
                                    ),
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(end = 12.dp, top = 2.dp, bottom = 2.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                    ) {
                                        Checkbox(
                                            checked = checked,
                                            onCheckedChange = { onToggleEvent(event.id) },
                                            colors = CheckboxDefaults.colors(
                                                checkedColor = AntiqueGold,
                                                uncheckedColor = PlumMuted,
                                                checkmarkColor = CardIvory,
                                            ),
                                        )
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                text = event.title,
                                                style = MaterialTheme.typography.bodyMedium.copy(
                                                    fontWeight = FontWeight.SemiBold,
                                                ),
                                                color = RosewoodInk,
                                            )
                                            Text(
                                                text = event.date + (event.time?.let { " · $it" } ?: ""),
                                                style = MaterialTheme.typography.labelSmall,
                                                color = LavenderDeep,
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }

                    // Wishes & Blessings
                    OutlinedTextField(
                        value = state.wishes,
                        onValueChange = onWishesChange,
                        label = { Text("Wishes & Blessings for the Couple") },
                        placeholder = { Text("Write a warm blessing for Divya & Vinod...") },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Rounded.MailOutline,
                                contentDescription = null,
                                tint = BlushDeep,
                            )
                        },
                        minLines = 3,
                        maxLines = 5,
                        keyboardOptions = KeyboardOptions(capitalization = KeyboardCapitalization.Sentences),
                        shape = RoundedCornerShape(16.dp),
                        colors = fieldColors,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("rsvp_wishes_input"),
                    )

                    // Action Buttons: Preview Reply & Confirm RSVP
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        OutlinedButton(
                            onClick = onPreviewClick,
                            shape = RoundedCornerShape(26.dp),
                            border = BorderStroke(1.4.dp, AntiqueGold),
                            colors = ButtonDefaults.outlinedButtonColors(
                                contentColor = AntiqueGold,
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .testTag("rsvp_preview_button"),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Visibility,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp),
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = stringResource(R.string.btn_preview_reply),
                                style = MaterialTheme.typography.labelLarge,
                            )
                        }

                        Button(
                            onClick = onConfirmClick,
                            shape = RoundedCornerShape(26.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = AntiqueGold,
                                contentColor = CardIvory,
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp)
                                .testTag("rsvp_confirm_button"),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.CheckCircle,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp),
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = stringResource(R.string.btn_confirm_rsvp),
                                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                            )
                        }
                    }

                    Text(
                        text = "Preview mode: Replies are displayed locally without sending to a live server.",
                        style = MaterialTheme.typography.labelSmall.copy(fontStyle = FontStyle.Italic),
                        color = PlumMuted.copy(alpha = 0.85f),
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth(),
                    )
                }
            }
        }

        // Graceful footer closing
        Spacer(modifier = Modifier.height(28.dp))
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            Icon(
                imageVector = Icons.Rounded.Favorite,
                contentDescription = null,
                tint = BlushDeep,
                modifier = Modifier.size(20.dp),
            )
            Text(
                text = "With love & warm regards",
                style = MaterialTheme.typography.bodyMedium.copy(fontStyle = FontStyle.Italic),
                color = PlumMuted,
            )
            Text(
                text = "${WeddingConfig.BRIDE_SHORT} & ${WeddingConfig.GROOM_SHORT}",
                style = MaterialTheme.typography.headlineMedium,
                color = RosewoodInk,
            )
            Text(
                text = "${WeddingConfig.MAIN_DATE_DISPLAY} · Durg, Chhattisgarh",
                style = MaterialTheme.typography.labelMedium,
                color = AntiqueGold,
            )
        }
        Spacer(modifier = Modifier.height(92.dp)) // Clear floating bottom nav pill
    }
}
