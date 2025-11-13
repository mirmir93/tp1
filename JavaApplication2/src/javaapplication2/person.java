/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication2;

/**
 *
 * @author acher
 */
//class person
public class person {
    private String nom;
    private String prenom;
    private int an_de_naissance;

// constructeur avec 3 parametre    
public person (String nom, String prenom , int an_de_naissance ){
    this.nom = nom; // this. appl les variables en haut 
    this.prenom = prenom;
    this.an_de_naissance = an_de_naissance;
    compteur++;
    afficherNbPers();

    
}
// constructeur avec inconnu
public person ( String prenom , int an_de_naissance ){
    this.nom = "Inconnu"; // initialise nom à Inconnu
    this.prenom = prenom;
    this.an_de_naissance = an_de_naissance;
    compteur++;
    afficherNbPers();


}
// constructeur par defaut
public person (){
      this("Potter", "Harry", 1980 );   // appelle la fonction person qui a 3 argument
      

}

// getting  sert a donner des nom prenom et an de naissance
public String getnom(){
    return nom ;
}
public String getprenom(){
    return prenom ;
}
public int getan_de_naissance(){
    return an_de_naissance ;
}
 // setters avec void car retourne rien 
public void setnom(String nom){
    this.nom = nom;
}
public void setprenom(String prenom){
    this.prenom = prenom;
}
public void setan_de_naissance(int nom){
    this.an_de_naissance = an_de_naissance;
}

// fonction qui retourne l'âge
public int calcul_age(){
    int anne_en_cours = 2025;   
    return anne_en_cours - an_de_naissance;
}

public void afficherinfos(){
    System.out.println("Nom :   " +nom);
    System.out.println("Prenom :  " +prenom);
    System.out.println("L'age :  " +calcul_age());
      
}

public void mange(String nourriture){
    System.out.println(prenom + nom + " mange un/une " + nourriture);
}
private static int compteur = 0;
 // Méthode statique pour afficher le nombre de personnes créées
public static void afficherNbPers() {
    System.out.println("Nombre de personnes créées : " + compteur);
}

}