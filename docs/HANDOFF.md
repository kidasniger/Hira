# HANDOFF — état courant (à mettre à jour à chaque étape)

Dernière mise à jour : étape 1b (signature fixe) poussée
Étape en cours : 1b — vérifier que le build signé passe
Prochaine étape : 2 — icônes et composants de base (voir docs/PLAN.md)

## Fait
- Étape 0 : repo kidasniger/Hira avec maquette, plan, système de reprise
- Étape 1 : projet Gradle (AGP 8.7.3, Kotlin 2.0.21, Compose BOM 2024.10.01), thème HiraTheme (Hira.colors, Hira.type), icône adaptative oiseau, workflow build.yml. Premier APK installé et fonctionnel
- Étape 1b : release signé avec une clé fixe (secrets HIRA_KEYSTORE_B64 et HIRA_KEYSTORE_PASSWORD, créés par scripts/creer-cle.ps1)

## En cours / bloqué
- Vérifier le build vert + même SHA-256 de signature sur deux builds de suite

## À savoir
- Package : com.hira.kidas — projet Firebase : hira-app-chat — minSdk 24
- Pas de gradlew dans le repo : la CI installe Gradle 8.9 elle-même
- APK : release « latest » du repo (Hira.apk), remplacée à chaque push sur main
- Clé de signature : sauvegarde locale dans Documents\hira-cle (hira.jks + mot-de-passe.txt), à copier hors du PC. Les secrets GitHub ne se relisent pas. Ne jamais regénérer la clé
- Le premier APK installé (clé debug aléatoire) doit être désinstallé une dernière fois avant d'installer le build signé
- Aucun secret dans le repo (google-services.json ignoré)
