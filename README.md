# StackOverflow : client Android

Application Android qui affiche les dernières questions de Stack Overflow, réalisée pendant les TP « Gestion des données pour le mobile » du Master 2 SIME (Université de Rouen Normandie).

- Liste des 20 questions les plus récemment actives, avec leur nombre de réponses
- Filtre « sans réponse »
- Consultation hors ligne : les questions restent en base locale
- Messages d'erreur distincts pour une panne réseau et une erreur du serveur
- Envoi d'un titre par SMS, avec demande de permission

## Technologies

Kotlin, Jetpack Compose, MVVM, Hilt, Retrofit, Moshi, Room, coroutines et Flow.

## Architecture

```
app/src/main/java/fr/mastersid/stackoverflow/
├── data/        # API StackExchange (remote), base Room (local), repositories
├── di/          # modules Hilt
├── domain/      # modèle Question, contrat du repository, états de réponse
├── ui/          # ViewModel, écran, composants
└── util/
```

La base Room est la seule source affichée : le réseau écrit dans la base, l'écran observe la base. Une mise à jour ratée laisse donc la liste intacte.

## Lancer

JDK 17 ou plus récent et SDK Android 35 :

```bash
./gradlew installDebug
```

Le bouton SMS écrit au numéro `5554`, celui du premier émulateur Android. Changez `SMS_RECIPIENT` dans `QuestionRow.kt` pour un autre destinataire.

## Tests

```bash
./gradlew testDebugUnitTest
```

Ils couvrent la conversion du JSON, le repository (succès, panne réseau) et le ViewModel.

## Progression des TP

| TP | Sujet |
|----|-------|
| 1 | Interface Compose, liste et filtre |
| 2 | MVVM et injection avec Hilt (`QuestionsRepositoryDummyImpl` fournit des données fictives) |
| 3 | Retrofit, Moshi et Jsoup |
| 4 | Persistance avec Room |
| 5 | États de la requête et erreurs |
| 6 | Permission et envoi de SMS |
