package entities;

// Classe mère
public class Document {
    private static int compteur = 0;   // auto-incrément
    private final int numEnreg;
    private String titre;
    private int annee;

    public Document(String titre, int annee) {
        this.numEnreg = ++compteur;
        this.titre = titre;
        this.annee = annee;
    }

    public int getNumEnreg() { return numEnreg; }
    public String getTitre() { return titre; }
    public int getAnnee() { return annee; }

    @Override
    public String toString() {
        return "Document #" + numEnreg + " [" + titre + ", " + annee + "]";
    }
}

