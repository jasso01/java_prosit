package org.example;

public class Employe implements Comparable<Employe> {

    private int id;
    private String nom;

    public Employe(int id, String nom) {
        this.id = id;
        this.nom = nom;
    }

    public String getNom() {
        return nom;
    }

    @Override
    public int compareTo(Employe other) {
        int result = this.nom.compareTo(other.nom);
        if (result == 0)
            return Integer.compare(this.id, other.id);
        return result;
    }

    @Override
    public int hashCode() {
        return id;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Employe)) return false;
        Employe e = (Employe) obj;
        return this.id == e.id;
    }
}
