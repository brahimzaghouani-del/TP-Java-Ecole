package ecole;

public class Main {
    public static void main(String[] args) {
        Etudiant etu1 = new Etudiant("Ben Ali", "Sami", "sami.benali@ecole.tn", "ETU2026-01", 5);
        etu1.ajouterNote(15.5);
        etu1.ajouterNote(17.0);
        etu1.ajouterNote(14.0);

        Etudiant etu2 = new Etudiant("Trabelsi", "Ines", "ines.trabelsi@ecole.tn", "ETU2026-02", 5);
        etu2.ajouterNote(18.0);
        etu2.ajouterNote(16.5);
        etu2.ajouterNote(19.0);

        Enseignant ens1 = new Enseignant("Gharbi", "Karim", "karim.gharbi@ecole.tn", "Programmation Orientée Objet", 42);
        Enseignant ens2 = new Enseignant("Mansour", "Leila", "leila.mansour@ecole.tn", "Bases de Données", 36);

        Personne[] personnes = { etu1, etu2, ens1, ens2 };

        System.out.println("=== LISTE DES PERSONNES DE L'ÉTABLISSEMENT ===");
        for (Personne p : personnes) {
            p.afficherInfos();
            System.out.println("---------------------------------------------");
        }

        Cours coursJava = new Cours("Java POO", ens1);
        coursJava.inscrireEtudiant(etu1);
        coursJava.inscrireEtudiant(etu2);
        coursJava.afficherMeilleurEtudiant();
    }
}