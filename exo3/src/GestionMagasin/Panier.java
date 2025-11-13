/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package GestionMagasin;
import java.util.ArrayList;

/**
 *
 * @author acher
 */
    public class Panier {
        private ArrayList <Produit> produits = new ArrayList<>();

        public void ajouterProduit(Produit produit){
            produits.add(produit);
            System.out.println(produit.getNom()+ " a ete ajoute");
        }
        public void supprimerProduit(Produit produit){
            produits.remove(produit);
            System.out.println(produit.getNom()+ " a ete supprime");    
        }
        public void afficherPanier(){
            if (produits.isEmpty()){
                   System.out.println("Votre panier est vide");}
            else {
                System.out.println("Votre panier est :" + produits);
                for (Produit p : produits){
                    p.afficherDetails();
                }
            }
        }

        // Méthode pour récupérer la liste des produits   
        public ArrayList<Produit> getProduits() {
            return produits;
        }
        // méthode pour vider le panier
        public void viderPanier() {
        produits.clear(); // Supprime tous les éléments de la liste
        System.out.println("Le panier a été vidé.");
        }
        
    public Produit trouverProduitDansPanier(String nom) {
    for (Produit p : produits) {
        if (p.getNom().equalsIgnoreCase(nom)) {
            return p;
        }
    }
    return null; // Si aucun produit trouvé
    }


        // Méthode pour calculer le total
        public double calculerTotal() {
            double total = 0;
            for (Produit p : produits) {
                total += p.getPrix() * p.getQuantite();
            }
            return total;
        }

    }
