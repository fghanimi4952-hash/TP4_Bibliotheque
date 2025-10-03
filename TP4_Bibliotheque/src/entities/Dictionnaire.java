package entities;

public class Dictionnaire extends Document {
    private String langue;

    public Dictionnaire(String titre, int annee, String langue) {
        super(titre, annee);
        this.langue = langue;
    }

    @Override
    public String toString() {
        return super.toString() + " (Dictionnaire, langue=" + langue + ")";
    }
}
