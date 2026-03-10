package Exercice2;
public class DocumentDecorator extends Document {
    protected Document document;
    public DocumentDecorator(Document document){
        super(document.getNom(), document.getContenue());
        this.document = document;
    }
    public void setNom(String nom){
        document.setNom(nom);
    }
    public void setContenue(String contenue){
        document.setContenue(contenue);
    }
    public String getNom(){
        return document.getNom();
    }
    public String getContenue(){
        return document.getContenue();
    }
}
