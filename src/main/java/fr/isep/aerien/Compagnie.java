package fr.isep.aerien;

import java.time.LocalDate;
import java.util.ArrayList;

// Regroupe toutes les données de la compagnie et les méthodes CRUD
// (ajouter, chercher, modifier, supprimer) pour chaque type d'objet.
public class Compagnie {

    private String nom;
    private ArrayList<Employe> employes = new ArrayList<>();
    private ArrayList<Passager> passagers = new ArrayList<>();
    private ArrayList<Vol> vols = new ArrayList<>();
    private ArrayList<Avion> avions = new ArrayList<>();
    private ArrayList<Aeroport> aeroports = new ArrayList<>();
    private ArrayList<Reservation> reservations = new ArrayList<>();

    public Compagnie(String nom) {
        this.nom = nom;
    }

    // =====================================================================
    // CRUD Employés
    // =====================================================================

    public boolean ajouterEmploye(Employe e) {
        if (chercherEmploye(e.getIdentifiant()) != null) {
            System.out.println("L'employé " + e.getIdentifiant() + " existe déjà.");
            return false;
        }
        employes.add(e);
        return true;
    }

    public Employe chercherEmploye(String identifiant) {
        for (Employe e : employes) {
            if (e.getIdentifiant().equals(identifiant)) {
                return e;
            }
        }
        return null;
    }

    public boolean modifierEmploye(String identifiant, String nom, String adresse, String contact) {
        Employe e = chercherEmploye(identifiant);
        if (e == null) {
            return false;
        }
        e.setNom(nom);
        e.setAdresse(adresse);
        e.setContact(contact);
        return true;
    }

    public boolean supprimerEmploye(String identifiant) {
        Employe e = chercherEmploye(identifiant);
        if (e == null) {
            return false;
        }
        employes.remove(e);
        return true;
    }

    // =====================================================================
    // CRUD Passagers
    // =====================================================================

    public boolean ajouterPassager(Passager p) {
        if (chercherPassager(p.getIdentifiant()) != null) {
            System.out.println("Le passager " + p.getIdentifiant() + " existe déjà.");
            return false;
        }
        passagers.add(p);
        return true;
    }

    public Passager chercherPassager(String identifiant) {
        for (Passager p : passagers) {
            if (p.getIdentifiant().equals(identifiant)) {
                return p;
            }
        }
        return null;
    }

    public boolean modifierPassager(String identifiant, String nom, String adresse, String contact, String passeport) {
        Passager p = chercherPassager(identifiant);
        if (p == null) {
            return false;
        }
        p.setNom(nom);
        p.setAdresse(adresse);
        p.setContact(contact);
        p.setPasseport(passeport);
        return true;
    }

    public boolean supprimerPassager(String identifiant) {
        Passager p = chercherPassager(identifiant);
        if (p == null) {
            return false;
        }
        passagers.remove(p);
        return true;
    }

    // =====================================================================
    // CRUD Avions
    // =====================================================================

    public boolean ajouterAvion(Avion a) {
        if (chercherAvion(a.getImmatriculation()) != null) {
            System.out.println("L'avion " + a.getImmatriculation() + " existe déjà.");
            return false;
        }
        avions.add(a);
        return true;
    }

    public Avion chercherAvion(String immatriculation) {
        for (Avion a : avions) {
            if (a.getImmatriculation().equals(immatriculation)) {
                return a;
            }
        }
        return null;
    }

    public boolean modifierAvion(String immatriculation, String modele, int capacite) {
        Avion a = chercherAvion(immatriculation);
        if (a == null) {
            return false;
        }
        a.setModele(modele);
        a.setCapacite(capacite);
        return true;
    }

    public boolean supprimerAvion(String immatriculation) {
        Avion a = chercherAvion(immatriculation);
        if (a == null) {
            return false;
        }
        avions.remove(a);
        return true;
    }

    // =====================================================================
    // CRUD Aéroports
    // =====================================================================

    public boolean ajouterAeroport(Aeroport a) {
        if (chercherAeroport(a.getNom()) != null) {
            System.out.println("L'aéroport " + a.getNom() + " existe déjà.");
            return false;
        }
        aeroports.add(a);
        return true;
    }

    public Aeroport chercherAeroport(String nom) {
        for (Aeroport a : aeroports) {
            if (a.getNom().equals(nom)) {
                return a;
            }
        }
        return null;
    }

    public boolean modifierAeroport(String nom, String ville, String description) {
        Aeroport a = chercherAeroport(nom);
        if (a == null) {
            return false;
        }
        a.setVille(ville);
        a.setDescription(description);
        return true;
    }

    public boolean supprimerAeroport(String nom) {
        Aeroport a = chercherAeroport(nom);
        if (a == null) {
            return false;
        }
        aeroports.remove(a);
        return true;
    }

    // =====================================================================
    // CRUD Vols
    // =====================================================================

    public boolean ajouterVol(Vol v) {
        if (chercherVol(v.getNumeroVol()) != null) {
            System.out.println("Le vol " + v.getNumeroVol() + " existe déjà.");
            return false;
        }
        vols.add(v);
        return true;
    }

    public Vol chercherVol(String numeroVol) {
        for (Vol v : vols) {
            if (v.getNumeroVol().equals(numeroVol)) {
                return v;
            }
        }
        return null;
    }

    // Pour modifier un vol, on utilise modifierVol() de la classe Vol (changement d'horaires)

    public boolean supprimerVol(String numeroVol) {
        Vol v = chercherVol(numeroVol);
        if (v == null) {
            return false;
        }
        vols.remove(v);
        return true;
    }

