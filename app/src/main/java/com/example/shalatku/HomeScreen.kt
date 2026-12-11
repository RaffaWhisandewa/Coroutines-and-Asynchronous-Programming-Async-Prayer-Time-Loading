package com.example.shalatku

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreen(
    prayers: List<Prayer>,
    prayerTimes: PrayerTimesUiState,
    onRefreshPrayerTimes: () -> Unit,
    isLoading: Boolean,
    errorMessage: String?,
    reminder: String?,
    onLoad: () -> Unit,
    onLoadWithError: () -> Unit,
    onCancel: () -> Unit,
    modifier: Modifier = Modifier
) {
    // Scrollable: kartu shalat + kontrol + section HW13 tidak selalu muat satu layar.
    Column(modifier.verticalScroll(rememberScrollState()).padding(16.dp)) {
        Text("Shalatku", style = MaterialTheme.typography.headlineMedium)
        Text("Today's prayer times", style = MaterialTheme.typography.bodyMedium)
        Spacer(Modifier.height(8.dp))

        // Coroutines assignment: Load / Load (fail) / Cancel.
        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            val buttonPadding = PaddingValues(horizontal = 8.dp, vertical = 8.dp)
            Button(
                onClick = onLoad,
                contentPadding = buttonPadding,
                modifier = Modifier.weight(1f)
            ) { Text("Load", maxLines = 1) }
            Button(
                onClick = onLoadWithError,
                contentPadding = buttonPadding,
                modifier = Modifier.weight(1f)
            ) { Text("Load (fail)", maxLines = 1) }
            Button(
                onClick = onCancel,
                contentPadding = buttonPadding,
                modifier = Modifier.weight(1f)
            ) { Text("Cancel", maxLines = 1) }
        }

        if (isLoading) {
            Spacer(Modifier.height(8.dp))
            CircularProgressIndicator()
        }
        errorMessage?.let { msg ->
            Spacer(Modifier.height(8.dp))
            Text("Error: $msg", color = MaterialTheme.colorScheme.error)
        }
        reminder?.let { r ->
            Spacer(Modifier.height(8.dp))
            Text(r, style = MaterialTheme.typography.bodySmall)
        }

        Spacer(Modifier.height(16.dp))
        prayers.forEach { prayer -> PrayerCard(prayer) }
        PrayerTimesSection(state = prayerTimes, onRefresh = onRefreshPrayerTimes)
    }
}

@Composable
fun PrayerCard(prayer: Prayer) {
    Card(Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
        Row(
            Modifier.fillMaxWidth().padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(prayer.name, style = MaterialTheme.typography.titleMedium)
            Text(prayer.time, style = MaterialTheme.typography.titleMedium)
        }
    }
}
