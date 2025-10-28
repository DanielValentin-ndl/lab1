package org.example;

import java.util.Scanner;

public class Main {
    private static final String RESET = "\u001B[0m";
    private static final String CYAN = "\u001B[36m";
    private static final String YELLOW = "\u001B[33m";
    private static final String GREEN = "\u001B[32m";
    private static final String RED = "\u001B[31m";
    private static final String BOLD = "\u001B[1m";

    private static final Scanner in = new Scanner(System.in);

    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();

        biblioteca.adaugaCarte(new Carte(1, "Crimă și pedeapsă", "Dostoievski", Status.Disponibil));
        biblioteca.adaugaCarte(new Carte(2, "Frații Karamazov", "Dostoievski", Status.Disponibil));
        biblioteca.adaugaCarte(new Carte(3, "1984", "George Orwell", Status.Disponibil));
        biblioteca.adaugaCarte(new Carte(4, "Idiotul", "Dostoievski", Status.Rezervat));

        Student student = new Student("Ionescu Vali", "S001");
        Profesor profesor = new Profesor("Popescu Ion", "P001");
        Bibliotecar bibliotecar = new Bibliotecar("Georgescu Maria", "B001");
        while (true) {
            System.out.println();
            System.out.println(BOLD + "== Alege rolul ==" + RESET);
            System.out.println("1) Student");
            System.out.println("2) Profesor");
            System.out.println("3) Bibliotecar");
            System.out.println("0) Iesire");
            System.out.print(CYAN + "> " + RESET);

            int opt = citesteInt();
            if (opt == 0) {
                System.out.println(GREEN + "La revedere!" + RESET);
                break;
            }
            switch (opt) {
                case 1 -> {
                    String nume = cereNume("Introduce ti numele: ");
                    String prenume = cereNume("Introduceti prenumele: ");

                    afiseazaMeniuStudent();
                }
                case 2 -> {
                    String nume = cereNume("Introduceti numele: ");
                    String prenume = cereNume("Introduceti prenumele: ");

                    afiseazaMeniuProfesor();
                }
                case 3 -> afiseazaMeniuBibliotecar();
                default -> System.out.println(RED + "Optiune invalida." + RESET);
            }
        }
    }

    static void afiseazaMeniuStudent() {
        while (true) {
            System.out.println();
            System.out.println(BOLD + "== Meniu Student ==" + RESET);
            System.out.println("1) Vizualizeaza carti disponibile");
            System.out.println("2) Imprumuta carte (cu ID)");
            System.out.println("3) Returneaza carte (cu ID)");
            System.out.println("4) Rezerva carte (cu ID)");
            System.out.println("5) Ridica o carte rezervata (cu ID)");
            System.out.println("0) Inapoi");
            System.out.print(CYAN + "> " + RESET);

            int opt = citesteInt();
            if (opt == 0) return;

            switch (opt) {
                case 1 -> {
                    System.out.println(YELLOW + "[TODO] Afiseaza toate cartile disponibile: " + RESET);
                }
                case 2 -> {
                    int id = cereId("ID carte pentru imprumut");
                    System.out.println(YELLOW + "[TODO] Imprumuta carte cu ID: " + id + RESET);
                }
                case 3 -> {
                    int id = cereId("ID carte pentru retur");
                    System.out.println(YELLOW + "[TODO] Returneaza carte cu ID: " + id + RESET);
                }
                case 4 -> {
                    int id = cereId("ID carte pentru rezervare");
                    System.out.println(YELLOW + "[TODO] Rezerva carte cu ID: " + id + RESET);
                }
                case 5 -> {
                    int id = cereId("ID carte rezervata pentru ridicare");
                    System.out.println(YELLOW + "[TODO] Ridica rezervarea pentru ID: " + id + RESET);
                }
                default -> System.out.println(RED + "Optiune invalida." + RESET);
            }
        }
    }

    private static void afiseazaMeniuProfesor() {
        while (true) {
            System.out.println();
            System.out.println(BOLD + "== Meniu Profesor ==" + RESET);
            System.out.println("1) Vizualizeaza carti disponibile");
            System.out.println("2) Imprumuta carte (cu ID)");
            System.out.println("3) Returneaza carte (cu ID)");
            System.out.println("4) Rezerva carte (cu ID)");
            System.out.println("5) Ridica o carte rezervata (cu ID)");
            System.out.println("0) Inapoi");
            System.out.print(CYAN + "> " + RESET);

            int opt = citesteInt();
            if (opt == 0) return;

            switch (opt) {
                case 1 -> {
                    System.out.println(YELLOW + "[TODO] Afiseaza toate cartile disponibile: " + RESET);
                }
                case 2 -> {
                    int id = cereId("ID carte pentru imprumut");
                    System.out.println(YELLOW + "[TODO] Imprumuta carte cu ID: " + id + RESET);
                }
                case 3 -> {
                    int id = cereId("ID carte pentru retur");
                    System.out.println(YELLOW + "[TODO] Returneaza carte cu ID: " + id + RESET);
                }
                case 4 -> {
                    int id = cereId("ID carte pentru rezervare");
                    System.out.println(YELLOW + "[TODO] Rezerva carte cu ID: " + id + RESET);
                }
                case 5 -> {
                    int id = cereId("ID carte rezervata pentru ridicare");
                    System.out.println(YELLOW + "[TODO] Ridica rezervarea pentru ID: " + id + RESET);
                }
                default -> System.out.println(RED + "Optiune invalida." + RESET);
            }
        }
    }

    private static void afiseazaMeniuBibliotecar() {
        while (true) {
            System.out.println();
            System.out.println(BOLD + "== Meniu Bibliotecar ==" + RESET);
            System.out.println("1) Vizualizeaza carti");
            System.out.println("2) Adauga carte noua (Titlu, Autor, An)");
            System.out.println("3) Sterge carte (cu ID)");
            System.out.println("0) Inapoi");
            System.out.print(CYAN + "> " + RESET);

            int opt = citesteInt();
            if (opt == 0) return;

            switch (opt) {
                case 1 -> {
                    System.out.println(YELLOW + "[TODO] Afiseaza toate cartile disponibile: " + RESET);
                }
                case 2 -> {
                    System.out.println(YELLOW + "[TODO] Adauga carte noua (Titlu, Autor): " + RESET);
                }
                case 3 -> {
                    int id = cereId("ID carte pentru adaugare");
                    System.out.println(YELLOW + "[TODO] Sterge carte: " + RESET);
                }
                default -> System.out.println(RED + "Optiune invalida." + RESET);
            }
        }
    }

    private static int cereId(String mesaj) {
        System.out.print(mesaj + ": ");
        return citesteInt();
    }

    private static String cereNume(String mesaj) {
        System.out.print(mesaj + ": ");
        return in.nextLine().trim();
    }

    private static int citesteInt() {
        while (true) {
            String line = in.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.print(RED + "Te rog un numar: " + RESET);
            }
        }
    }



}
