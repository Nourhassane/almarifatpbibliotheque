package org.l3tic.bibliotheque;

public class Main {

    public static void main(String[] args) {

        Livre livre1 = new Livre("L001", "Programmer en Java", "Mahamat Oumar", 900);
        Livre livre2 = new Livre("L002", "Réseaux informatiques", "Nour Hassane", 950);
        Revue revue1 = new Revue("R001", "Histoire", 1250, 2025);

        System.out.println("===== LISTE DES DOCUMENTS =====");
        //livre1.afficherInfos();
       // livre2.afficherInfos();
        revue1.afficherInfos();

       // System.out.println("\n===== TEST EMPRUNT =====");
       // livre1.emprunter();
      // livre1.emprunter();
       // livre1.afficherInfos();

        revue1.emprunter();

       // System.out.println("\n===== TEST RETOUR =====");
       // livre1.rendre();
       // livre1.afficherInfos();

        //revue1.rendre();
        //revue1.afficherInfos();

        System.out.println("\n===== TEST VÉRIFICATION =====");
        try {
            new Livre("L003", "", "Inconnu", 100);
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}
