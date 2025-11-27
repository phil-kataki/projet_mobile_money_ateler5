package src;
public class Livre extends Document {
    private String auteur;

    public Livre(String id, String titre, String auteur,String Annee_publication,String Nombre_page) {
        super(id, titre);
        this.auteur = auteur;
    }
    public void setAuteur(String a){ this.auteur = a; }
    @Override
    public String getType(){ return "Livre"; }
}
