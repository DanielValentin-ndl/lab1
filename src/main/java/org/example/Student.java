package org.example;

public class Student extends Utilizator{
    public Student(String nume, String id) {
        super(nume, id);
    }

    @Override
    public int getLimitaImprumut() {
        return 3;
    }

    @Override
    public String toString() {
        return "Student: " + nume + " (max 3 cărți)";
    }
}
