# PLAN — cocher au fur et à mesure

- [x] 0. Base : repo, maquette, plan, système de reprise
- [x] 1. Squelette Android + thème clair/sombre + icône d'appli + workflow GitHub Actions qui publie l'APK
- [x] 1b. Signature fixe de l'APK (clé unique dans les secrets GitHub) — faite en avance
- [ ] 2. Icônes (26, SVG de la maquette vers VectorDrawable) et composants de base (boutons, champs, avatars, barre du haut, bulles de message)
- [ ] 3. Navigation + les 20 écrans clairs avec fausses données
- [ ] 4. Mode sombre vérifié écran par écran (les 8 écrans sombres de la maquette)
- [ ] 5. Firebase Auth : e-mail/mot de passe + Google (pas de SMS)
- [ ] 6. Chat texte en temps réel (conversations privées)
- [ ] 7. Contacts, profils, groupes
- [ ] 8. Notifications (FCM)
- [ ] 9. Médias : images, vocaux, documents, vidéos + écran Stockage et données
- [ ] 10. Mode léger / standard, finitions, accusés de réception

Règle : une étape = un commit (ou plus) + HANDOFF mis à jour dans le même push.
