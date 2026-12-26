package com.example.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.audio.AmbientMusicEngine
import com.example.data.AttendanceOption
import com.example.data.CountdownState
import com.example.data.GalleryItem
import com.example.data.RsvpState
import com.example.data.WeddingConfig
import com.example.data.WeddingEvent
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import java.util.Calendar
import java.util.TimeZone

class InvitationViewModel : ViewModel() {

    private val musicEngine = AmbientMusicEngine()

    private val _isCurtainOpen = MutableStateFlow(false)
    val isCurtainOpen: StateFlow<Boolean> = _isCurtainOpen.asStateFlow()

    private val _isMusicPlaying = MutableStateFlow(false)
    val isMusicPlaying: StateFlow<Boolean> = _isMusicPlaying.asStateFlow()

    private val _countdown = MutableStateFlow(computeCountdown())
    val countdown: StateFlow<CountdownState> = _countdown.asStateFlow()

    private val _selectedEvent = MutableStateFlow<WeddingEvent?>(null)
    val selectedEvent: StateFlow<WeddingEvent?> = _selectedEvent.asStateFlow()

    private val _lightboxIndex = MutableStateFlow<Int?>(null)
    val lightboxIndex: StateFlow<Int?> = _lightboxIndex.asStateFlow()

    private val _rsvpState = MutableStateFlow(RsvpState())
    val rsvpState: StateFlow<RsvpState> = _rsvpState.asStateFlow()

    private var resumeMusicOnForeground = false

    init {
        startCountdownTicker()
    }

    private fun startCountdownTicker() {
        viewModelScope.launch {
            while (isActive) {
                _countdown.value = computeCountdown()
                delay(1000L)
            }
        }
    }

    private fun computeCountdown(): CountdownState {
        val tz = TimeZone.getTimeZone(WeddingConfig.TARGET_TIMEZONE_ID)
        val target = Calendar.getInstance(tz).apply {
            set(Calendar.YEAR, WeddingConfig.TARGET_YEAR)
            set(Calendar.MONTH, WeddingConfig.TARGET_MONTH - 1)
            set(Calendar.DAY_OF_MONTH, WeddingConfig.TARGET_DAY)
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }
        val diffMillis = target.timeInMillis - System.currentTimeMillis()
        if (diffMillis <= 0L) {
            return CountdownState(isEventDayOrPast = true)
        }
        val totalSeconds = diffMillis / 1000L
        val days = totalSeconds / 86400L
        val hours = (totalSeconds % 86400L) / 3600L
        val minutes = (totalSeconds % 3600L) / 60L
        val seconds = totalSeconds % 60L
        return CountdownState(
            days = days,
            hours = hours,
            minutes = minutes,
            seconds = seconds,
            isEventDayOrPast = false,
        )
    }

    fun openInvitation(startMusic: Boolean) {
        if (_isCurtainOpen.value) return
        _isCurtainOpen.value = true
        if (startMusic && !_isMusicPlaying.value) {
            _isMusicPlaying.value = true
            musicEngine.start()
        }
    }

    fun toggleMusic() {
        val next = !_isMusicPlaying.value
        _isMusicPlaying.value = next
        if (next) {
            musicEngine.start()
        } else {
            musicEngine.stop()
        }
    }

    fun onAppBackground() {
        resumeMusicOnForeground = _isMusicPlaying.value
        if (_isMusicPlaying.value) {
            musicEngine.stop()
        }
    }

    fun onAppForeground() {
        if (resumeMusicOnForeground && _isMusicPlaying.value) {
            musicEngine.start()
        }
    }

    fun selectEvent(event: WeddingEvent?) {
        _selectedEvent.value = event
    }

    fun openLightbox(item: GalleryItem) {
        val idx = WeddingConfig.galleryItems.indexOfFirst { it.id == item.id }
        if (idx >= 0) _lightboxIndex.value = idx
    }

    fun closeLightbox() {
        _lightboxIndex.value = null
    }

    fun nextLightboxPhoto() {
        val current = _lightboxIndex.value ?: return
        _lightboxIndex.value = (current + 1) % WeddingConfig.galleryItems.size
    }

    fun previousLightboxPhoto() {
        val current = _lightboxIndex.value ?: return
        val size = WeddingConfig.galleryItems.size
        _lightboxIndex.value = (current - 1 + size) % size
    }

    fun updateRsvpName(value: String) {
        _rsvpState.update { it.copy(fullName = value, nameError = null) }
    }

    fun updateRsvpMobile(value: String) {
        _rsvpState.update { it.copy(mobileNumber = value) }
    }

    fun updateAttendance(option: AttendanceOption) {
        _rsvpState.update { it.copy(attendance = option) }
    }

    fun toggleRsvpEvent(eventId: String) {
        _rsvpState.update { state ->
            val updated = if (state.selectedEventIds.contains(eventId)) {
                state.selectedEventIds - eventId
            } else {
                state.selectedEventIds + eventId
            }
            state.copy(selectedEventIds = updated)
        }
    }

    fun updateRsvpWishes(value: String) {
        _rsvpState.update { it.copy(wishes = value) }
    }

    fun requestPreviewRsvp(requiredErrorText: String) {
        if (_rsvpState.value.fullName.trim().isEmpty()) {
            _rsvpState.update { it.copy(nameError = requiredErrorText) }
            return
        }
        _rsvpState.update { it.copy(showPreviewModal = true, nameError = null) }
    }

    fun requestConfirmRsvp(requiredErrorText: String) {
        if (_rsvpState.value.fullName.trim().isEmpty()) {
            _rsvpState.update { it.copy(nameError = requiredErrorText) }
            return
        }
        _rsvpState.update {
            it.copy(
                showPreviewModal = false,
                showConfirmedModal = true,
                nameError = null,
            )
        }
    }

    fun dismissRsvpPreview() {
        _rsvpState.update { it.copy(showPreviewModal = false) }
    }

    fun dismissRsvpConfirmed() {
        _rsvpState.update { it.copy(showConfirmedModal = false) }
    }

    fun hasOpenModal(): Boolean {
        return _selectedEvent.value != null ||
            _lightboxIndex.value != null ||
            _rsvpState.value.showPreviewModal ||
            _rsvpState.value.showConfirmedModal
    }

    fun dismissTopModal() {
        when {
            _rsvpState.value.showConfirmedModal -> dismissRsvpConfirmed()
            _rsvpState.value.showPreviewModal -> dismissRsvpPreview()
            _lightboxIndex.value != null -> closeLightbox()
            _selectedEvent.value != null -> selectEvent(null)
        }
    }

    override fun onCleared() {
        super.onCleared()
        musicEngine.release()
    }
}
