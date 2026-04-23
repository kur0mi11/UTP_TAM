@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.utp_tam_2417051013

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.utp_tam_2417051013.model.Kendaraan
import com.example.utp_tam_2417051013.model.KendaraanSource
import com.example.utp_tam_2417051013.ui.theme.UTP_TAM_2417051013Theme
import java.text.NumberFormat
import java.util.Locale

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UTP_TAM_2417051013Theme {
                Scaffold(
                    topBar = {
                        CenterAlignedTopAppBar(
                            title = {
                                Text(
                                    "BARKAS",
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF004D40)
                                )
                            }
                        )
                    }
                ) { innerPadding ->
                    BarkasScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun BarkasScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFF5F5F5))
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text(
            "Rekomendasi Pilihan",
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            items(KendaraanSource.dummyKendaraan.take(3)) { kendaraan ->
                RekomendasiItem(kendaraan)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            "Seluruh Barang Bekas",
            fontWeight = FontWeight.Bold,
            fontSize = 18.sp,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        KendaraanSource.dummyKendaraan.forEach { kendaraan ->
            BarangBekasItem(kendaraan)
            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
fun RekomendasiItem(kendaraan: Kendaraan) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier.width(160.dp)
    ) {
        Box(modifier = Modifier.padding(8.dp)) {
            Column {
                Image(
                    painter = painterResource(kendaraan.imageRes),
                    contentDescription = null,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(100.dp),
                    contentScale = ContentScale.Fit
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = formatRupiah(kendaraan.harga),
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp
                )
                Text(
                    text = kendaraan.nama,
                    fontSize = 12.sp,
                    color = Color.Gray
                )
            }
            Icon(
                imageVector = if (kendaraan.nama.contains("Honda")) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                contentDescription = null,
                tint = if (kendaraan.nama.contains("Honda")) Color.Red else Color.Gray,
                modifier = Modifier.align(Alignment.TopEnd).size(20.dp)
            )
        }
    }
}

@Composable
fun BarangBekasItem(kendaraan: Kendaraan) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(kendaraan.imageRes),
                contentDescription = null,
                modifier = Modifier
                    .size(100.dp)
                    .clip(RoundedCornerShape(8.dp)),
                contentScale = ContentScale.Fit
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = formatRupiah(kendaraan.harga),
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
                Text(
                    text = kendaraan.nama,
                    fontSize = 14.sp,
                    color = Color.Gray
                )
                Spacer(modifier = Modifier.height(12.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        Icons.Default.LocationOn,
                        contentDescription = null,
                        tint = Color.Gray,
                        modifier = Modifier.size(14.dp)
                    )
                    Text(
                        " Yogyakarta",
                        fontSize = 12.sp,
                        color = Color.Gray
                    )
                }
            }
            Icon(
                imageVector = if (kendaraan.nama.contains("Honda")) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                contentDescription = null,
                tint = if (kendaraan.nama.contains("Honda")) Color.Red else Color.Gray,
                modifier = Modifier.align(Alignment.Top).size(24.dp)
            )
        }
    }
}

fun formatRupiah(number: Int): String {
    val localeID = Locale("in", "ID")
    val format = NumberFormat.getCurrencyInstance(localeID)
    return format.format(number.toLong()).replace(",00", "").replace("Rp", "Rp ")
}

@Preview(showBackground = true)
@Composable
fun BarkasPreview() {
    UTP_TAM_2417051013Theme {
        BarkasScreen()
    }
}