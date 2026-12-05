package ru.compose.lab6

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat

private const val LOG_TAG = "ComposeLab6"

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LabApp(onThemeApplied = { dark ->
                val bars = WindowCompat.getInsetsController(window, window.decorView)
                bars.isAppearanceLightStatusBars = !dark
                bars.isAppearanceLightNavigationBars = !dark
            })
        }
    }
}

@Composable
private fun LabApp(
    initialDark: Boolean = isSystemInDarkTheme(),
    onThemeApplied: (Boolean) -> Unit = {},
) {
    var darkTheme by rememberSaveable { mutableStateOf(initialDark) }
    val count = rememberSaveable { mutableIntStateOf(0) }

    SideEffect { onThemeApplied(darkTheme) }

    LabTheme(darkTheme = darkTheme) {
        LabScreen(
            count = count,
            onIncrement = { count.intValue++ },
            darkTheme = darkTheme,
            onThemeChange = { darkTheme = it },
        )
    }
}

@Composable
private fun LabScreen(
    count: State<Int>,
    onIncrement: () -> Unit,
    darkTheme: Boolean,
    onThemeChange: (Boolean) -> Unit,
) {
    SideEffect { Log.d(LOG_TAG, "LabScreen") }

    Surface(color = MaterialTheme.colorScheme.background) {
        Box(
            modifier = Modifier.fillMaxSize().safeDrawingPadding().imePadding(),
            contentAlignment = Alignment.TopCenter,
        ) {
            Column(
                modifier = Modifier
                    .widthIn(max = 540.dp)
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp, vertical = 18.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = stringResource(R.string.course_label),
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary,
                    )
                    Text(
                        text = stringResource(R.string.screen_title),
                        style = MaterialTheme.typography.headlineMedium,
                    )
                }
                Panel(R.string.counter_title) {
                    ClickCounter(count, onIncrement)
                }
                Panel(R.string.input_title) {
                    NameField()
                    Details()
                }
                Panel(R.string.theme_title) {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        FilterChip(
                            selected = !darkTheme,
                            onClick = { onThemeChange(false) },
                            label = { Text(stringResource(R.string.light_theme)) },
                        )
                        FilterChip(
                            selected = darkTheme,
                            onClick = { onThemeChange(true) },
                            label = { Text(stringResource(R.string.dark_theme)) },
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ClickCounter(count: State<Int>, onIncrement: () -> Unit) {
    // Здесь читается State счётчика. LabScreen только передаёт объект дальше.
    val value = count.value
    var uppercase by rememberSaveable { mutableStateOf(false) }
    val parityFormatter = remember(uppercase) { ParityFormatter(uppercase) }
    val parity = parityFormatter.format(
        value = value,
        even = stringResource(R.string.even),
        odd = stringResource(R.string.odd),
    )
    SideEffect {
        Log.d(LOG_TAG, "ClickCounter count=$value formatter=${System.identityHashCode(parityFormatter)}")
    }
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .clickable(role = Role.Button, onClickLabel = stringResource(R.string.counter_action), onClick = onIncrement)
                .padding(vertical = 4.dp),
        ) {
            Text(value.toString(), style = MaterialTheme.typography.displaySmall)
            Text(parity, color = MaterialTheme.colorScheme.secondary)
        }
        Button(onClick = onIncrement) { Text(stringResource(R.string.counter_action)) }
    }
    CheckRow(R.string.uppercase_control, uppercase) { uppercase = it }
}

private class ParityFormatter(private val uppercase: Boolean) {
    fun format(value: Int, even: String, odd: String): String {
        val label = if (value % 2 == 0) even else odd
        return if (uppercase) label.uppercase() else label
    }
}

@Composable
private fun NameField() {
    var name by rememberSaveable { mutableStateOf("") }

    TextField(
        value = name,
        onValueChange = { name = it },
        modifier = Modifier.fillMaxWidth(),
        label = { Text(stringResource(R.string.input_label)) },
        singleLine = true,
    )
    if (name.isNotBlank()) {
        Text(
            text = stringResource(R.string.greeting, name.trim()),
            color = MaterialTheme.colorScheme.tertiary,
        )
    }
}

@Composable
private fun Details() {
    var expanded by remember { mutableStateOf(false) }
    CheckRow(R.string.details_control, expanded) { expanded = it }
    if (expanded) {
        Text(stringResource(R.string.details), style = MaterialTheme.typography.bodyMedium)
    }
}

@Composable
private fun CheckRow(label: Int, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .toggleable(value = checked, role = Role.Checkbox, onValueChange = onCheckedChange)
            .padding(vertical = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Checkbox(checked = checked, onCheckedChange = null)
        Text(stringResource(label))
    }
}

@Composable
private fun Panel(title: Int, content: @Composable ColumnScope.() -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
    ) {
        Column(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Text(stringResource(title), style = MaterialTheme.typography.titleLarge)
            content()
        }
    }
}

@Preview(name = "Светлая тема", showBackground = true, widthDp = 390, heightDp = 800)
@Preview(name = "Тёмная тема", showBackground = true, widthDp = 390, heightDp = 800, uiMode = android.content.res.Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun LabPreview() {
    LabApp()
}