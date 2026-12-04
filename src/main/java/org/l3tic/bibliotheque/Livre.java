package org.l3tic.bibliotheque;

public class Livre extends Document {

    private String auteur;
    private int nbPages;

    public Livre(String code, String titre, String auteur, int nbPages) {
        super(code, titre);
        this.auteur = auteur;
        this.nbPages = nbPages;
    }

    public String getAuteur() {
        return auteur;
    }

    public void setAuteur(String auteur) {
        this.auteur = auteur;
    }

    public int getNbPages() {
        return nbPages;
    }

    public void setNbPages(int nbPages) {
        if (nbPages > 0) {
            this.nbPages = nbPages;
        }
    }

    public void emprunter() {
        if (isDisponible()) {
            setDisponible(false);
            System.out.println("Le livre \"" + getTitre() + "\" a été emprunté avec succès.");
        } else {
            System.out.println("Impossible : le livre \"" + getTitre() + "\" est déjà emprunté.");
        }
    }

    public void rendre() {
        setDisponible(true);
        System.out.println("Le livre \"" + getTitre() + "\" a été rendu. Merci !");
    }

    @Override
    public void afficherInfos() {
        System.out.println("----- LIVRE -----");
        super.afficherInfos();
        System.out.println("Auteur     : " + auteur);
        System.out.println("Nb pages   : " + nbPages);
    }
}
