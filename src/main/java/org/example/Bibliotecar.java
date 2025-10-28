package org.example;

public class Bibliotecar extends Utilizator{
    public Bibliotecar(String nume, String id) {
        super(nume, id);
    }

    @Override
    public int getLimitaImprumut() {
        return 0; // nu împrumută
    }

    public void adaugaCarte(Biblioteca biblioteca, Carte carte) {
        biblioteca.adaugaCarte(carte);
        System.out.println("Bibliotecarul " + nume + " a adăugat cartea: " + carte.getTitlu());
    }

    public void stergeCarte(Biblioteca biblioteca, Carte carte) {
        biblioteca.stergeCarte(carte);
        System.out.println("Bibliotecarul " + nume + " a șters cartea: " + carte.getTitlu());
    }

    @Override
    public String toString() {
        return "Bibliotecar: " + nume;
    }

}
