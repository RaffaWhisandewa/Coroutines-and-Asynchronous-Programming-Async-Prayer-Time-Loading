package com.example.shalatku

data class SalatKuUiState(
    val prayers: List<Prayer> = samplePrayers,
    val donePrayers: List<String> = emptyList(),
    val tasbihCount: Int = 0,
    val completedRounds: Int = 0,
    val roundSize: Int = 33,
    val prayerTimes: PrayerTimesUiState = PrayerTimesUiState.Success(samplePrayers),
    // Coroutines assignment: async loading state for the Home screen.
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val reminder: String? = null,
) {
    val doneCount: Int
        get() = donePrayers.size
}
