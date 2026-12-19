package com.example.assetshub

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

data class Section(
    val id: String, val title: String, val subtitle: String,
    val icon: ImageVector, val c1: Color, val c2: Color
)

data class AssetItem(
    val id: String, val sectionId: String, val title: String, val description: String,
    val featured: Boolean = false, val downloads: Int = 0, val views: Int = 0,
    val downloadUrl: String = "", val thumbnailUrl: String = ""
)

// مؤقتاً: بيانات تجريبية. لاحقاً تُستبدل بجلب البيانات من الـ API.
object Repository {
    val sections = listOf(
        Section("fonts", "خطوط نادرة", "عربية وإنجليزية مميزة", Icons.Rounded.FontDownload, Color(0xFF7C5CFF), Color(0xFFB794FF)),
        Section("xml", "مشاريع XML", "جاهزة للتعديل", Icons.Rounded.Code, Color(0xFF2563EB), Color(0xFF38BDF8)),
        Section("alight_filters", "فلاتر Alight Motion", "فلاتر وتأثيرات متنوعة", Icons.Rounded.AutoFixHigh, Color(0xFFE11D74), Color(0xFFFF7AA8)),
        Section("polarr", "فلاتر Polarr", "احترافية للصور", Icons.Rounded.Tune, Color(0xFFF97316), Color(0xFFFFC145)),
        Section("text_motion", "حركات نصوص نادرة", "تأثيرات نصية مميزة", Icons.Rounded.Animation, Color(0xFF0D9488), Color(0xFF5EEAD4)),
        Section("backgrounds", "خلفيات للتصميم", "عالية الجودة", Icons.Rounded.Wallpaper, Color(0xFF4F46E5), Color(0xFF818CF8)),
        Section("videos", "فيديوهات بدون حقوق", "مقاطع للمونتاج", Icons.Rounded.VideoLibrary, Color(0xFFDC2626), Color(0xFFFB923C)),
        Section("black_screen", "ملحقات الشاشة السوداء", "عناصر وخامات جاهزة", Icons.Rounded.Layers, Color(0xFF475569), Color(0xFF94A3B8)),
        Section("rap", "تأثيرات راب نادرة", "لتصاميم الراب", Icons.Rounded.GraphicEq, Color(0xFF9333EA), Color(0xFFF472B6)),
        Section("alight_motion", "حركات عشوائية Alight Motion", "حركات وانتقالات", Icons.Rounded.Shuffle, Color(0xFF16A34A), Color(0xFFA3E635)),
    )

    fun section(id: String) = sections.first { it.id == id }

    fun items(sectionId: String): List<AssetItem> = (1..8).map { n ->
        AssetItem(
            id = "${sectionId}_$n", sectionId = sectionId,
            title = "عنصر تجريبي $n", description = "وصف مختصر للعنصر يظهر هنا عند المعاينة.",
            featured = n == 1, downloads = n * 120, views = n * 540
        )
    }

    fun search(q: String): List<AssetItem> {
        val query = q.trim()
        if (query.isEmpty()) return emptyList()
        return sections.flatMap { s ->
            val sectionHit = s.title.contains(query, ignoreCase = true)
            items(s.id).filter { sectionHit || it.title.contains(query, true) || it.description.contains(query, true) }
        }
    }
}
