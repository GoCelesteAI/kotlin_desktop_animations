import androidx.compose.animation.Crossfade
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay

@Composable
fun AnimatedDashboard() {
    var selectedTab by remember { mutableIntStateOf(0) }
    var isLoading by remember { mutableStateOf(true) }
    var loadKey by remember { mutableIntStateOf(0) }
    val tabs = listOf("Overview", "Analytics")

    LaunchedEffect(loadKey) {
        isLoading = true
        delay(1500)
        isLoading = false
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background,
    ) {
        Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
            // Tab bar
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                tabs.forEachIndexed { index, title ->
                    val textColor by animateColorAsState(
                        targetValue = if (selectedTab == index) KotlinPurple else Color.Gray,
                        animationSpec = tween(300),
                    )
                    TextButton(onClick = {
                        if (selectedTab != index) {
                            selectedTab = index
                            loadKey++
                        }
                    }) {
                        Text(title, color = textColor)
                    }
                }
                Spacer(Modifier.weight(1f))
                IconButton(onClick = { loadKey++ }) {
                    Icon(
                        Icons.Default.Refresh,
                        contentDescription = "Refresh",
                        tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                    )
                }
                Spacer(Modifier.width(8.dp))
                PulsingDot(color = Color(0xFF4CAF50))
            }

            Spacer(Modifier.height(16.dp))

            // Content area
            Crossfade(
                targetState = selectedTab,
                animationSpec = tween(500),
                modifier = Modifier.weight(1f),
            ) { tab ->
                if (isLoading) {
                    LoadingSkeleton()
                } else {
                    val stats = if (tab == 0) overviewStats else analyticsStats
                    val progress = if (tab == 0) overviewProgress else analyticsProgress
                    DashboardContent(stats, progress)
                }
            }
        }
    }
}

@Composable
fun DashboardContent(stats: List<StatItem>, progress: List<ProgressItem>) {
    val cardVisible = remember { mutableStateListOf(false, false, false) }

    LaunchedEffect(stats) {
        cardVisible.indices.forEach { cardVisible[it] = false }
        for (i in cardVisible.indices) {
            delay(300)
            cardVisible[i] = true
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
    ) {
        // Stat cards row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterHorizontally),
        ) {
            stats.forEachIndexed { index, stat ->
                StatCard(stat = stat, visible = cardVisible.getOrElse(index) { false })
            }
        }

        Spacer(Modifier.height(32.dp))

        // Progress rings row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(32.dp, Alignment.CenterHorizontally),
        ) {
            progress.forEach { item ->
                ProgressRing(item = item, animate = cardVisible.all { it })
            }
        }

        Spacer(Modifier.height(24.dp))

        // Expandable details section
        ExpandableSection(title = "Details") {
            Text(
                text = "System performance metrics are within normal operating parameters. " +
                    "All services are running and responsive. Last updated just now.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
            )
        }
    }
}
