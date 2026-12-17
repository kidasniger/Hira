# DÉCISIONS

## Actées
- Nom : Hira. Logo : oiseau blanc sur bleu royal (voir maquette)
- Package com.hira.kidas, projet Firebase hira-app-chat
- Auth : e-mail/mot de passe + Google, pas de SMS
- Téléphone = stockage principal, cloud = relais temporaire
- Distribution : APK direct (GitHub Releases), pas de Play Store au début
- Interface : icônes vectorielles, aucun emoji, textes courts

- minSdk 24 (Android 7) pour les vieux téléphones, modifiable
- Pas de gradlew : Gradle installé par la CI (aucun binaire dans le repo)
- Signature : une seule clé, créée par scripts/creer-cle.ps1, stockée dans les secrets GitHub (HIRA_KEYSTORE_B64, HIRA_KEYSTORE_PASSWORD) avec sauvegarde locale hors du repo. Ne jamais la regénérer : les mises à jour casseraient
- Build : release signé (assembleRelease), publié dans la release « latest »

## À trancher (une seule option recommandée au moment venu)
- Base temps réel (étape 7) : Realtime Database ou Firestore, vérifier les quotas gratuits
- Stockage médias (étape 10) : Cloudflare R2 ou Backblaze B2, vérifier avant si une carte bancaire est exigée
