package fr.isep.aerien;

import java.time.LocalDate;
import java.util.ArrayList;

public class PersonnelCabine extends Employe {

    private String qualification;
    private ArrayList<Vol> vols = new ArrayList<>();

    public PersonnelCabine(String identifiant, String nom, String adresse, String contact,
                           String numeroEmploye, LocalDate dateEmbauche, String qualification) {
        super(identifiant, nom, adresse, contact, numeroEmploye, dateEmbauche);
        this.qualification = qualification;
    }

    @Override
    public String obtenirRole() {
        return "Personnel cabine";
    }

    // Affecte ce membre de cabine à un vol, s'il est libre à ce moment-là
    public boolean affecterVol(Vol vol) {
        if (!estDisponible(vol)) {
            System.out.println(getNom() + " a déjà un vol sur ce créneau.");
            return false;
        }
        vols.add(vol);
        vol.ajouterPersonnelCabine(this);
        return true;
    }

    public ArrayList<Vol> obtenirVol() {
        return vols;
    }

    public boolean estDisponible(Vol nouveauVol) {
        for (Vol v : vols) {
            if (v != nouveauVol && !v.getEtat().equals("Annulé")
                    && v.chevauche(nouveauVol.getDateHeureDepart(), nouveauVol.getDateHeureArrivee())) {
                return false;
            }
        }
        return true;
    }

    public String getQualification() {
        return qualification;
    }

    public void setQualification(String qualification) {
        this.qualification = qualification;
    }
}
