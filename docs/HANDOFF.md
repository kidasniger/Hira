# HANDOFF — état courant (à mettre à jour à chaque étape)

Dernière mise à jour : étape 1 poussée, build en attente de vérification
Étape en cours : 1 — squelette + thème + CI
Prochaine étape : 2 — icônes et composants de base (voir docs/PLAN.md)

## Fait
- Étape 0 : repo kidasniger/Hira avec maquette, plan, système de reprise
- Étape 1 : projet Gradle (AGP 8.7.3, Kotlin 2.0.21, Compose BOM 2024.10.01), thème HiraTheme (Hira.colors, Hira.type), icône adaptative oiseau, workflow .github/workflows/build.yml

## En cours / bloqué
- Vérifier que le build GitHub Actions passe et que l'APK s'installe

## À savoir
- Package : com.hira.kidas — projet Firebase : hira-app-chat — minSdk 24
- Pas de gradlew dans le repo : la CI installe Gradle 8.9 elle-même
- APK : release « latest » du repo, remplacée à chaque push sur main
- Signature debug différente à chaque build : désinstaller l'ancienne version avant d'installer la nouvelle (corrigé à l'étape 5)
- Aucun secret dans le repo (google-services.json ignoré, clés via GitHub Secrets)
