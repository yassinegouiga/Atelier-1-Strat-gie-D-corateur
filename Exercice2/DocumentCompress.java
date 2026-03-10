package Exercice2;

public class DocumentCompress extends DocumentDecorator {
    public DocumentCompress(Document document) {
        super(document);
    }
    public void setNom(String nom){
        document.setNom(nom + ".zip");
    }
    public void setContenue(String contenue){
        document.setContenue("[COMPRESSED] " + contenue);
    }
    @Override
    public String getNom() {
        return super.getNom() + ".zip";
    }
    @Override
    public String getContenue() {
        return "[COMPRESSED] " + super.getContenue();
    }
}
