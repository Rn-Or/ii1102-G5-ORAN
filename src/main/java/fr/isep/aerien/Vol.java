package fr.isep.aerien;

import java.time.LocalDateTime;
import java.util.ArrayList;

public class Vol {

    private String numeroVol;
    private Aeroport origine;
    private Aeroport destination;
    private LocalDateTime dateHeureDepart;
    private LocalDateTime dateHeureArrivee;
    private String etat; // "Créé", "Planifié" ou "Annulé"

    private Avion avion;
    private Pilote pilote;
    private ArrayList<PersonnelCabine> personnelCabine = new ArrayList<>();
    private ArrayList<Reservation> reservations = new ArrayList<>();

    public Vol(String numeroVol, Aeroport origine, Aeroport destination,
               LocalDateTime dateHeureDepart, LocalDateTime dateHeureArrivee) {
        this.numeroVol = numeroVol;
        this.origine = origine;
        this.destination = destination;
        this.dateHeureDepart = dateHeureDepart;
        this.dateHeureArrivee = dateHeureArrivee;
        this.etat = "Créé";
    }

    // Planifie le vol et l'enregistre dans les aéroports de départ et d'arrivée
    public boolean planifierVol() {
        if (etat.equals("Annulé")) {
            System.out.println("Le vol " + numeroVol + " est annulé, il ne peut pas être planifié.");
            return false;
        }
        if (!dateHeureArrivee.isAfter(dateHeureDepart)) {
            System.out.println("Le vol " + numeroVol + " arrive avant de partir !");
            return false;
        }
        etat = "Planifié";
        origine.affecterVol(this);
        destination.affecterVol(this);
        return true;
    }

    // Annule le vol et toutes ses réservations
    public void annulerVol() {
        etat = "Annulé";
        for (Reservation r : reservations) {
            r.annulerReservation();
        }
    }

    // Change les horaires du vol si l'avion est libre sur le nouveau créneau
    public boolean modifierVol(LocalDateTime nouveauDepart, LocalDateTime nouvelleArrivee) {
        if (!nouvelleArrivee.isAfter(nouveauDepart)) {
            System.out.println("L'arrivée doit être après le départ.");
            return false;
        }
        if (avion != null) {
            for (Vol v : avion.getVols()) {
                if (v != this && !v.getEtat().equals("Annulé") && v.chevauche(nouveauDepart, nouvelleArrivee)) {
                    System.out.println("L'avion n'est pas libre sur ce nouveau créneau.");
                    return false;
                }
            }
        }
        dateHeureDepart = nouveauDepart;
        dateHeureArrivee = nouvelleArrivee;
        return true;
    }

    // Renvoie la liste des passagers du vol (réservations non annulées)
    public ArrayList<Passager> listingPassager() {
        ArrayList<Passager> passagers = new ArrayList<>();
        for (Reservation r : reservations) {
            if (!r.getStatut().equals("Annulée") && !passagers.contains(r.getPassager())) {
                passagers.add(r.getPassager());
            }
        }
        return passagers;
    }

    // Vrai si le vol chevauche le créneau [debut, fin]
    public boolean chevauche(LocalDateTime debut, LocalDateTime fin) {
        return dateHeureDepart.isBefore(fin) && debut.isBefore(dateHeureArrivee);
    }

    public int nombrePlacesRestantes() {
        if (avion == null) {
            return 0; // pas d'avion = pas de place
        }
        int placesPrises = 0;
        for (Reservation r : reservations) {
            if (!r.getStatut().equals("Annulée")) {
                placesPrises++;
            }
        }
        return avion.getCapacite() - placesPrises;
    }

    public void ajouterPersonnelCabine(PersonnelCabine pc) {
        if (!personnelCabine.contains(pc)) {
            personnelCabine.add(pc);
        }
    }

    public void ajouterReservation(Reservation r) {
        if (!reservations.contains(r)) {
            reservations.add(r);
        }
    }

    public void retirerReservation(Reservation r) {
        reservations.remove(r);
    }

    public String obtenirInfos() {
        String nomAvion = "aucun";
        if (avion != null) {
            nomAvion = avion.getImmatriculation();
        }
        String nomPilote = "aucun";
        if (pilote != null) {
            nomPilote = pilote.getNom();
        }
        return "Vol " + numeroVol
                + " | " + origine.getVille() + " -> " + destination.getVille()
                + " | Départ : " + dateHeureDepart
                + " | Arrivée : " + dateHeureArrivee
                + " | État : " + etat
                + " | Avion : " + nomAvion
                + " | Pilote : " + nomPilote
                + " | Personnel cabine : " + personnelCabine.size()
                + " | Passagers : " + listingPassager().size();
    }

    public String getNumeroVol() {
        return numeroVol;
    }

    public Aeroport getOrigine() {
        return origine;
    }

    public Aeroport getDestination() {
        return destination;
    }

    public LocalDateTime getDateHeureDepart() {
        return dateHeureDepart;
    }

    public LocalDateTime getDateHeureArrivee() {
        return dateHeureArrivee;
    }

    public String getEtat() {
        return etat;
    }

    public Avion getAvion() {
        return avion;
    }

    public void setAvion(Avion avion) {
        this.avion = avion;
    }

    public Pilote getPilote() {
        return pilote;
    }

    public void setPilote(Pilote pilote) {
        this.pilote = pilote;
    }

    public ArrayList<PersonnelCabine> getPersonnelCabine() {
        return personnelCabine;
    }

    public ArrayList<Reservation> getReservations() {
        return reservations;
    }
}
