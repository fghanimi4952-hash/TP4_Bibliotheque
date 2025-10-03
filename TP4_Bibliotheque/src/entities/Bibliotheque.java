package entities;

public class Bibliotheque {
    private Document[] docs;
    private int nbDocs;

    public Bibliotheque(int capacite) {
        this.docs = new Document[capacite];
        this.nbDocs = 0;
    }

    // Affiche tous les documents
    public void afficherDocuments() {
        System.out.println("Bibliothèque contient " + nbDocs + " documents :");
        for (int i = 0; i < nbDocs; i++) {
            System.out.println(" - " + docs[i]);
        }
    }

    // Ajoute un document
    public boolean ajouter(Document d) {
        if (nbDocs < docs.length) {
            docs[nbDocs++] = d;
            return true;
        }
        return false;
    }

    // Supprime un document
    public boolean supprimer(Document d) {
        for (int i = 0; i < nbDocs; i++) {
            if (docs[i].equals(d)) {
                docs[i] = docs[nbDocs - 1];
                nbDocs--;
                return true;
            }
        }
        return false;
    }

    // Chercher document par numéro
    public Document document(int numEnreg) {
        for (int i = 0; i < nbDocs; i++) {
            if (docs[i].getNumEnreg() == numEnreg) {
                return docs[i];
            }
        }
        return null;
    }

    // Affiche uniquement auteurs
    public void afficherAuteurs() {
        System.out.println("Auteurs dans la bibliothèque :");
        for (int i = 0; i < nbDocs; i++) {
            if (docs[i] instanceof Livre) {
                System.out.println(((Livre) docs[i]).getAuteur());
            }
        }
    }
}
