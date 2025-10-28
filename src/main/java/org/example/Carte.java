package org.example;

public class Carte {
    private int id;
    private String titlu;
    private String autor;
    private Status status;

    public Carte(int id, String titlu, String autor, Status status) {
        this.id = id;
        this.titlu = titlu;
        this.autor = autor;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public String getTitlu() {
        return titlu;
    }

    public String getAutor() {
        return autor;
    }

    public Status getStatus() {
        return status;
    }

    public boolean esteDisponibila() {
        return status == Status.Disponibil;
    }

    public void imprumuta() {
        if (status == Status.Disponibil) {
            status = Status.Indisponibil;
        }
    }

    public void returneaza() {
        status = Status.Disponibil;
    }

    @Override
    public String toString() {
        String stare = switch (status) {
            case Disponibil -> "disponibilă";
            case Rezervat -> "rezervată";
            case Indisponibil -> "împrumutată";
        };

        return "[" + id + "] " + titlu + " - " + autor + " (" + stare + ")";
    }
}
