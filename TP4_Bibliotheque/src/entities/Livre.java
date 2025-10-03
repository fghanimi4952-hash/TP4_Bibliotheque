package entities;

// Hérite de Document
public class Livre extends Document {
    private String auteur;
    private int nbPages;

    public Livre(String titre, int annee, String auteur, int nbPages) {
        super(titre, annee);
        this.auteur = auteur;
        this.nbPages = nbPages;
    }

    public String getAuteur() { return auteur; }

    @Override
    public String toString() {
        return super.toString() + " (Livre, auteur=" + auteur + ", pages=" + nbPages + ")";
    }
}
