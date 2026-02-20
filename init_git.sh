#!/bin/bash
# Script d'initialisation Git pour le projet StackOverflow
# À exécuter depuis le dossier racine du projet

echo "🚀 Initialisation du dépôt Git..."
git init
git add .
git commit -m "init: création du projet StackOverflow - TPs 1 à 6

Structure complète :
- TP1 : Interface Compose (QuestionRow, QuestionsScreen, filtre)
- TP2 : Architecture MVVM (ViewModel, Repository, Hilt)
- TP3 : Webservices (Retrofit, Moshi, API StackExchange)
- TP4 : Room Database (DAO, Entity, single source of truth)
- TP5 : Gestion erreurs (IOException, HttpException, Snackbar)
- TP6 : Envoi SMS (permission SEND_SMS, PermissionButton)"

echo ""
echo "✅ Dépôt initialisé avec succès !"
echo ""
echo "📌 Pour créer les branches par TP :"
echo "  git checkout -b tp1-compose"
echo "  git checkout -b tp2-architecture"
echo "  git checkout -b tp3-webservices"
echo "  git checkout -b tp4-room"
echo "  git checkout -b tp5-etat-requete"
echo "  git checkout -b tp6-sms"
