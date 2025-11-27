package org.example;

import java.util.Map;
import java.util.TreeMap;

public class AffectationTreeMap {

    private Map<Employe, Departement> affectations;

    public AffectationTreeMap() {
        // tri automatique des employés par ordre naturel (Comparable)
        this.affectations = new TreeMap<>();
    }

    public void ajouterEmployeDepartement(Employe e, Departement d) {
        if (affectations.containsKey(e)) {
            System.out.println("⚠️ L'employé " + e.getNom() +
                    " est déjà affecté au département : " +
                    affectations.get(e).getNom());
        } else {
            affectations.put(e, d);
            System.out.println("✔️ Employé " + e.getNom() +
                    " affecté au département " + d.getNom());
        }
    }

    public void afficherEmployesEtDepartements() {
        System.out.println("=== Affectations triées par nom de l’employé ===");
        for (Map.Entry<Employe, Departement> entry : affectations.entrySet()) {
            System.out.println(entry.getKey().getNom() + " → " +
                    entry.getValue().getNom());
        }
    }
}
