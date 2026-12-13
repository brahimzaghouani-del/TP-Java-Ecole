package ecole;

import java.util.ArrayList;
import java.util.List;

public class Cours {
    private String intitule;
    private Enseignant enseignantResponsable;
    private List<Etudiant> etudiantsInscrits;

    public Cours(String intitule, Enseignant enseignantResponsable) {
        this.intitule = intitule;
        this.enseignantResponsable = enseignantResponsable;
        this.etudiantsInscrits = new ArrayList<>();
    }

    public void inscrireEtudiant(Etudiant etudiant) {
        etudiantsInscrits.add(etudiant);
    }

    public void afficherMeilleurEtudiant() {
        if (etudiantsInscrits.isEmpty()) {
            System.out.println("Aucun étudiant inscrit au cours : " + intitule);
            return;
        }

        Etudiant meilleur = etudiantsInscrits.get(0);
        for (Etudiant e : etudiantsInscrits) {
            if (e.calculerMoyenne() > meilleur.calculerMoyenne()) {
                meilleur = e;
            }
        }

        System.out.println("=== Meilleur étudiant du cours \"" + intitule + "\" ===");
        System.out.println("Enseignant responsable : " + enseignantResponsable.getPrenom() + " " + enseignantResponsable.getNom());
        meilleur.afficherInfos();
    }
}