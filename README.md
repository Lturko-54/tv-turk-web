# Türk TV Web

Copie simplifiée de l'application Türk TV, avec sa propre liste de chaînes (`config.json`) et une page web de gestion.

- Télé dans le navigateur : https://lturko-54.github.io/tv-turk-web (cliquer à droite : chaîne suivante, à gauche : précédente).
- Page de gestion de la box : https://lturko-54.github.io/tv-turk-web/gestion.html (lancer une chaîne, recharger, redémarrer).
- La box relit `config.json` toutes les 30 secondes : une commande s'applique en moins d'une minute.
- Menu caché sur la box : 5 fois Retour, puis OK (dont « Mode box TV forcé » pour les box Android génériques).
- GitHub compile l'APK à chaque modification du code (onglet Actions, puis Releases : `TurkTVWeb-unsigned.apk`), à signer avec `keystore.jks` (jamais publié ici).

Jeton pour la page : https://github.com/settings/personal-access-tokens/new, accès limité au dépôt tv-turk-web, permission « Contents : Read and write ».
