package org.example;

import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private List<Carte> carti = new ArrayList<>();

    public void adaugaCarte(Carte carte) {
        carti.add(carte);
    }

    public void stergeCarte(Carte carte) {
        carti.remove(carte);
    }

    public List<Carte> getCarti() {
        return carti;
    }

    public void afiseazaCarti() {
        System.out.println("Cărțile din bibliotecă:");
        for (Carte c : carti) {
            System.out.println("- " + c.getTitlu() + " (" + (c.esteDisponibila() ? "disponibilă" : "împrumutată") + ")");
        }
    }
}
