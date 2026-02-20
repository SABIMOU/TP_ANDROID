# StackOverflow Android App - Master 2 SIME

Application Android développée dans le cadre des TPs de "Gestion des données pour le mobile".

## 🏗️ Architecture

```
app/src/main/java/fr/mastersid/stackoverflow/
├── data/
│   ├── local/          StackDao.kt, StackDatabase.kt
│   ├── remote/         StackWebservice.kt, QuestionsJson.kt, QuestionMoshiAdapter.kt
│   ├── QuestionsRepositoryDummyImpl.kt   (TP2)
│   └── QuestionsRepositoryImpl.kt        (TP3+)
├── di/
│   └── AppModules.kt   (NetworkModule, DatabaseModule, RepositoryModule)
├── domain/
│   ├── model/          Question.kt
│   └── repository/     QuestionsRepository.kt, QuestionsResponse.kt
├── ui/
│   ├── components/     QuestionRow.kt, PermissionButton.kt
│   ├── screen/         QuestionsScreen.kt
│   ├── theme/          Theme.kt
│   └── QuestionsViewModel.kt
└── util/
    └── ContextExtensions.kt
```

## 📋 Progression des TPs

### TP1 - Interface Compose
- `Question` data class
- `QuestionRow` composable (titre + nb réponses)
- `QuestionsScreen` avec `LazyColumn`
- État `onlyUnanswered` avec `Checkbox`
- Previews

### TP2 - Architecture MVVM
**Changer dans `AppModules.kt`** : remplacer `QuestionsRepositoryImpl` par `QuestionsRepositoryDummyImpl`
- `QuestionsViewModel` avec `LiveData`
- `QuestionsRepositoryDummyImpl` (délai 5s, données fictives)
- `LinearProgressIndicator` + FAB
- Injection Hilt

### TP3 - Webservices
- Revenir à `QuestionsRepositoryImpl` dans `AppModules.kt`
- Retrofit + Moshi + Jsoup
- API : `https://api.stackexchange.com/2.3/questions?pagesize=20&order=desc&sort=activity&site=stackoverflow`

### TP4 - Room Database
- Annotation `@Entity` sur `Question`
- `StackDao` + `StackDatabase`
- Single source of truth via fusion de flows

### TP5 - État de la requête
- `QuestionsResponse.Error`
- Gestion `IOException` et `HttpException`
- Snackbar d'erreur

### TP6 - Envoi de SMS
- `PermissionButton` générique
- Bouton SMS dans chaque `QuestionRow`
- Permission `SEND_SMS`

---

## 🚀 Installation et démarrage avec Git

```bash
# 1. Ouvrir le projet dans Android Studio
#    File > Open > sélectionner le dossier StackOverflow

# 2. Initialiser Git
git init
git add .
git commit -m "init: création du projet StackOverflow avec tous les TPs"

# 3. Pour chaque TP, créer une branche
git checkout -b tp1-compose
# Faire les modifications TP1...
git add .
git commit -m "feat(tp1): QuestionRow et QuestionsScreen avec liste stupide"
git commit -m "feat(tp1): état filtre questions sans réponse"

git checkout -b tp2-architecture
# Modifier AppModules.kt pour utiliser DummyImpl
git commit -m "feat(tp2): architecture MVVM avec ViewModel et Repository dummy"

git checkout -b tp3-webservices
# Modifier AppModules.kt pour utiliser QuestionsRepositoryImpl
git commit -m "feat(tp3): intégration Retrofit + Moshi pour l'API StackExchange"

git checkout -b tp4-room
git commit -m "feat(tp4): persistance Room avec single source of truth"

git checkout -b tp5-etat-requete
git commit -m "feat(tp5): gestion erreurs réseau avec snackbar"

git checkout -b tp6-sms
git commit -m "feat(tp6): envoi SMS avec gestion de permission"
```

## ⚙️ Pour basculer entre TP2 (dummy) et TP3+ (réel)

Dans `di/AppModules.kt`, modifier le `RepositoryModule` :

```kotlin
// TP2 - Repository stupide (pas de réseau)
abstract fun bindQuestionsRepository(
    impl: QuestionsRepositoryDummyImpl
): QuestionsRepository

// TP3+ - Repository réel (Retrofit + Room)
abstract fun bindQuestionsRepository(
    impl: QuestionsRepositoryImpl
): QuestionsRepository
```

## 🔧 Dépendances utilisées

| Bibliothèque | Usage |
|---|---|
| Jetpack Compose | UI déclarative |
| Hilt | Injection de dépendances |
| ViewModel + LiveData | Architecture MVVM |
| Retrofit | Requêtes REST |
| Moshi | Conversion JSON |
| Jsoup | Nettoyage HTML |
| Room | Base de données locale |
| WorkManager | Tâches en arrière-plan |
| DataStore | Persistance préférences |
