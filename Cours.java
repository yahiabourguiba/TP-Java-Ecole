package ecole;

public class Cours {
    private String titre;
    private int coefficient;
    private Enseignant enseignant;

    public Cours(String titre, int coefficient, Enseignant enseignant) {
        this.titre = titre;
        this.coefficient = coefficient;
        this.enseignant = enseignant;
    }

    public String getTitre() {
        return titre;
    }

    public int getCoefficient() {
        return coefficient;
    }

    public Enseignant getEnseignant() {
        return enseignant;
    }

    public void afficherInfos() {
        System.out.println("Cours : " + titre);
        System.out.println("Coefficient : " + coefficient);
        if (enseignant != null) {
            System.out.println("Enseignant : " + enseignant.getNom() + " " + enseignant.getPrenom());
        }
    }
}