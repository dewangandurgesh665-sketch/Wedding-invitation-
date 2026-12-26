package com.example.data

import android.net.Uri
import androidx.annotation.DrawableRes
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import com.example.R
import com.example.ui.theme.BlushPetal
import com.example.ui.theme.LavenderSilk
import com.example.ui.theme.LightGoldFoil
import com.example.ui.theme.MarigoldSoft
import com.example.ui.theme.SoftParchment

/**
 * Single centralized configuration for the wedding invitation.
 * Swap portraits, gallery images, text, venue query, audio URL,
 * or future RSVP webhook endpoint right here without touching UI code.
 */
object WeddingConfig {
    // Auspicious Headers (Dual Script: Devanagari + English)
    const val BLESSING_DEVA = "॥ श्री गणेशाय नमः ॥"
    const val BLESSING_EN = "Shree Ganeshaya Namah"
    const val SHUBH_VIVAH_DEVA = "शुभ विवाह"
    const val SHUBH_VIVAH_EN = "Shubh Vivah"

    // Couple & Families (EXACT details only)
    const val BRIDE_NAME = "Divya Sikka"
    const val BRIDE_SHORT = "Divya"
    const val BRIDE_FATHER = "Mr. Shivdayal Sikka"
    const val BRIDE_MOTHER = "Mrs. Seema Sikka"

    const val GROOM_NAME = "Vinod Yadav"
    const val GROOM_SHORT = "Vinod"
    const val GROOM_FATHER = "Mr. Subhash Yadav"
    const val GROOM_MOTHER = "Mrs. Meena Yadav"

    // Invitation Text
    const val HERO_INVITE_TEXT =
        "With the heavenly blessings of the Almighty and our elders, Divya \u2764\uFE0F Vinod cordially invite you to celebrate their union."

    // Main Wedding Date & Location (EXACT details only)
    const val MAIN_DATE_DISPLAY = "January 27, 2027"
    const val WEDDING_LOCATION = "Malviya Nagar, Durg, Chhattisgarh"
    const val MAIN_VENUE_NAME = "Maharashtra Mandal"
    const val MAIN_VENUE_SHORT = "Maharashtra Mandal, Malviya Nagar, Durg"
    const val MAIN_VENUE_FULL = "Maharashtra Mandal, Malviya Nagar, Durg, Chhattisgarh"

    // Countdown target: January 27, 2027 00:00:00 IST (UTC+05:30)
    const val TARGET_YEAR = 2027
    const val TARGET_MONTH = 1 // January (1-indexed)
    const val TARGET_DAY = 27
    const val TARGET_TIMEZONE_ID = "Asia/Kolkata"

    // Replaceable media overrides (set a non-null HTTPS URL to override bundled artwork)
    val BRIDE_IMAGE_URL: String? = null
    val GROOM_IMAGE_URL: String? = null
    val COUPLE_HERO_IMAGE_URL: String? = null
    val CELEBRATION_IMAGE_URL: String? = null

    @DrawableRes val BRIDE_IMAGE_RES = R.drawable.img_bride_divya
    @DrawableRes val GROOM_IMAGE_RES = R.drawable.img_groom_vinod
    @DrawableRes val COUPLE_IMAGE_RES = R.drawable.img_couple_garland
    @DrawableRes val CELEBRATION_IMAGE_RES = R.drawable.img_wedding_celebration

    // Replaceable audio track URL (null plays soft built-in synthesized instrumental melody)
    val CUSTOM_AUDIO_URL: String? = null

    // Optional future RSVP webhook / API endpoint (not connected in preview mode)
    val RSVP_WEBHOOK_URL: String? = null

    // Exact 5 Wedding Events — missing times & venues stay null (never invented)
    val events: List<WeddingEvent> = listOf(
        WeddingEvent(
            id = "engagement",
            title = "Engagement Ceremony",
            hindiSubtitle = "Sagai Samaroh",
            devanagariLabel = "सगाई समारोह",
            date = "November 22, 2026",
            time = null,
            venue = null,
            accentColor = LavenderSilk,
            symbol = EventSymbol.RING,
        ),
        WeddingEvent(
            id = "tel_haldi",
            title = "Tel & Haldi Ceremony",
            hindiSubtitle = "Auspicious Beginning",
            devanagariLabel = "तेल एवं हल्दी",
            date = "January 25, 2027",
            time = "8:30 AM onwards",
            venue = null,
            accentColor = MarigoldSoft,
            symbol = EventSymbol.SUN,
        ),
        WeddingEvent(
            id = "haldi",
            title = "Haldi Ceremony",
            hindiSubtitle = "Golden Blessings",
            devanagariLabel = "हल्दी समारोह",
            date = "January 26, 2027",
            time = null,
            venue = null,
            accentColor = LightGoldFoil,
            symbol = EventSymbol.FLOWER,
        ),
        WeddingEvent(
            id = "wedding",
            title = "Baraat Welcome & Wedding Ceremony",
            hindiSubtitle = "Paanigrahan",
            devanagariLabel = "पाणिग्रहण संस्कार",
            date = "January 27, 2027",
            time = null,
            venue = MAIN_VENUE_SHORT,
            accentColor = BlushPetal,
            symbol = EventSymbol.HEART,
        ),
        WeddingEvent(
            id = "reception",
            title = "Blessing Ceremony & Dinner Reception",
            hindiSubtitle = "Aashirwad Samaroh & Swaruchi Bhoj",
            devanagariLabel = "आशीर्वाद समारोह एवं स्वरुचि भोज",
            date = "January 27, 2027",
            time = "7:00 PM onwards",
            venue = null,
            accentColor = SoftParchment,
            symbol = EventSymbol.CELEBRATION,
        ),
    )

