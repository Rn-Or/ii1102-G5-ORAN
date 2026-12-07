package fr.isep.aerien;

import java.time.LocalDateTime;
import java.util.ArrayList;

public class Avion {

    private String immatriculation;
    private String modele;
    private int capacite;
    private ArrayList<Vol> vols = new ArrayList<>();

    public Avion(String immatriculation, String modele, int capacite) {
        this.immatriculation = immatriculation;
        this.modele = modele;
        this.capacite = capacite;
    }

    // Affecte l'avion au vol, seulement s'il est disponible sur l'horaire du vol
    public boolean affecterVol(Vol vol) {
        if (!verifierDisponibilite(vol.getDateHeureDepart(), vol.getDateHeureArrivee())) {
            System.out.println("L'avion " + immatriculation + " n'est pas disponible pour le vol "
                    + vol.getNumeroVol() + ".");
            return false;
        }
        vols.add(vol);
        vol.setAvion(this);
        return true;
    }

    // Vérifie que l'avion n'a aucun vol (non annulé) qui chevauche le créneau [debut, fin]
    public boolean verifierDisponibilite(LocalDateTime debut, LocalDateTime fin) {
        for (Vol v : vols) {
            if (!v.getEtat().equals("Annulé") && v.chevauche(debut, fin)) {
                return false;
            }
        }
        return true;
    }

    public ArrayList<Vol> getVols() {
        return vols;
    }

    public String getImmatriculation() {
        return immatriculation;
    }

    public String getModele() {
        return modele;
    }

    public void setModele(String modele) {
        this.modele = modele;
    }

    public int getCapacite() {
        return capacite;
    }

    public void setCapacite(int capacite) {
        this.capacite = capacite;
    }
}
