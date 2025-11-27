package org.example;

import org.example.AffectationTreeMap;
import org.example.Departement;
import org.example.Employe;

public class Main {
    public static void main(String[] args) {

        Employe e1 = new Employe(1, "djo");
        Employe e2 = new Employe(2, "kabil");
        Employe e3 = new Employe(3, "jasser");

        Departement d1 = new Departement(101, "Informatique");
        Departement d2 = new Departement(102, "Comptabilité");

        AffectationTreeMap a = new AffectationTreeMap();

        a.ajouterEmployeDepartement(e2, d2);
        a.ajouterEmployeDepartement(e1, d1);
        a.ajouterEmployeDepartement(e3, d1);

        a.afficherEmployesEtDepartements();
    }
}
