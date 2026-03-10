package Exercice2;

public class Main {
    public static void main(String[] args) {
        Document doc = new DocumentTexte("rapport", "Ceci est un rapport confidentiel.");
        doc.afficher();
        doc = new DocumentChiffre(doc);
        doc.afficher();
        doc = new DocumentCompress(doc);
        doc.afficher();
    }
}
