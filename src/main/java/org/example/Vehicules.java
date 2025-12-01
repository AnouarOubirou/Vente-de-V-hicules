package org.example;

import java.time.LocalDate;

public class Vehicules {
    protected String marque;
    protected String type;
    protected LocalDate date_achat;
    protected double prix_achat;

    public Vehicules(String marque, String type, LocalDate date_achat, double prix_achat) {
        this.marque = marque;
        this.type = type;
        this.date_achat = date_achat;
        this.prix_achat = prix_achat;
    }
    @Override
    public String toString() {
        return "Marque : " + marque +
               "\nType : " + type +
                "\nDate d'achat : " + date_achat +
                "\nPrix d'achat : " + prix_achat;
    }
    public String getMarque() {return marque;}
    public LocalDate getDate_achat() {return date_achat;}
    public double getPrix_achat() {return prix_achat;}
    public double CalculPrixCourant() {return prix_achat;}
}
