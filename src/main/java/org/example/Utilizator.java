package org.example;

import java.util.ArrayList;
import java.util.List;

public class Utilizator {
    protected String nume;
    protected String id;
    protected List<Carte> cartiImprumutate = new ArrayList<>();

    public Utilizator(String nume, String id) {
        this.nume = nume;
        this.id = id;
    }

    public String getNume() {
        return nume;
    }

    public String getId() {
        return id;
    }

    public List<Carte> getCartiImprumutate() {
        return cartiImprumutate;
    }

    // Fiecare tip de utilizator are o limită diferită de împrumut
    public int getLimitaImprumut() {
        return 0;
    }

    public boolean poateImprumuta() {
        return cartiImprumutate.size() < getLimitaImprumut();
    }

    public void imprumutaCarte(Carte carte) {
        if (!carte.esteDisponibila()) {
            System.out.println("Cartea \"" + carte.getTitlu() + "\" nu este disponibilă (status: " + carte.getStatus() + ").");
            return;
        }

        if (poateImprumuta()) {
            cartiImprumutate.add(carte);
            carte.imprumuta();
            System.out.println(nume + " a împrumutat cartea: " + carte.getTitlu());
        } else {
            System.out.println("Limita de împrumut a fost atinsă pentru " + nume);
        }
    }

    public void returneazaCarte(Carte carte) {
        if (cartiImprumutate.remove(carte)) {
            carte.returneaza();
            System.out.println(nume + " a returnat cartea: " + carte.getTitlu());
        } else {
            System.out.println("Cartea nu se află în lista de împrumuturi a lui " + nume);
        }
    }


    @Override
    public String toString() {
        return "Utilizator: " + nume + " (ID: " + id + "), Cărți împrumutate: " + cartiImprumutate.size();
    }

}
