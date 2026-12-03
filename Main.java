package ecole;
public class Main {
    public static void main(String[] args) {
        Personne[] personnes = new Personne[4];

        Etudiant etudiant1 = new Etudiant("Bourguiba", "Yahia", "yahia.bourguiba@isgb.ucar.tn", "ETU001");
        etudiant1.ajouterNote(20.0);
        etudiant1.ajouterNote(20.0);
        Etudiant etudiant2 = new Etudiant("Trabelsi", "Ahmed", "ahmed@isgb.ucar.tn", "ETU002");
        etudiant2.ajouterNote(13.5);
        etudiant2.ajouterNote(16.5);
        Enseignant enseignant1 = new Enseignant("Mansouri", "Adem", "adem@isgb.ucar.tn", "POO Java", 42);
        Enseignant enseignant2 = new Enseignant("Khlil", "Sonia", "sonia@isgb.ucar.tn", "Réseaux", 36);
        personnes[0] = etudiant1;
        personnes[1] = etudiant2;
        personnes[2] = enseignant1;
        personnes[3] = enseignant2;
        for (Personne p : personnes) {
            p.afficherInfos();
            System.out.println("---------------------------");
        }
        Cours coursJava = new Cours("Programmation Orientée Objet", 3, enseignant1);
        System.out.println("=== Informations du cours ===");
        coursJava.afficherInfos();
        System.out.println("---------------------------");
        Etudiant[] listeEtudiants = { etudiant1, etudiant2 };
        Etudiant topEtudiant = meilleurEtudiant(listeEtudiants);
        if (topEtudiant != null) {
            System.out.println("=== Meilleur étudiant ===");
            topEtudiant.afficherInfos();
        }
    } 
    public static Etudiant meilleurEtudiant(Etudiant[] etudiants) {
        if (etudiants == null || etudiants.length == 0) {
            return null;
        }
        Etudiant meilleur = etudiants[0];
        for (int i = 1; i < etudiants.length; i++) {
            if (etudiants[i].calculerMoyenne() > meilleur.calculerMoyenne()) {
                meilleur = etudiants[i];
            }
        }
        return meilleur;
    }
} 