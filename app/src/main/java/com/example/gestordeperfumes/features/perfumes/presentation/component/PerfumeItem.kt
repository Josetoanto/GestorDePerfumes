package com.example.gestordeperfumes.features.perfumes.presentation.component

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.gestordeperfumes.features.perfumes.domain.entities.Perfume

@Composable
fun PerfumeItem(
    perfume: Perfume
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = perfume.name, fontWeight = FontWeight.Bold)
            Text(text = "Marca: ${perfume.brand}")
            Text(text = "Stock: ${perfume.stock}")
            Text(text = "Precio: $${perfume.price}")
        }
    }
}
