# TP 04 - Application MVC : Gestion des cours de Supdeco

Application Jakarta EE (Servlet 6.1 + JSP) pour **Tomcat 11**, architecture MVC :

| Couche      | Classe / fichier                                   |
|-------------|----------------------------------------------------|
| Modèle      | `com.supdeco.model.Cours`                          |
| DAO         | `com.supdeco.dao.CoursDAO` (en mémoire)            |
| Service     | `com.supdeco.service.CoursService`                 |
| Contrôleur  | `com.supdeco.controller.CoursControleur` (`/cours`)|
| Vues        | `WEB-INF/views/liste_cours.jsp`, `formulaire_cours.jsp` |

## Fonctionnalités
- Liste des cours en tableau HTML (boutons Modifier / Supprimer)
- Ajout, modification (formulaire pré-rempli), suppression
- Validation : champs obligatoires, crédits entre 1 et 30, code unique
- UTF-8 (accents : Aïssatou, Ibrahima…)
- **Bonus** : pagination, 5 cours par page (12 cours d'exemple chargés au démarrage)

## Prérequis
- JDK 17 ou plus
- Maven 3.6+
- Tomcat 11

## Compiler et déployer
    mvn clean package

Dans IntelliJ IDEA, sélectionne la configuration **Tomcat 11.0.29** puis clique sur **Run**. Elle est configurée en mode local et déploie l'artifact `cours:war exploded` à l'adresse http://localhost:8080/cours/. Le projet utilise le JDK 17.

## URLs
    /cours?action=liste&page=2
    /cours?action=nouveau
    /cours?action=modifier&id=3
    /cours?action=supprimer&id=3
    POST /cours (action=sauvegarder)
