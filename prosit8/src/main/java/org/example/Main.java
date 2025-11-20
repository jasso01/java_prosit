package org.example;

public class Main {
    public static void main(String[] args) {

        DepartementHashSet dhs = new DepartementHashSet();

        Departement d1 = new Departement(3, "IT", 20);
        Departement d2 = new Departement(1, "Finance", 15);
        Departement d3 = new Departement(4, "Marketing", 10);
        Departement d4 = new Departement(2, "RH", 8);
        Departement d5 = new Departement(5, "IT", 25);

        dhs.ajouterDepartement(d1);
        dhs.ajouterDepartement(d2);
        dhs.ajouterDepartement(d3);
        dhs.ajouterDepartement(d4);
        dhs.ajouterDepartement(d5);

        System.out.println("Liste initiale :");
        dhs.afficherDepartements();

        System.out.println("\n Recherche par nom 'IT' :");
        System.out.println(dhs.rechercherDepartement("IT") ? "Trouvé" : "Non trouvé");

        System.out.println("\n Tri par ID :");
        dhs.trierDepartementsParId();

        System.out.println("\n Tri par Nom puis Nombre Employés :");
        dhs.trierDepartementsParNomEtNombreEmployes();
    }
}
