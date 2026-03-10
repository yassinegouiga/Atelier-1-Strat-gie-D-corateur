package Exercice2;

public class DocumentPDF extends Document {
    public DocumentPDF(String nom, String contenu) {
        super(nom + ".pdf", contenu);
    }
}
