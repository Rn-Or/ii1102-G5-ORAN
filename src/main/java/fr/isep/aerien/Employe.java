package fr.isep.aerien;

import java.time.LocalDate;

public abstract class Employe extends Personne {

    private String numeroEmploye;
    private LocalDate dateEmbauche;

    public Employe(String identifiant, String nom, String adresse, String contact,
                   String numeroEmploye, LocalDate dateEmbauche) {
        super(identifiant, nom, adresse, contact);
        this.numeroEmploye = numeroEmploye;
        this.dateEmbauche = dateEmbauche;
    }

    // Chaque type d'employé donne son propre rôle
    public abstract String obtenirRole();

    @Override
    public String obtenirInfos() {
        String infos = super.obtenirInfos();
        String suite = "   Rôle : " + obtenirRole()
                + " | N° employé : " + numeroEmploye
                + " | Date d'embauche : " + dateEmbauche;
        System.out.println(suite);
        return infos + "\n" + suite;
    }

    public String getNumeroEmploye() {
        return numeroEmploye;
    }

    public void setNumeroEmploye(String numeroEmploye) {
        this.numeroEmploye = numeroEmploye;
    }

    public LocalDate getDateEmbauche() {
        return dateEmbauche;
    }

    public void setDateEmbauche(LocalDate dateEmbauche) {
        this.dateEmbauche = dateEmbauche;
    }
}
