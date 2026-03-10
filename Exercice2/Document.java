package Exercice2;

public class Document {
     private String nom;
     private String contenue;
     public Document(String nom , String contenue){
        this.nom = nom;
        this.contenue = contenue;
     }
     public void setNom(String nom){   
           this.nom = nom;
     }
     public void setContenue(String contenue){
        this.contenue = contenue;
     }
     public String getNom(){
        return nom;
     }
     public String getContenue(){
        return contenue;
     }
     public void afficher(){
        System.out.println("Doc : " + getNom() + " Contenue : " + getContenue());
     }
}