    // Polaroid Gallery ("Little Moments") — replaceable image references & gentle tilts
    val galleryItems: List<GalleryItem> = listOf(
        GalleryItem(
            id = "couple_portraits",
            category = "Couple Portraits",
            caption = "Two hearts woven together in grace & timeless love",
            imageRes = COUPLE_IMAGE_RES,
            imageUrl = COUPLE_HERO_IMAGE_URL,
            tiltDegrees = -3.2f,
            alignment = Alignment.Center,
        ),
        GalleryItem(
            id = "engagement_memories",
            category = "Engagement Memories",
            caption = "Celebrating the promise that began on November 22, 2026",
            imageRes = BRIDE_IMAGE_RES,
            imageUrl = BRIDE_IMAGE_URL,
            tiltDegrees = 2.8f,
            alignment = Alignment.TopCenter,
        ),
        GalleryItem(
            id = "pre_wedding",
            category = "Pre-Wedding",
            caption = "A quiet glimpse of tradition, elegance & joy",
            imageRes = GROOM_IMAGE_RES,
            imageUrl = GROOM_IMAGE_URL,
            tiltDegrees = -2.4f,
            alignment = Alignment.TopCenter,
        ),
        GalleryItem(
            id = "family_moments",
            category = "Family Moments",
            caption = "Beneath the lights of Maharashtra Mandal, surrounded by blessings",
            imageRes = CELEBRATION_IMAGE_RES,
            imageUrl = CELEBRATION_IMAGE_URL,
            tiltDegrees = 3.4f,
            alignment = Alignment.Center,
        ),
    )

    // Real encoded Google Maps search & directions URLs (zero invented GPS coordinates)
    fun googleMapsSearchUrl(): String {
        val query = Uri.encode(MAIN_VENUE_FULL)
        return "https://www.google.com/maps/search/?api=1&query=$query"
    }

    fun googleMapsDirectionsUrl(): String {
        val dest = Uri.encode(MAIN_VENUE_FULL)
        return "https://www.google.com/maps/dir/?api=1&destination=$dest"
    }

    // Pre-filled Google Calendar event link for January 27, 2027 (all-day event)
    fun googleCalendarEventUrl(): String {
        val title = Uri.encode("Wedding of Divya Sikka & Vinod Yadav")
        val details = Uri.encode(
            "With the heavenly blessings of the Almighty and our elders, Divya Sikka & Vinod Yadav cordially invite you to celebrate their union.\n\n" +
                "Baraat Welcome & Wedding Ceremony (Paanigrahan): January 27, 2027\n" +
                "Blessing Ceremony & Dinner Reception: 7:00 PM onwards"
        )
        val location = Uri.encode(MAIN_VENUE_FULL)
        // Google Calendar all-day end date is exclusive (Jan 28, 2027)
        return "https://calendar.google.com/calendar/render?action=TEMPLATE" +
            "&text=$title&dates=20270127/20270128&details=$details&location=$location"
    }
}

enum class EventSymbol {
    RING, SUN, FLOWER, HEART, CELEBRATION
}

data class WeddingEvent(
    val id: String,
    val title: String,
    val hindiSubtitle: String,
    val devanagariLabel: String,
    val date: String,
    val time: String?,
    val venue: String?,
    val accentColor: Color,
    val symbol: EventSymbol,
)

data class GalleryItem(
    val id: String,
    val category: String,
    val caption: String,
    @DrawableRes val imageRes: Int,
    val imageUrl: String?,
    val tiltDegrees: Float,
    val alignment: Alignment = Alignment.Center,
)

enum class AttendanceOption(val label: String) {
    JOYFULLY_ACCEPTS("Joyfully Accepts"),
    REGRETFULLY_DECLINES("Regretfully Declines"),
}

data class RsvpState(
    val fullName: String = "",
    val mobileNumber: String = "",
    val attendance: AttendanceOption = AttendanceOption.JOYFULLY_ACCEPTS,
    val selectedEventIds: Set<String> = setOf("wedding", "reception"),
    val wishes: String = "",
    val nameError: String? = null,
    val showPreviewModal: Boolean = false,
    val showConfirmedModal: Boolean = false,
)

data class CountdownState(
    val days: Long = 0,
    val hours: Long = 0,
    val minutes: Long = 0,
    val seconds: Long = 0,
    val isEventDayOrPast: Boolean = false,
)

enum class InvitationSection(val label: String, val itemIndex: Int) {
    HOME("Home", 0),
    COUPLE("Couple", 1),
    DATE("Date", 2),
    EVENTS("Events", 3),
    FAMILY("Family", 4),
    GALLERY("Gallery", 5),
    VENUE("Venue", 6),
    RSVP("RSVP", 7),
}
