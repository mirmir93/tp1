/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package GestionMagasin;
import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author acher
 */


public class Exo4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Magasin magasin = new Magasin();
        magasin.ajouterProduit(new Produit(1, "Ordinateur", 899.99, 5));
        magasin.ajouterProduit(new Produit(2, "Souris", 19.99, 20));
        magasin.ajouterProduit(new Produit(3, "Clavier", 49.99, 15));

        Client client = new Client(1, "Amir", "amir@example.com");
        Panier panier = new Panier();

        int choix;
        do {
            System.out.println("\n--- Menu Magasin ---");
            System.out.println("1. Afficher les produits disponibles");
            System.out.println("2. Ajouter un produit au panier");
            System.out.println("3. Supprimer un produit au panier");
            System.out.println("4. Afficher le panier");
            System.out.println("5. Passer la commande");
            System.out.println("6. Quitter");
            System.out.print("Votre choix : ");
            choix = sc.nextInt();

            switch (choix) {
                case 1:
                    magasin.afficherProduitsDisponibles();
                    break;

                case 2:
                    System.out.print("Entrez le nom du produit à ajouter : ");
                    sc.nextLine();
                    String nomProduit = sc.nextLine();
                    Produit produitTrouve = magasin.trouverProduitParNom(nomProduit);
                    if (produitTrouve != null) {
                        panier.ajouterProduit(produitTrouve);
                    } else {
                        System.out.println("Produit introuvable.");
                    }
                    break;
                    
                case 3: 
                   System.out.print("Entrez le nom du produit à supprimer : ");
                   sc.nextLine(); // Consomme le retour à la ligne
                   String nomProduitSupp = sc.nextLine();
                   Produit produitSupp = panier.trouverProduitDansPanier(nomProduitSupp);
                    if (produitSupp != null) {
                        panier.supprimerProduit(produitSupp);
                    } else {
                        System.out.println("Produit introuvable dans le panier.");
    }



                case 4:
                    panier.afficherPanier();
                    break;

                case 5:
                    if (panier.getProduits().isEmpty()) {
                        System.out.println("Votre panier est vide. Ajoutez des produits avant de passer commande.");
                    } else {
                        Commande commande = new Commande(1001, client, new ArrayList<>(panier.getProduits()));
                        commande.afficherDetailsCommande();
                        System.out.println("Commande passée avec succès !");
                        panier.viderPanier();
                    }
                    break;

                case 6:
                    System.out.println("Merci de votre visite !");
                    break;

                default:
                    System.out.println("Choix invalide. Veuillez réessayer.");
            }
        } while (choix != 5);

        sc.close();
    }
}
