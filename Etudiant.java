package ecole;

public class Etudiant extends Personne {
    private String matricule;
    private double[] notes;
    private int nbNotes;

    public Etudiant(String nom, String prenom, String email, String matricule, int capaciteNotes) {
        super(nom, prenom, email);
        this.matricule = matricule;
        this.notes = new double[capaciteNotes];
        this.nbNotes = 0;
    }

    public String getMatricule() {
        return matricule;
    }

    public void ajouterNote(double note) {
        if (nbNotes < notes.length) {
            notes[nbNotes] = note;
            nbNotes++;
        } else {
            System.out.println("Impossible d'ajouter la note : tableau plein pour " + getPrenom());
        }
    }

    public double calculerMoyenne() {
        if (nbNotes == 0) {
            return 0.0;
        }
        double somme = 0;
        for (int i = 0; i < nbNotes; i++) {
            somme += notes[i];
        }
        return somme / nbNotes;
    }

    @Override
    public String getRole() {
        return "Étudiant";
    }

    @Override
    public void afficherInfos() {
        super.afficherInfos();
        System.out.printf("Matricule : %s | Moyenne : %.2f/20%n", matricule, calculerMoyenne());
        System.out.println("--------------------------------------------------");
    }
}