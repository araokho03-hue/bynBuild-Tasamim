package com.example.assetshub

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(dark: Boolean, onToggleTheme: () -> Unit, onOpenSection: (String) -> Unit) {
    var query by remember { mutableStateOf("") }
    var selected by remember { mutableStateOf<AssetItem?>(null) }
    val results = remember(query) { Repository.search(query) }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            TopAppBar(
                title = { Text("ملحقات التصميم والمونتاج", style = MaterialTheme.typography.titleLarge) },
                actions = {
                    IconButton(onClick = onToggleTheme) {
                        Icon(if (dark) Icons.Rounded.LightMode else Icons.Rounded.DarkMode, "تبديل الوضع")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background)
            )
        }
    ) { pad ->
        Column(Modifier.padding(pad).padding(horizontal = 16.dp)) {
            OutlinedTextField(
                value = query, onValueChange = { query = it },
                modifier = Modifier.fillMaxWidth(), singleLine = true,
                placeholder = { Text("ابحث عن خط أو فلتر أو حركة") },
                leadingIcon = { Icon(Icons.Rounded.Search, null) },
                trailingIcon = {
                    if (query.isNotEmpty()) IconButton({ query = "" }) { Icon(Icons.Rounded.Close, "مسح") }
                },
                shape = RoundedCornerShape(18.dp)
            )
            Spacer(Modifier.height(14.dp))
            if (query.isBlank()) {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(bottom = 24.dp)
                ) {
                    items(Repository.sections, key = { it.id }) { s ->
                        SectionCard(s) { onOpenSection(s.id) }
                    }
                }
            } else if (results.isEmpty()) {
                Text("لا توجد نتائج لـ «$query». جرّب كلمة أخرى.", color = MaterialTheme.colorScheme.onSurfaceVariant)
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp), contentPadding = PaddingValues(bottom = 24.dp)) {
                    items(results, key = { it.id }) { item ->
                        ItemRow(item) { selected = item }
                    }
                }
            }
        }
    }
    selected?.let { ItemPreviewSheet(it) { selected = null } }
}

@Composable
private fun ItemRow(item: AssetItem, onClick: () -> Unit) {
    val s = Repository.section(item.sectionId)
    Card(onClick = onClick, shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
        Row(Modifier.padding(10.dp), verticalAlignment = Alignment.CenterVertically) {
            Thumb(s, Modifier.size(56.dp), RoundedCornerShape(12.dp))
            Spacer(Modifier.width(12.dp))
            Column {
                Text(item.title, style = MaterialTheme.typography.titleSmall)
                Text(s.title, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
    }
}
