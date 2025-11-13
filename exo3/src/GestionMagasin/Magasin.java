    /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GestionMagasin;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author acher
 */


public class Magasin {
    // Déclaration de la classe Magasin

    // Attribut : liste des produits disponibles dans le magasin
    private List<Produit> produits;

    // Constructeur
    public Magasin() {
        // Initialise la liste des produits avec une ArrayList vide
        this.produits = new ArrayList<>();
    }

    // Méthode pour ajouter un produit au magasin
    public void ajouterProduit(Produit produit) {
        // Ajoute le produit à la liste
        produits.add(produit);
        // Affiche un message confirmant l'ajout
        System.out.println(produit.getNom() + " ajouté au magasin.");
    }

    // Méthode pour afficher les produits disponibles
    public void afficherProduitsDisponibles() {
        // Vérifie si la liste est vide
        if (produits.isEmpty()) {
            // Si aucun produit, affiche un message
            System.out.println("Aucun produit disponible.");
        } else {
            // Sinon, affiche un titre
            System.out.println("Produits disponibles :");
            // Parcourt la liste et affiche les détails de chaque produit
            for (Produit p : produits) {
                System.out.println(" - " + p.getNom() + " | Prix: " + p.getPrix() + " € | Quantité: " + p.getQuantite());
            }
        }
    }

    // Méthode pour trouver un produit par son nom
    public Produit trouverProduitParNom(String nom) {
        // Parcourt la liste des produits
        for (Produit p : produits) {
            // Compare le nom du produit avec celui recherché (sans tenir compte de la casse)
            if (p.getNom().equalsIgnoreCase(nom)) {
                return p; // Retourne le produit trouvé
            }
        }
        return null; // Retourne null si aucun produit ne correspond
    }
}