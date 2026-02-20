package fr.mastersid.stackoverflow.ui

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import fr.mastersid.stackoverflow.domain.model.Question
import fr.mastersid.stackoverflow.domain.repository.QuestionsRepository
import fr.mastersid.stackoverflow.domain.repository.QuestionsResponse
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * TP2 : ViewModel exposant les LiveData questions, isUpdating
 * TP5 : Ajout de errorMessage pour les erreurs réseau/HTTP
 */
@HiltViewModel
class QuestionsViewModel @Inject constructor(
    private val repository: QuestionsRepository
) : ViewModel() {

    // TP2 : liste de questions
    private val _questions = MutableLiveData<List<Question>>(emptyList())
    val questions: LiveData<List<Question>> = _questions

    // TP2 : indicateur de chargement
    private val _isUpdating = MutableLiveData(false)
    val isUpdating: LiveData<Boolean> = _isUpdating

    // TP5 : message d'erreur (null = pas d'erreur)
    private val _errorMessage = MutableLiveData<String?>(null)
    val errorMessage: LiveData<String?> = _errorMessage

    init {
        // Abonnement au flux du repository dès la création du ViewModel
        viewModelScope.launch(Dispatchers.IO) {
            repository.questionsResponse.collect { response ->
                when (response) {
                    is QuestionsResponse.Pending -> {
                        _isUpdating.postValue(true)
                        _errorMessage.postValue(null)
                    }
                    is QuestionsResponse.Success -> {
                        _questions.postValue(response.list)
                        _isUpdating.postValue(false)
                    }
                    is QuestionsResponse.Error -> {
                        // TP5 : gestion des erreurs
                        _isUpdating.postValue(false)
                        _errorMessage.postValue(response.message)
                    }
                }
            }
        }
    }

    // TP2 : déclenché par le bouton FAB dans QuestionsScreen
    fun updateQuestions() {
        viewModelScope.launch(Dispatchers.IO) {
            repository.updateQuestionsInfo()
        }
    }

    // TP5 : appelé après affichage de la snackbar pour réinitialiser l'erreur
    fun clearError() {
        _errorMessage.postValue(null)
    }
}
