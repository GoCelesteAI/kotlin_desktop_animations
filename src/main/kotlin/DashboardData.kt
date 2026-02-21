import androidx.compose.ui.graphics.Color

data class StatItem(
    val label: String,
    val value: Int,
    val prefix: String = "",
    val suffix: String = "",
    val color: Color,
)

data class ProgressItem(
    val label: String,
    val progress: Float,
    val color: Color,
)

val KotlinPurple = Color(0xFF7F52FF)

val overviewStats = listOf(
    StatItem("Users", 1234, color = Color(0xFF4FC3F7)),
    StatItem("Revenue", 5678, prefix = "$", color = Color(0xFF81C784)),
    StatItem("Orders", 890, color = Color(0xFFFFB74D)),
)

val analyticsStats = listOf(
    StatItem("Page Views", 9421, color = Color(0xFFBA68C8)),
    StatItem("Conversions", 312, color = Color(0xFF4DD0E1)),
    StatItem("Bounce Rate", 34, suffix = "%", color = Color(0xFFE57373)),
)

val overviewProgress = listOf(
    ProgressItem("CPU", 0.72f, Color(0xFF4FC3F7)),
    ProgressItem("Memory", 0.45f, Color(0xFF81C784)),
    ProgressItem("Disk", 0.88f, Color(0xFFFFB74D)),
)

val analyticsProgress = listOf(
    ProgressItem("Uptime", 0.99f, Color(0xFFBA68C8)),
    ProgressItem("Cache Hit", 0.67f, Color(0xFF4DD0E1)),
    ProgressItem("Latency", 0.23f, Color(0xFFE57373)),
)
