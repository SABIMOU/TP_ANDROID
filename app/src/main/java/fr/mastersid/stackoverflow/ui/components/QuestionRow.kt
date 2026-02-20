package fr.mastersid.stackoverflow.ui.components

import android.Manifest
import android.telephony.SmsManager
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import fr.mastersid.stackoverflow.R
import fr.mastersid.stackoverflow.domain.model.Question
import fr.mastersid.stackoverflow.ui.theme.StackOverflowTheme
import kotlinx.coroutines.CoroutineScope

/**
 * TP1  : Affichage d'une question (titre + nombre de réponses)
 * TP1+ : Ajout du body (pour aller plus loin)
 * TP6  : Ajout du bouton SMS avec gestion de permission
 */
@Composable
fun QuestionRow(
    question: Question,
    snackbarHostState: SnackbarHostState? = null,
    scope: CoroutineScope? = null,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // TP1 : Titre - prend tout l'espace disponible
                Text(
                    text = question.title,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f),
                    fontSize = 20.sp,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Medium
                )

                // TP6 : Bouton envoi SMS avec gestion de permission
                if (snackbarHostState != null && scope != null) {
                    PermissionButton(
                        iconRes = android.R.drawable.ic_menu_send,
                        contentDescriptionRes = R.string.send_sms,
                        permission = Manifest.permission.SEND_SMS,
                        snackbarHostState = snackbarHostState,
                        scope = scope,
                        onPermissionGranted = {
                            val smsManager = ContextCompat.getSystemService(
                                context, SmsManager::class.java
                            )
                            smsManager?.sendTextMessage(
                                "5554", null, question.title, null, null
                            )
                        }
                    )
                }

                // TP1 : Nombre de réponses
                Text(
                    text = question.answerCount.toString(),
                    fontSize = 20.sp,
                    style = MaterialTheme.typography.displaySmall,
                    fontWeight = FontWeight.Bold,
                    color = if (question.answerCount > 0)
                        MaterialTheme.colorScheme.primary
                    else
                        MaterialTheme.colorScheme.error
                )
            }

            // TP1 (pour aller plus loin) : corps de la question
            if (question.body.isNotEmpty()) {
                Text(
                    text = question.body,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    fontSize = 16.sp,
                    modifier = Modifier.padding(top = 8.dp),
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Preview(widthDp = 400)
@Composable
fun QuestionRowPreview() {
    StackOverflowTheme {
        QuestionRow(
            question = Question(
                id = 1,
                title = "Why is Kotlin better than Java for Android development?",
                answerCount = 3,
                body = "I'm a beginner and I want to understand the key differences between Kotlin and Java."
            )
        )
    }
}

@Preview(widthDp = 400)
@Composable
fun QuestionRowNoAnswerPreview() {
    StackOverflowTheme {
        QuestionRow(
            question = Question(
                id = 2,
                title = "How to implement dark mode in Jetpack Compose?",
                answerCount = 0
            )
        )
    }
}
