package fr.mastersid.stackoverflow.ui.screen

import android.Manifest
import android.os.Build
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Checkbox
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.runtime.livedata.observeAsState
import fr.mastersid.stackoverflow.R
import fr.mastersid.stackoverflow.domain.model.Question
import fr.mastersid.stackoverflow.ui.QuestionsViewModel
import fr.mastersid.stackoverflow.ui.components.PermissionButton
import fr.mastersid.stackoverflow.ui.components.QuestionRow
import fr.mastersid.stackoverflow.ui.theme.StackOverflowTheme

/**
 * TP1 : QuestionsScreen avec liste stupide, filtre "sans réponse"
 * TP2 : Connexion au ViewModel, FAB, LinearProgressIndicator
 * TP5 : Affichage snackbar en cas d'erreur réseau
 * TP6 : Bouton SMS dans chaque ligne
 */
@Composable
fun QuestionsScreen(
    modifier: Modifier = Modifier,
    viewModel: QuestionsViewModel = viewModel()
) {
    // TP1 : état local pour le filtre "questions sans réponse"
    var onlyUnanswered by rememberSaveable { mutableStateOf(false) }

    // TP2 : observation des LiveData du ViewModel
    val questions by viewModel.questions.observeAsState(emptyList())
    val isUpdating by viewModel.isUpdating.observeAsState(false)

    // TP5 : observation des erreurs
    val errorMessage by viewModel.errorMessage.observeAsState()

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    val context = LocalContext.current

    // TP5 : affichage automatique de la snackbar quand une erreur survient
    LaunchedEffect(errorMessage) {
        errorMessage?.let { message ->
            snackbarHostState.showSnackbar(message)
            viewModel.clearError()
        }
    }

    // TP1 : filtrage de la liste
    val filteredQuestions = if (onlyUnanswered) {
        questions.filter { it.answerCount == 0 }
    } else {
        questions
    }

    Scaffold(
        modifier = modifier,
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        floatingActionButton = {
            Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                // TP6 : Bouton mise à jour avec gestion permission notifications (Android 13+)
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                    PermissionButton(
                        iconRes = android.R.drawable.ic_menu_rotate,
                        contentDescriptionRes = R.string.update_questions,
                        permission = Manifest.permission.POST_NOTIFICATIONS,
                        snackbarHostState = snackbarHostState,
                        scope = scope,
                        onPermissionGranted = viewModel::updateQuestions
                    )
                } else {
                    // TP2 : Bouton FAB pour déclencher la mise à jour
                    PermissionButton(
                        iconRes = android.R.drawable.ic_menu_rotate,
                        contentDescriptionRes = R.string.update_questions,
                        permission = Manifest.permission.POST_NOTIFICATIONS,
                        snackbarHostState = snackbarHostState,
                        scope = scope,
                        onPermissionGranted = viewModel::updateQuestions
                    )
                }
            }
        },
        bottomBar = {
            // TP1 : case à cocher filtre questions sans réponse
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Checkbox(
                    checked = onlyUnanswered,
                    onCheckedChange = { onlyUnanswered = it }
                )
                Text(
                    text = stringResource(R.string.only_unanswered),
                    fontSize = 20.sp
                )
            }
        }
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding)) {

            // TP2 : indicateur de chargement en haut
            if (isUpdating) {
                LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
            }

            // TP1 : liste des questions
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                items(filteredQuestions) { question ->
                    // TP6 : passage du snackbarHostState et scope pour le bouton SMS
                    QuestionRow(
                        question = question,
                        snackbarHostState = snackbarHostState,
                        scope = scope
                    )
                }
                item {
                    Spacer(modifier = Modifier.height(80.dp))
                }
            }
        }
    }
}

// TP1 : Preview de l'écran complet
@Preview(widthDp = 400, heightDp = 800)
@Composable
fun QuestionsScreenPreview() {
    StackOverflowTheme {
        // Preview statique sans ViewModel
        Scaffold(
            bottomBar = {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(checked = false, onCheckedChange = {})
                    Text("Only not answered questions", fontSize = 20.sp)
                }
            }
        ) { innerPadding ->
            LazyColumn(
                modifier = Modifier.padding(innerPadding),
                contentPadding = PaddingValues(vertical = 8.dp)
            ) {
                items(
                    listOf(
                        Question(1, "How to use Jetpack Compose with MVVM architecture pattern?", 3),
                        Question(2, "Kotlin coroutines vs RxJava for Android development", 0),
                        Question(3, "Room database migrations best practices in Android", 5),
                        Question(4, "Hilt dependency injection tutorial for beginners", 0),
                        Question(5, "Retrofit with Moshi converter for REST API calls", 2),
                    )
                ) { question ->
                    QuestionRow(question = question)
                }
            }
        }
    }
}
