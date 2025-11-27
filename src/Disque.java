package src;
public class Disque extends Document {
    private String artiste;
    public Disque(String id, String titre, String artiste){
        super(id, titre);
        this.artiste = artiste;
    }
    @Override
    public String getType(){ return "Disque"; }
}
