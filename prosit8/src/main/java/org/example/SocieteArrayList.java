package org.example;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class SocieteArrayList implements IGestion<Employe> {

    private List<Employe> liste = new ArrayList<>();

    @Override
    public void ajouterEmploye(Employe e) {
        liste.add(e);
    }

    @Override
    public boolean rechercherEmploye(String nom) {
        for (Employe e : liste) {
            if (e.getNom().equalsIgnoreCase(nom)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean rechercherEmploye(Employe e) {
        return liste.contains(e);
    }

    @Override
    public void supprimerEmploye(Employe e) {
        liste.remove(e);
    }

    @Override
    public void displayEmploye() {
        for (Employe e : liste) {
            System.out.println(e);
        }
    }

    @Override
    public void trierEmployeParId() {
        liste.sort(null);
    }

    @Override
    public void trierEmployeParNomDépartementEtGrade() {
        liste.sort(
                Comparator.comparing(Employe::getNomDepartement)
                        .thenComparing(Employe::getGrade)
                        .thenComparing(Employe::getNom)
        );
    }

    public List<Employe> rechercherParDepartement(String dep) {
        List<Employe> result = new ArrayList<>();
        for (Employe e : liste) {
            if (e.getNomDepartement().equalsIgnoreCase(dep)) {
                result.add(e);
            }
        }
        return result;
    }
}
