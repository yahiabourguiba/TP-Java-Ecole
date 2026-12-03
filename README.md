# TP-Java-Ecole

Projet Java réalisé sous **Eclipse IDE** (package `ecole`) sur les classes, l'héritage et le polymorphisme :

- **`Personne` (classe abstraite)** : attributs `nom`, `prenom`, `email`, getters, méthode abstraite `getRole()` et méthode `afficherInfos()`.
- **`Etudiant` & `Enseignant`** : héritent de `Personne`, redéfinissent `getRole()` et `afficherInfos()` (`@Override`), avec gestion des notes/moyenne pour `Etudiant` et spécialité/heures pour `Enseignant`.
- **`Main`** : teste le polymorphisme via un tableau `Personne[]` (2 étudiants et 2 enseignants) et appelle la méthode de recherche du meilleur étudiant.
- **Bonus (`Cours`)** : modélise un cours (`titre`, `coefficient`, `enseignant`) et affiche ses informations.
