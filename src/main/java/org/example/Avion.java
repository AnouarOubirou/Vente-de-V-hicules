package org.example;

import java.time.LocalDate;

public class Avion extends Vehicules {
    protected String typemotor;
    protected int nombreheures;

    public Avion(String marque, String type, LocalDate date_achat, double prix_achat, String typemotor, int nombreheures) {
        super(marque, type, date_achat, prix_achat);
        this.typemotor = typemotor;
        this.nombreheures = nombreheures;
    }

    @Override
    public double CalculPrixCourant() {
        double prix = getPrix_achat();

        if (typemotor.equalsIgnoreCase("HELICES")) {
            prix -= prix * 0.10 * (nombreheures / 100.0);
        } else {
            prix -= prix * 0.10 * (nombreheures / 1000.0);
        }

        if (prix < 0) prix = 0;
        return prix;
    }

    @Override
    public String toString() {
        return  "=== Avion ===\n" +
                super.toString() +
                "\nType de moteur : " + typemotor +
                "\nNombre d'heures de vol : " + nombreheures +
                "\nPrix courant : " + CalculPrixCourant();
    }

}
