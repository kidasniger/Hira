# DÉCISIONS

## Actées
- Nom : Hira. Logo : oiseau blanc sur bleu royal (voir maquette)
- Package com.hira.kidas, projet Firebase hira-app-chat
- Auth : e-mail/mot de passe + Google, pas de SMS
- Téléphone = stockage principal, cloud = relais temporaire
- Distribution : APK direct (GitHub Releases), pas de Play Store au début
- Interface : icônes vectorielles, aucun emoji, textes courts

## À trancher (une seule option recommandée au moment venu)
- Base temps réel (étape 6) : Realtime Database ou Firestore, vérifier les quotas gratuits
- Stockage médias (étape 9) : Cloudflare R2 ou Backblaze B2, vérifier avant si une carte bancaire est exigée
- minSdk : proposition API 24 pour les vieux téléphones, à valider
