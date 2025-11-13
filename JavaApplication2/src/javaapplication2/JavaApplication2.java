/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication2;

/**
 *
 * @author acher
 */
public class JavaApplication2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Création d'une instance (des personne) de la classe Personne 
   person personne1 = new person("Dupont", "Jean",2004);
   person personne2 = new person ("Phillipe", 2003);
   person personne3 = new person ();
   
   System.out.println("le nom , prenom et l'age de la personne1 est: " +personne1.getprenom()+" "+ personne1.getnom()+" " + personne1.calcul_age()+ " ans");
   personne1.mange("pizza");
   personne1.afficherinfos();
   personne1.setprenom("Georges");
   personne1.afficherinfos();
   personne3.afficherinfos();
   personne2.afficherinfos();
   person.afficherNbPers();
   
    }
    
    
}
