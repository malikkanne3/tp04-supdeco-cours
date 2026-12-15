# TP04 — Gestion des cours Supdeco

## Ouvrir la démonstration en ligne

La version statique est publiée sur [GitHub Pages](https://malikkanne3.github.io/tp04-supdeco-cours/) après activation du déploiement du dépôt. Elle permet d'ajouter, modifier, supprimer et paginer les cours dans le navigateur. Ses données sont conservées localement dans le navigateur de chaque visiteur.

Pour activer la publication, ouvrir **Settings → Pages** dans le dépôt et choisir **GitHub Actions** comme source. Le workflow publie automatiquement le dossier `docs` à chaque push sur `master` ou `main`.

GitHub Pages ne lance pas Tomcat ni les servlets/JSP. La version Jakarta EE complète se trouve dans [`tp04-supdeco-cours`](tp04-supdeco-cours/) et se lance avec Tomcat 11 depuis IntelliJ.
