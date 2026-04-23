package com.example.utp_tam_2417051013.model

import androidx.annotation.DrawableRes

data class Kendaraan(
    val nama: String,
    val deskripsi: String,
    val harga: Int,
    @DrawableRes val imageRes: Int
)