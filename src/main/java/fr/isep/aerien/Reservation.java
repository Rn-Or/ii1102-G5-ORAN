package fr.isep.aerien;

import java.time.LocalDate;
import java.util.ArrayList;

public class Reservation {

    // Sert à donner un numéro différent à chaque réservation : R1, R2, R3...
    private static int compteur = 0;

    private String numeroReservation;
    private LocalDate dateReservation;
    private String statut; // "En attente", "Confirmée" ou "Annulée"
    private Passager passager;
    private ArrayList<Vol> vols = new ArrayList<>();

    public Reservation(Passager passager, ArrayList<Vol> volsReserves) {
        compteur++;
        this.numeroReservation = "R" + compteur;
        this.dateReservation = LocalDate.now();
        this.statut = "En attente";
        this.passager = passager;
        for (Vol v : volsReserves) {
            vols.add(v);
            v.ajouterReservation(this);
        }
    }

    public boolean confirmerReservation() {
        if (statut.equals("Annulée")) {
            System.out.println("Impossible de confirmer une réservation annulée.");
            return false;
        }
        statut = "Confirmée";
        return true;
    }

    public void annulerReservation() {
        statut = "Annulée";
    }

    // Remplace les vols de la réservation par de nouveaux vols
    public boolean modifierReservation(ArrayList<Vol> nouveauxVols) {
        if (statut.equals("Annulée")) {
            System.out.println("Impossible de modifier une réservation annulée.");
            return false;
        }
        for (Vol v : nouveauxVols) {
            if (!vols.contains(v) && (v.getEtat().equals("Annulé") || v.nombrePlacesRestantes() <= 0)) {
                System.out.println("Le vol " + v.getNumeroVol() + " n'est pas réservable.");
                return false;
            }
        }
        // On retire la réservation des anciens vols...
        for (Vol v : vols) {
            v.retirerReservation(this);
        }
        vols.clear();
        // ...puis on l'ajoute aux nouveaux
        for (Vol v : nouveauxVols) {
            vols.add(v);
            v.ajouterReservation(this);
        }
        return true;
    }

    public String obtenirInfos() {
        String infos = "Réservation " + numeroReservation
                + " | Statut : " + statut
                + " | Date : " + dateReservation
                + " | Passager : " + passager.getNom()
                + " | Vols :";
        for (Vol v : vols) {
            infos = infos + " " + v.getNumeroVol()
                    + " (" + v.getOrigine().getVille() + " -> " + v.getDestination().getVille() + ")";
        }
        return infos;
    }

    public String getNumeroReservation() {
        return numeroReservation;
    }

    public LocalDate getDateReservation() {
        return dateReservation;
    }

    public String getStatut() {
        return statut;
    }

    public Passager getPassager() {
        return passager;
    }

    public ArrayList<Vol> getVols() {
        return vols;
    }
}
