package sa.edu.iau.cshj.studyplanner

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun PlannerHomeScreen(
    uiState: PlannerUiState,
    onCompleteTask: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = uiState.greeting,
            style = MaterialTheme.typography.headlineMedium
        )

        Text(
            text = "${uiState.completedTasks} of ${uiState.totalTasks} done"
        )

        Button(
            onClick = onCompleteTask,
            enabled = uiState.completedTasks < uiState.totalTasks
        ) {
            Text("Complete a Task")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PlannerPreviewNothingDone() {
    MaterialTheme {
        PlannerHomeScreen(
            uiState = PlannerUiState(completedTasks = 0),
            onCompleteTask = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PlannerPreviewAllDone() {
    MaterialTheme {
        PlannerHomeScreen(
            uiState = PlannerUiState(completedTasks = 7),
            onCompleteTask = {}
        )
    }
}