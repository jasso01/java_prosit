package org.example;

import java.util.*;

public class DepartementHashSet implements IDepartement<Departement> {

    private Set<Departement> departements = new HashSet<>();

    @Override
    public void ajouterDepartement(Departement d) {
        departements.add(d);
    }

    @Override
    public boolean rechercherDepartement(String nomDepartement) {
        for (Departement d : departements) {
            if (d.getNomDepartement().equalsIgnoreCase(nomDepartement))
                return true;
        }
        return false;
    }

    @Override
    public boolean rechercherDepartement(Departement d) {
        return departements.contains(d);
    }

    @Override
    public void supprimerDepartement(Departement d) {
        departements.remove(d);
    }

    @Override
    public void afficherDepartements() {
        for (Departement d : departements)
            System.out.println(d);
    }

    @Override
    public void trierDepartementsParId() {

        // TreeSet avec un Comparator par id
        Set<Departement> sortedSet = new TreeSet<>(Comparator.comparingInt(Departement::getId));
        sortedSet.addAll(departements);

        for (Departement d : sortedSet)
            System.out.println(d);
    }

    @Override
    public void trierDepartementsParNomEtNombreEmployes() {

        // TreeSet trié par nom puis nombreEmployes
        Set<Departement> sortedSet = new TreeSet<>(
                Comparator
                        .comparing(Departement::getNomDepartement)
                        .thenComparing(Departement::getNombreEmployes)
        );

        sortedSet.addAll(departements);

        for (Departement d : sortedSet)
            System.out.println(d);
    }
}
