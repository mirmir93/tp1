/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GestionMagasin;

/**
 *
 * @author acher
 */


import java.util.ArrayList;

public class Commande {
    // Déclaration de la classe Commande

    private int idCommande; 
    // Attribut : identifiant unique de la commande

    private Client client; 
    // Attribut : le client qui a passé la commande

    private ArrayList<Produit> produitsCommandes; 
    // Attribut : liste des produits inclus dans la commande

    private double total; 
    // Attribut : montant total de la commande

    // Constructeur
    public Commande(int idCommande, Client client, ArrayList<Produit> produitsCommandes) {
        // Initialise l'identifiant de la commande avec la valeur passée en paramètre
        this.idCommande = idCommande;

        // Associe le client à la commande
        this.client = client;

        // Crée une copie de la liste des produits pour éviter les modifications externes
        this.produitsCommandes = new ArrayList<>(produitsCommandes);

        // Calcule le total de la commande en appelant la méthode calculerTotal()
        this.total = calculerTotal();
    }

    // Méthode privée pour calculer le total de la commande
    private double calculerTotal() {
        double somme = 0; 
        // Initialise la somme à 0

        for (Produit p : produitsCommandes) {
            // Parcourt chaque produit dans la liste
            somme += p.getPrix() * p.getQuantite(); 
            // Ajoute au total le prix du produit multiplié par sa quantité
        }

        return somme; 
        // Retourne la somme calculée
    }

    // Méthode publique pour afficher les détails de la commande
    public void afficherDetailsCommande() {
        System.out.println("\n--- Détails de la commande " + idCommande + " ---");
        // Affiche l'en-tête avec l'ID de la commande

        client.afficherDetails(); 
        // Affiche les détails du client (méthode définie dans la classe Client)

        for (Produit p : produitsCommandes) {
            // Parcourt chaque produit dans la commande
            p.afficherDetails(); 
            // Affiche les détails du produit (méthode définie dans la classe Produit)
        }

        System.out.println("Total de la commande : " + total + "€");
        // Affiche le montant total de la commande
    }
}
