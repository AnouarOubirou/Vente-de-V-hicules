package org.example;

import java.time.LocalDate;
import java.time.Period;

public class Voiture extends Vehicules {
    protected int cylindres;
    protected int nb_portes;
    protected int puissance;
    protected int kilometrage;

    public Voiture(String marque, String type, LocalDate date_achat, double prix_achat,
                   int cylindres, int nb_portes, int puissance, int kilometrage) {
        super(marque, type, date_achat, prix_achat);
        this.cylindres = cylindres;
        this.nb_portes = nb_portes;
        this.puissance = puissance;
        this.kilometrage = kilometrage;
    }

    @Override
    public double CalculPrixCourant() {
        double prix = getPrix_achat();

        Period period = Period.between(getDate_achat(), LocalDate.now());
        int annees = period.getYears();
        prix -= prix * 0.02 * annees;
        prix -= prix * 0.05 * (kilometrage / 10000.0);
        if (getMarque().equalsIgnoreCase("Renault")
                || getMarque().equalsIgnoreCase("Fiat")) {
            prix -= prix * 0.10;
        }
        if (prix < 0) prix = 0;

        return prix;
    }
    @Override
    public String toString() {
        return  "=== Voiture ===\n" +
                super.toString() +
                "\nCylindres : " + cylindres +
                "\nNombre de portes : " + nb_portes +
                "\nPuissance : " + puissance +
                "\nKilométrage : " + kilometrage +
                "\nPrix courant : " + CalculPrixCourant();
    }

}
