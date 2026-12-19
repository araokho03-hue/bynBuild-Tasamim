package com.example.assetshub

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.dp

/** صورة مصغرة مؤقتة (تدرج + أيقونة). لاحقاً تُستبدل بصورة من thumbnailUrl عبر Coil. */
@Composable
fun Thumb(s: Section, modifier: Modifier, shape: Shape, iconSize: Int = 28) {
    Box(
        modifier.clip(shape).background(Brush.linearGradient(listOf(s.c1, s.c2))),
        contentAlignment = Alignment.Center
    ) {
        Icon(s.icon, null, tint = Color.White.copy(alpha = 0.92f), modifier = Modifier.size(iconSize.dp))
    }
}

@Composable
fun SectionCard(s: Section, onClick: () -> Unit) {
    Card(
        onClick = onClick, shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(Modifier.padding(10.dp)) {
            Thumb(s, Modifier.fillMaxWidth().height(96.dp), RoundedCornerShape(16.dp), 40)
            Spacer(Modifier.height(10.dp))
            Text(s.title, style = MaterialTheme.typography.titleSmall, maxLines = 2, minLines = 2)
            Text(s.subtitle, style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1)
        }
    }
}

@Composable
fun ItemCard(item: AssetItem, onClick: () -> Unit) {
    val s = Repository.section(item.sectionId)
    Card(
        onClick = onClick, shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(Modifier.padding(8.dp)) {
            Box {
                Thumb(s, Modifier.fillMaxWidth().height(110.dp), RoundedCornerShape(14.dp), 36)
                if (item.featured) {
                    Icon(Icons.Rounded.Star, "مميز", tint = Color(0xFFFFC145),
                        modifier = Modifier.padding(6.dp).size(22.dp).align(Alignment.TopStart)
                            .background(Color.Black.copy(0.35f), CircleShape).padding(2.dp))
                }
            }
            Spacer(Modifier.height(8.dp))
            Text(item.title, style = MaterialTheme.typography.titleSmall, maxLines = 1)
            Text("${item.downloads} تحميل", style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}
