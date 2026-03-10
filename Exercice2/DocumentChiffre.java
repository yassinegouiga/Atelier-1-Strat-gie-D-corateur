package Exercice2;

public class DocumentChiffre extends DocumentDecorator {
    public DocumentChiffre(Document document) {
        super(document);
    }
    public void setNom(String nom){
        document.setNom(nom + ".enc");
    }
    public void setContenue(String contenue){
        document.setContenue("[ENCRYPTED] " + contenue);
    }
    @Override
    public String getNom() {
        return super.getNom() + ".enc";
    }
    @Override
    public String getContenue() {
        return "[ENCRYPTED] " + super.getContenue();
    }
}
