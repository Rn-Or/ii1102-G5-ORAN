package fr.isep.aerien;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class CompagnieTest {

    private Compagnie compagnie;
    private Aeroport paris;
    private Aeroport istanbul;
    private Avion avion;
    private Pilote pilote;
    private PersonnelCabine hotesse;
    private LocalDate jour = LocalDate.of(2027, 1, 15);

    @BeforeEach
    public void preparer() {
        compagnie = new Compagnie("Test");
        paris = new Aeroport("CDG", "Paris", "");
        istanbul = new Aeroport("IST", "Istanbul", "");
        compagnie.ajouterAeroport(paris);
        compagnie.ajouterAeroport(istanbul);

        avion = new Avion("A1", "A320", 2); // seulement 2 places pour tester un vol complet
        compagnie.ajouterAvion(avion);

        pilote = new Pilote("E1", "Pilote", "", "", "P1", jour, "L1", 1000);
        hotesse = new PersonnelCabine("E2", "Hôtesse", "", "", "C1", jour, "Hôtesse");
        compagnie.ajouterEmploye(pilote);
        compagnie.ajouterEmploye(hotesse);

        compagnie.ajouterPassager(new Passager("P1", "Alice", "", "", "X1"));
        compagnie.ajouterPassager(new Passager("P2", "Bob", "", "", "X2"));
        compagnie.ajouterPassager(new Passager("P3", "Chloé", "", "", "X3"));
    }

    // Crée un vol Paris -> Istanbul entre deux heures de la journée
    private Vol creerVol(String numero, int heureDepart, int heureArrivee) {
        Vol v = new Vol(numero, paris, istanbul,
                LocalDateTime.of(2027, 1, 15, heureDepart, 0),
                LocalDateTime.of(2027, 1, 15, heureArrivee, 0));
        compagnie.ajouterVol(v);
        return v;
    }

    private ArrayList<Vol> liste(Vol v) {
        ArrayList<Vol> l = new ArrayList<>();
        l.add(v);
        return l;
    }

    // ---------- Personnes

    @Test
    public void testObtenirRole() {
        assertEquals("Pilote", compagnie.obtenirRole("E1"));
        assertEquals("Personnel cabine", compagnie.obtenirRole("E2"));
        assertEquals("Employé introuvable", compagnie.obtenirRole("E99"));
    }

    @Test
    public void testObtenirInfos() {
        String infos = compagnie.chercherPassager("P1").obtenirInfos();
        assertTrue(infos.contains("Alice"));
        assertTrue(infos.contains("X1"));
    }

    // ---------- CRUD

    @Test
    public void testCrudAvion() {
        assertTrue(compagnie.ajouterAvion(new Avion("A2", "B737", 150)));
        assertFalse(compagnie.ajouterAvion(new Avion("A2", "B737", 150))); // doublon
        assertNotNull(compagnie.chercherAvion("A2"));
        assertTrue(compagnie.modifierAvion("A2", "B737 MAX", 170));
        assertEquals(170, compagnie.chercherAvion("A2").getCapacite());
        assertTrue(compagnie.supprimerAvion("A2"));
        assertNull(compagnie.chercherAvion("A2"));
    }

    @Test
    public void testCrudPassager() {
        assertTrue(compagnie.modifierPassager("P1", "Alice D.", "Lyon", "a@mail.fr", "X9"));
        assertEquals("Lyon", compagnie.chercherPassager("P1").getAdresse());
        assertTrue(compagnie.supprimerPassager("P1"));
        assertNull(compagnie.chercherPassager("P1"));
        assertFalse(compagnie.supprimerPassager("P1"));
    }

    // ---------- Vols

    @Test
    public void testPlanifierVol() {
        Vol v = new Vol("V1", paris, istanbul, LocalDateTime.of(2027, 1, 15, 8, 0), LocalDateTime.of(2027, 1, 15, 10, 0));
        compagnie.planifierVol(jour, liste(v));
        assertEquals("Planifié", v.getEtat());
        assertTrue(paris.getVolsDepart().contains(v));
        assertTrue(istanbul.getVolsArrivee().contains(v));
        assertEquals(1, compagnie.planning(jour).size());
    }

    @Test
    public void testPlanifierVolMauvaisJour() {
        Vol v = new Vol("V1", paris, istanbul, LocalDateTime.of(2027, 1, 16, 8, 0), LocalDateTime.of(2027, 1, 16, 10, 0));
        compagnie.planifierVol(jour, liste(v));
        assertEquals("Créé", v.getEtat());
    }

    @Test
    public void testAffecterEquipage() {
        Vol v = creerVol("V1", 8, 10);
        ArrayList<PersonnelCabine> equipe = new ArrayList<>();
        equipe.add(hotesse);
        assertTrue(compagnie.affecterEquipage("V1", pilote, equipe));
        assertEquals(pilote, v.getPilote());
        assertTrue(pilote.obtenirVol().contains(v));
        assertTrue(hotesse.obtenirVol().contains(v));
    }

    @Test
    public void testPiloteDejaOccupe() {
        creerVol("V1", 8, 11);
        creerVol("V2", 10, 12); // chevauche V1
        ArrayList<PersonnelCabine> equipe = new ArrayList<>();
        equipe.add(hotesse);
        assertTrue(compagnie.affecterEquipage("V1", pilote, equipe));
        assertFalse(compagnie.affecterEquipage("V2", pilote, equipe));
    }

    @Test
    public void testAnnulerVol() {
        Vol v = creerVol("V1", 8, 10);
        compagnie.affecterAvion("V1");
        Reservation r = compagnie.reserverVol("P1", liste(v));
        assertTrue(compagnie.annulerVol("V1"));
        assertEquals("Annulé", v.getEtat());
        assertEquals("Annulée", r.getStatut());
    }

    @Test
    public void testObtenirVol() {
        creerVol("V1", 8, 10);
        assertTrue(compagnie.obtenirVol("V1").contains("V1"));
        assertEquals("Vol introuvable", compagnie.obtenirVol("V99"));
    }

    // ---------- Avions

    @Test
    public void testVerifierDisponibilite() {
        Vol v = creerVol("V1", 8, 11);
        assertTrue(avion.affecterVol(v));
        LocalDateTime h6 = LocalDateTime.of(2027, 1, 15, 6, 0);
        LocalDateTime h7 = LocalDateTime.of(2027, 1, 15, 7, 0);
        LocalDateTime h8 = LocalDateTime.of(2027, 1, 15, 8, 0);
        LocalDateTime h9 = LocalDateTime.of(2027, 1, 15, 9, 0);
        LocalDateTime h10 = LocalDateTime.of(2027, 1, 15, 10, 0);
        LocalDateTime h11 = LocalDateTime.of(2027, 1, 15, 11, 0);
        LocalDateTime h12 = LocalDateTime.of(2027, 1, 15, 12, 0);

        assertFalse(avion.verifierDisponibilite(h7, h9));   // chevauche le début
        assertFalse(avion.verifierDisponibilite(h10, h12)); // chevauche la fin
        assertFalse(avion.verifierDisponibilite(h9, h10));  // à l'intérieur
        assertFalse(avion.verifierDisponibilite(h6, h12));  // englobe le vol
        assertTrue(avion.verifierDisponibilite(h6, h8));    // juste avant
        assertTrue(avion.verifierDisponibilite(h11, h12));  // juste après
    }

    @Test
    public void testAffecterAvion() {
        creerVol("V1", 8, 11);
        creerVol("V2", 9, 12);
        assertEquals(avion, compagnie.affecterAvion("V1"));
        assertNull(compagnie.affecterAvion("V2")); // le seul avion est déjà pris

        Avion avion2 = new Avion("A2", "B787", 200);
        compagnie.ajouterAvion(avion2);
        assertEquals(avion2, compagnie.affecterAvion("V2"));
    }

    @Test
    public void testModifierVol() {
        Vol v1 = creerVol("V1", 8, 10);
        Vol v2 = creerVol("V2", 12, 14);
        avion.affecterVol(v1);
        avion.affecterVol(v2);
        assertFalse(v2.modifierVol(LocalDateTime.of(2027, 1, 15, 9, 0), LocalDateTime.of(2027, 1, 15, 11, 0)));
        assertTrue(v2.modifierVol(LocalDateTime.of(2027, 1, 15, 11, 0), LocalDateTime.of(2027, 1, 15, 13, 0)));
    }

    // ---------- Réservations

    @Test
    public void testReserverPlusieursVols() {
        Vol v1 = creerVol("V1", 8, 10);
        Vol v2 = creerVol("V2", 12, 14);
        compagnie.affecterAvion("V1");
        compagnie.affecterAvion("V2");
        ArrayList<Vol> volsAReserver = new ArrayList<>();
        volsAReserver.add(v1);
        volsAReserver.add(v2);

        Reservation r = compagnie.reserverVol("P1", volsAReserver);
        assertNotNull(r);
        assertEquals(2, r.getVols().size());
        assertEquals("En attente", r.getStatut());
        assertEquals(1, v1.listingPassager().size());
    }

    @Test
    public void testVolComplet() {
        Vol v = creerVol("V1", 8, 10);
        compagnie.affecterAvion("V1"); // 2 places
        assertNotNull(compagnie.reserverVol("P1", liste(v)));
        assertNotNull(compagnie.reserverVol("P2", liste(v)));
        assertNull(compagnie.reserverVol("P3", liste(v)));
    }

    @Test
    public void testAnnulerReservation() {
        Vol v = creerVol("V1", 8, 10);
        compagnie.affecterAvion("V1");
        Reservation r = compagnie.reserverVol("P1", liste(v));
        compagnie.reserverVol("P2", liste(v));
        assertTrue(compagnie.annulerReservation(r.getNumeroReservation()));
        assertEquals("Annulée", r.getStatut());
        assertEquals(1, v.nombrePlacesRestantes());
    }

    @Test
    public void testObtenirReservations() {
        Vol v = creerVol("V1", 8, 10);
        compagnie.affecterAvion("V1");
        Reservation r = compagnie.reserverVol("P1", liste(v));
        String infos = compagnie.obtenirReservations(r.getNumeroReservation());
        assertTrue(infos.contains("Alice"));
        assertEquals("Réservation introuvable", compagnie.obtenirReservations("R999"));
    }

    @Test
    public void testConfirmerEtModifierReservation() {
        Vol v1 = creerVol("V1", 8, 10);
        Vol v2 = creerVol("V2", 15, 17);
        compagnie.affecterAvion("V1");
        compagnie.affecterAvion("V2");
        Reservation r = compagnie.reserverVol("P1", liste(v1));
        assertTrue(r.confirmerReservation());
        assertEquals("Confirmée", r.getStatut());

        assertTrue(r.modifierReservation(liste(v2)));
        assertTrue(r.getVols().contains(v2));
        assertEquals(0, v1.listingPassager().size());

        r.annulerReservation();
        assertFalse(r.confirmerReservation());
    }
}
