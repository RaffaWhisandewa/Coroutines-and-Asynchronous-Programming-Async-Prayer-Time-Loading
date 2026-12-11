package com.example.shalatku

import kotlinx.serialization.Serializable

// M18: semua rute berada di SATU NavHost tingkat atas.
// Empat tujuan top-level (bottom bar) + satu layar detail.
@Serializable
object Home

@Serializable
object Tracker

@Serializable
object Tasbih

// Tidak ada import android.util.Log di proyek ini, jadi nama Log aman dipakai.
@Serializable
object Log

@Serializable
data class PrayerDetail(val name: String)