    // =====================================================================
    // CRUD Réservations
    // =====================================================================

    public Reservation chercherReservation(String numeroReservation) {
        for (Reservation r : reservations) {
            if (r.getNumeroReservation().equals(numeroReservation)) {
                return r;
            }
        }
        return null;
    }

    public boolean supprimerReservation(String numeroReservation) {
        Reservation r = chercherReservation(numeroReservation);
        if (r == null) {
            return false;
        }
        reservations.remove(r);
        return true;
    }

    // =====================================================================
    // Gestion des personnes
    // =====================================================================

    // Renvoie le rôle d'un employé à partir de son identifiant
    public String obtenirRole(String identifiant) {
        Employe e = chercherEmploye(identifiant);
        if (e == null) {
            return "Employé introuvable";
        }
        return e.obtenirRole();
    }

    // =====================================================================
    // Gestion des réservations
    // =====================================================================

    // Le passager réserve un ou plusieurs vols ; la compagnie garde la réservation
    public Reservation reserverVol(String identifiantPassager, ArrayList<Vol> volsAReserver) {
        Passager p = chercherPassager(identifiantPassager);
        if (p == null) {
            System.out.println("Passager introuvable.");
            return null;
        }
        Reservation r = p.reserverVol(volsAReserver);
        if (r != null) {
            reservations.add(r);
        }
        return r;
    }

    public boolean annulerReservation(String numeroReservation) {
        Reservation r = chercherReservation(numeroReservation);
        if (r == null) {
            System.out.println("Réservation introuvable.");
            return false;
        }
        r.annulerReservation();
        return true;
    }

    // Renvoie les informations d'une réservation à partir de son numéro
    public String obtenirReservations(String numeroReservation) {
        Reservation r = chercherReservation(numeroReservation);
        if (r == null) {
            return "Réservation introuvable";
        }
        return r.obtenirInfos();
    }

    // =====================================================================
    // Gestion des vols
    // =====================================================================

    // Planifie tous les vols d'une journée
    public void planifierVol(LocalDate jour, ArrayList<Vol> volsDuJour) {
        for (Vol v : volsDuJour) {
            if (!v.getDateHeureDepart().toLocalDate().equals(jour)) {
                System.out.println("Le vol " + v.getNumeroVol() + " ne part pas le " + jour + ", il est ignoré.");
            } else {
                if (chercherVol(v.getNumeroVol()) == null) {
                    vols.add(v);
                }
                v.planifierVol();
            }
        }
    }

    // Renvoie les vols qui partent un jour donné
    public ArrayList<Vol> planning(LocalDate jour) {
        ArrayList<Vol> resultat = new ArrayList<>();
        for (Vol v : vols) {
            if (v.getDateHeureDepart().toLocalDate().equals(jour)) {
                resultat.add(v);
            }
        }
        return resultat;
    }

    // Affecte un équipage (un pilote + du personnel cabine) à un vol
    public boolean affecterEquipage(String numeroVol, Pilote pilote, ArrayList<PersonnelCabine> equipeCabine) {
        Vol vol = chercherVol(numeroVol);
        if (vol == null) {
            System.out.println("Vol introuvable.");
            return false;
        }
        if (equipeCabine.isEmpty()) {
            System.out.println("Il faut au moins une personne en cabine.");
            return false;
        }
        // On vérifie d'abord que tout le monde est libre
        if (!pilote.estDisponible(vol)) {
            System.out.println(pilote.getNom() + " n'est pas disponible.");
            return false;
        }
        for (PersonnelCabine pc : equipeCabine) {
            if (!pc.estDisponible(vol)) {
                System.out.println(pc.getNom() + " n'est pas disponible.");
                return false;
            }
        }
        // Puis on affecte
        pilote.affecterVol(vol);
        for (PersonnelCabine pc : equipeCabine) {
            pc.affecterVol(vol);
        }
        return true;
    }

    // Renvoie les informations d'un vol à partir de son numéro
    public String obtenirVol(String numeroVol) {
        Vol v = chercherVol(numeroVol);
        if (v == null) {
            return "Vol introuvable";
        }
        return v.obtenirInfos();
    }

    public boolean annulerVol(String numeroVol) {
        Vol v = chercherVol(numeroVol);
        if (v == null) {
            System.out.println("Vol introuvable.");
            return false;
        }
        v.annulerVol();
        return true;
    }

    // =====================================================================
    // Gestion des avions
    // =====================================================================

    // Cherche le premier avion disponible et l'affecte au vol
    public Avion affecterAvion(String numeroVol) {
        Vol vol = chercherVol(numeroVol);
        if (vol == null) {
            System.out.println("Vol introuvable.");
            return null;
        }
        for (Avion a : avions) {
            if (a.verifierDisponibilite(vol.getDateHeureDepart(), vol.getDateHeureArrivee())) {
                a.affecterVol(vol);
                return a;
            }
        }
        System.out.println("Aucun avion disponible pour le vol " + numeroVol + ".");
        return null;
    }

    // =====================================================================
    // Getters
    // =====================================================================

    public String getNom() {
        return nom;
    }

    public ArrayList<Employe> getEmployes() {
        return employes;
    }

    public ArrayList<Passager> getPassagers() {
        return passagers;
    }

    public ArrayList<Vol> getVols() {
        return vols;
    }

    public ArrayList<Avion> getAvions() {
        return avions;
    }

    public ArrayList<Aeroport> getAeroports() {
        return aeroports;
    }

    public ArrayList<Reservation> getReservations() {
        return reservations;
    }
}
