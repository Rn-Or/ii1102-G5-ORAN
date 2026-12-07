package fr.isep.aerien;

import java.time.LocalDate;
import java.util.ArrayList;

public class Pilote extends Employe {

    private String licence;
    private int heuresDeVol;
    private ArrayList<Vol> vols = new ArrayList<>();

    public Pilote(String identifiant, String nom, String adresse, String contact,
                  String numeroEmploye, LocalDate dateEmbauche, String licence, int heuresDeVol) {
        super(identifiant, nom, adresse, contact, numeroEmploye, dateEmbauche);
        this.licence = licence;
        this.heuresDeVol = heuresDeVol;
    }

    @Override
    public String obtenirRole() {
        return "Pilote";
    }

    // Affecte le pilote à un vol, s'il n'a pas déjà un vol au même moment
    public boolean affecterVol(Vol vol) {
        if (!estDisponible(vol)) {
            System.out.println(getNom() + " a déjà un vol sur ce créneau.");
            return false;
        }
        // Si le vol avait déjà un autre pilote, on le retire de sa liste
        if (vol.getPilote() != null) {
            vol.getPilote().obtenirVol().remove(vol);
        }
        vols.add(vol);
        vol.setPilote(this);
        return true;
    }

    // Renvoie la liste des vols du pilote
    public ArrayList<Vol> obtenirVol() {
        return vols;
    }

    // Vérifie que le pilote n'a pas un autre vol qui chevauche celui-ci
    public boolean estDisponible(Vol nouveauVol) {
        for (Vol v : vols) {
            if (v != nouveauVol && !v.getEtat().equals("Annulé")
                    && v.chevauche(nouveauVol.getDateHeureDepart(), nouveauVol.getDateHeureArrivee())) {
                return false;
            }
        }
        return true;
    }

    public String getLicence() {
        return licence;
    }

    public void setLicence(String licence) {
        this.licence = licence;
    }

    public int getHeuresDeVol() {
        return heuresDeVol;
    }

    public void setHeuresDeVol(int heuresDeVol) {
        this.heuresDeVol = heuresDeVol;
    }
}
