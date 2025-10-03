package entities;

public class Magazine extends Document {
    private int numero;
    private String mois;

    public Magazine(String titre, int annee, int numero, String mois) {
        super(titre, annee);
        this.numero = numero;
        this.mois = mois;
    }

    @Override
    public String toString() {
        return super.toString() + " (Magazine, numéro=" + numero + ", mois=" + mois + ")";
    }
}
