package fr.isep.aerien;

import java.util.ArrayList;

public class Passager extends Personne {

    private String passeport;
    private ArrayList<Reservation> reservations = new ArrayList<>();

    public Passager(String identifiant, String nom, String adresse, String contact, String passeport) {
        super(identifiant, nom, adresse, contact);
        this.passeport = passeport;
    }

    @Override
    public String obtenirInfos() {
        String infos = super.obtenirInfos();
        System.out.println("   Passeport : " + passeport);
        return infos + "\n   Passeport : " + passeport;
    }

    // Réserve une liste de vols (par exemple un aller et un retour).
    // Renvoie la réservation créée, ou null si un des vols n'est pas réservable.
    public Reservation reserverVol(ArrayList<Vol> volsAReserver) {
        if (volsAReserver.isEmpty()) {
            System.out.println("Aucun vol à réserver.");
            return null;
        }
        for (Vol v : volsAReserver) {
            if (v.getEtat().equals("Annulé")) {
                System.out.println("Le vol " + v.getNumeroVol() + " est annulé.");
                return null;
            }
            if (v.nombrePlacesRestantes() <= 0) {
                System.out.println("Plus de place sur le vol " + v.getNumeroVol() + ".");
                return null;
            }
        }
        Reservation reservation = new Reservation(this, volsAReserver);
        reservations.add(reservation);
        return reservation;
    }

    // Annule la réservation du passager qui porte ce numéro
    public boolean annulerReservation(String numeroReservation) {
        for (Reservation r : reservations) {
            if (r.getNumeroReservation().equals(numeroReservation)) {
                r.annulerReservation();
                return true;
            }
        }
        System.out.println("Réservation " + numeroReservation + " introuvable.");
        return false;
    }

    public ArrayList<Reservation> obtenirReservations() {
        return reservations;
    }

    public String getPasseport() {
        return passeport;
    }

    public void setPasseport(String passeport) {
        this.passeport = passeport;
    }
}
