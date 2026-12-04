package org.l3tic.bibliotheque;

public class Revue extends Document {

    private int numero;
    private int annee;

    public Revue(String code, String titre, int numero, int annee) {
        super(code, titre);
        this.numero = numero;
        this.annee = annee;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        if (numero > 0) {
            this.numero = numero;
        }
    }

    public int getAnnee() {
        return annee;
    }

    public void setAnnee(int annee) {
        if (annee > 0) {
            this.annee = annee;
        }
    }

    public void emprunter() {
        if (isDisponible()) {
            setDisponible(false);
            System.out.println("La revue \"" + getTitre() + "\" a été empruntée avec succès.");
        } else {
            System.out.println("Impossible : la revue \"" + getTitre() + "\" est déjà empruntée.");
        }
    }

    public void rendre() {
        setDisponible(true);
        System.out.println("La revue \"" + getTitre() + "\" a été rendue. Merci !");
    }

    @Override
    public void afficherInfos() {
        System.out.println("----- REVUE -----");
        super.afficherInfos();
        System.out.println("Numéro     : " + numero);
        System.out.println("Année      : " + annee);
    }
}
