package org.example;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Voiture v1 = new Voiture(
                "Renault",
                "Clio",
                LocalDate.of(2018, 3, 10),
                120000,
                4,
                5,
                90,
                45000);
        Avion a1 = new Avion(
                "Boeing",
                "737",
                LocalDate.of(2020, 1, 5),
                5000000,
                "REACTION",
                3200);
        System.out.println("Voiture 1: " + v1.toString());
        System.out.println("Avion 1: " + a1.toString());
    }
}