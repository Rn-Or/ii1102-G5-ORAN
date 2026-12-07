package fr.isep.aerien;

import java.util.ArrayList;

public class Aeroport {

    private String nom;
    private String ville;
    private String description;
    private ArrayList<Vol> volsDepart = new ArrayList<>();
    private ArrayList<Vol> volsArrivee = new ArrayList<>();

    public Aeroport(String nom, String ville, String description) {
        this.nom = nom;
        this.ville = ville;
        this.description = description;
    }

    // Ajoute le vol dans la liste des départs ou des arrivées de l'aéroport
    public void affecterVol(Vol vol) {
        if (vol.getOrigine() == this && !volsDepart.contains(vol)) {
            volsDepart.add(vol);
        }
        if (vol.getDestination() == this && !volsArrivee.contains(vol)) {
            volsArrivee.add(vol);
        }
    }

    public ArrayList<Vol> getVolsDepart() {
        return volsDepart;
    }

    public ArrayList<Vol> getVolsArrivee() {
        return volsArrivee;
    }

    public String getNom() {
        return nom;
    }

    public String getVille() {
        return ville;
    }

    public void setVille(String ville) {
        this.ville = ville;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
