import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateIntAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.unit.dp

@Composable
fun StatCard(stat: StatItem, visible: Boolean) {
    val elevation by animateDpAsState(
        targetValue = if (visible) 4.dp else 0.dp,
        animationSpec = spring(),
    )

    AnimatedVisibility(
        visible = visible,
        enter = fadeIn(animationSpec = spring(dampingRatio = 0.6f, stiffness = 200f)) +
            slideInVertically(
                initialOffsetY = { it / 2 },
                animationSpec = spring(dampingRatio = 0.6f, stiffness = 200f),
            ),
    ) {
        var animateValue by remember { mutableStateOf(false) }
        LaunchedEffect(Unit) { animateValue = true }

        val animatedValue by animateIntAsState(
            targetValue = if (animateValue) stat.value else 0,
            animationSpec = tween(durationMillis = 1000),
        )

        Card(
            modifier = Modifier
                .width(180.dp)
                .shadow(elevation, RoundedCornerShape(12.dp)),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface,
            ),
        ) {
            Column(modifier = Modifier.fillMaxWidth()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(4.dp)
                        .background(stat.color),
                )
                Column(
                    modifier = Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Text(
                        text = stat.label,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                    )
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = "${stat.prefix}${animatedValue}${stat.suffix}",
                        style = MaterialTheme.typography.headlineMedium,
                        color = stat.color,
                    )
                }
            }
        }
    }
}
