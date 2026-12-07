package fr.isep.aerien;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {
        Compagnie compagnie = new Compagnie("ISEP Airlines");

        // ----- Aéroports
        Aeroport cdg = new Aeroport("CDG", "Paris", "Roissy-Charles de Gaulle");
        Aeroport ist = new Aeroport("IST", "Istanbul", "Istanbul Airport");
        Aeroport icn = new Aeroport("ICN", "Séoul", "Incheon");
        compagnie.ajouterAeroport(cdg);
        compagnie.ajouterAeroport(ist);
        compagnie.ajouterAeroport(icn);

        // ----- Avions
        Avion a320 = new Avion("F-HBXA", "Airbus A320", 180);
        Avion b787 = new Avion("F-HBXB", "Boeing 787", 250);
        compagnie.ajouterAvion(a320);
        compagnie.ajouterAvion(b787);

        // ----- Employés
        Pilote claire = new Pilote("E1", "Claire Martin", "Paris", "claire@mail.fr",
                "P-001", LocalDate.of(2015, 3, 1), "ATPL-1234", 8200);
        Pilote mehmet = new Pilote("E2", "Mehmet Yilmaz", "Lyon", "mehmet@mail.fr",
                "P-002", LocalDate.of(2018, 9, 15), "ATPL-5678", 5100);
        PersonnelCabine lucie = new PersonnelCabine("E3", "Lucie Bernard", "Paris", "lucie@mail.fr",
                "C-001", LocalDate.of(2020, 1, 10), "Chef de cabine");
        PersonnelCabine jiwoo = new PersonnelCabine("E4", "Ji-woo Park", "Paris", "jiwoo@mail.fr",
                "C-002", LocalDate.of(2022, 6, 1), "Hôtesse");
        compagnie.ajouterEmploye(claire);
        compagnie.ajouterEmploye(mehmet);
        compagnie.ajouterEmploye(lucie);
        compagnie.ajouterEmploye(jiwoo);

        // ----- Passagers
        compagnie.ajouterPassager(new Passager("P1", "Alice Durand", "Paris", "alice@mail.fr", "FR123456"));
        compagnie.ajouterPassager(new Passager("P2", "Bob Leroy", "Nantes", "bob@mail.fr", "FR654321"));

        System.out.println("===== Personnes =====");
        for (Employe e : compagnie.getEmployes()) {
            e.obtenirInfos();
        }
        for (Passager p : compagnie.getPassagers()) {
            p.obtenirInfos();
        }
        System.out.println("Rôle de E3 : " + compagnie.obtenirRole("E3"));

        // ----- Planning du 15 janvier 2027
        LocalDate jour = LocalDate.of(2027, 1, 15);
        Vol v1 = new Vol("IA100", cdg, ist, LocalDateTime.of(2027, 1, 15, 8, 0), LocalDateTime.of(2027, 1, 15, 11, 30));
        Vol v2 = new Vol("IA101", ist, cdg, LocalDateTime.of(2027, 1, 15, 13, 0), LocalDateTime.of(2027, 1, 15, 16, 30));
        Vol v3 = new Vol("IA200", cdg, icn, LocalDateTime.of(2027, 1, 15, 10, 0), LocalDateTime.of(2027, 1, 15, 22, 0));

        ArrayList<Vol> volsDuJour = new ArrayList<>();
        volsDuJour.add(v1);
        volsDuJour.add(v2);
        volsDuJour.add(v3);
        compagnie.planifierVol(jour, volsDuJour);

        // ----- Avions : l'A320 fait IA100 puis IA101, il est occupé à 10h donc IA200 prend le 787
        compagnie.affecterAvion("IA100");
        compagnie.affecterAvion("IA101");
        compagnie.affecterAvion("IA200");

        // ----- Équipages
        ArrayList<PersonnelCabine> equipe1 = new ArrayList<>();
        equipe1.add(lucie);
        compagnie.affecterEquipage("IA100", claire, equipe1);
        compagnie.affecterEquipage("IA101", claire, equipe1);

        ArrayList<PersonnelCabine> equipe2 = new ArrayList<>();
        equipe2.add(jiwoo);
        compagnie.affecterEquipage("IA200", mehmet, equipe2);

        // Claire est déjà sur IA100 à 10h : elle ne peut pas faire IA200
        System.out.println("\nEssai d'affecter Claire au IA200 :");
        compagnie.affecterEquipage("IA200", claire, equipe2);

        System.out.println("\n===== Planning du " + jour + " =====");
        for (Vol v : compagnie.planning(jour)) {
            System.out.println(v.obtenirInfos());
        }

        System.out.println("\nA320 libre de 9h à 10h ? "
                + a320.verifierDisponibilite(LocalDateTime.of(2027, 1, 15, 9, 0), LocalDateTime.of(2027, 1, 15, 10, 0)));
        System.out.println("A320 libre de 17h à 19h ? "
                + a320.verifierDisponibilite(LocalDateTime.of(2027, 1, 15, 17, 0), LocalDateTime.of(2027, 1, 15, 19, 0)));

        // ----- Réservations
        System.out.println("\n===== Réservations =====");
        ArrayList<Vol> allerRetour = new ArrayList<>();
        allerRetour.add(v1);
        allerRetour.add(v2);
        Reservation r1 = compagnie.reserverVol("P1", allerRetour);
        r1.confirmerReservation();

        ArrayList<Vol> seoul = new ArrayList<>();
        seoul.add(v3);
        Reservation r2 = compagnie.reserverVol("P2", seoul);

        System.out.println(compagnie.obtenirReservations(r1.getNumeroReservation()));
        System.out.println(compagnie.obtenirReservations(r2.getNumeroReservation()));
        System.out.println(compagnie.obtenirVol("IA100"));

        compagnie.annulerReservation(r2.getNumeroReservation());
        System.out.println("Après annulation : " + compagnie.obtenirReservations(r2.getNumeroReservation()));

        // ----- Annulation d'un vol
        compagnie.annulerVol("IA101");
        System.out.println("\nAprès annulation du IA101 :");
        System.out.println(compagnie.obtenirVol("IA101"));
        System.out.println(compagnie.obtenirReservations(r1.getNumeroReservation()));
    }
}
