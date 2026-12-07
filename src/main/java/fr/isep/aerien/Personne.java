package fr.isep.aerien;

public abstract class Personne {

    private String identifiant;
    private String nom;
    private String adresse;
    private String contact;

    public Personne(String identifiant, String nom, String adresse, String contact) {
        this.identifiant = identifiant;
        this.nom = nom;
        this.adresse = adresse;
        this.contact = contact;
    }

    // Affiche les informations de la personne et les renvoie
    public String obtenirInfos() {
        String infos = "Identifiant : " + identifiant
                + " | Nom : " + nom
                + " | Adresse : " + adresse
                + " | Contact : " + contact;
        System.out.println(infos);
        return infos;
    }

    public String getIdentifiant() {
        return identifiant;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }
}
