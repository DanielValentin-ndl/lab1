package org.example;

public class Profesor extends Utilizator{
    public Profesor(String nume, String id) {
        super(nume, id);
    }

    @Override
    public int getLimitaImprumut() {
        return 5;
    }

    @Override
    public String toString() {
        return "Profesor: " + nume + " (max 5 cărți)";
    }
}
