package com.example.assetshub

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SectionScreen(sectionId: String, onBack: () -> Unit) {
    val section = remember { Repository.section(sectionId) }
    val items = remember { Repository.items(sectionId) }
    var selected by remember { mutableStateOf<AssetItem?>(null) }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            TopAppBar(
                title = { Text(section.title) },
                navigationIcon = { IconButton(onBack) { Icon(Icons.AutoMirrored.Rounded.ArrowBack, "رجوع") } },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background)
            )
        }
    ) { pad ->
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier.padding(pad),
            contentPadding = PaddingValues(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(items, key = { it.id }) { ItemCard(it) { selected = it } }
        }
    }
    selected?.let { ItemPreviewSheet(it) { selected = null } }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ItemPreviewSheet(item: AssetItem, onDismiss: () -> Unit) {
    val ctx = LocalContext.current
    val s = Repository.section(item.sectionId)
    ModalBottomSheet(onDismissRequest = onDismiss, containerColor = MaterialTheme.colorScheme.surface) {
        Column(Modifier.padding(horizontal = 20.dp).padding(bottom = 28.dp)) {
            Thumb(s, Modifier.fillMaxWidth().height(180.dp), RoundedCornerShape(20.dp), 56)
            Spacer(Modifier.height(16.dp))
            Text(item.title, style = MaterialTheme.typography.titleLarge)
            Spacer(Modifier.height(4.dp))
            Text(item.description, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Spacer(Modifier.height(10.dp))
            Text("${item.views} مشاهدة  •  ${item.downloads} تحميل", style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant)
            Spacer(Modifier.height(18.dp))
            Button(
                onClick = {
                    if (item.downloadUrl.isNotBlank())
                        ctx.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(item.downloadUrl)))
                },
                modifier = Modifier.fillMaxWidth().height(52.dp), shape = RoundedCornerShape(16.dp)
            ) {
                Icon(Icons.Rounded.Download, null)
                Spacer(Modifier.width(8.dp))
                Text("تحميل")
            }
        }
    }
}
