🚗 Exercice 3 – Application de Vente de Véhicules

Cet exercice implémente un modèle orienté objet permettant de gérer différents types de véhicules et de calculer leur prix courant selon leur état et leur ancienneté.

Contenu
1. Classe Vehicules

Attributs : marque, type, date d’achat, prix d’achat

Méthode générique CalculPrixCourant()

Méthode toString() pour l’affichage des informations

2. Classe Voiture (hérite de Vehicules)

Attributs : cylindres, nombre de portes, puissance, kilométrage

Calcul du prix courant basé sur :

ancienneté (dépréciation annuelle)

kilométrage

marque (bonus/malus)

3. Classe Avion (hérite de Vehicules)

Attributs : type de moteur (HÉLICES / RÉACTION), nombre d’heures de vol

Dépréciation spécifique selon type moteur
