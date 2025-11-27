package src;
public abstract class Document {
    protected String id;
    protected String titre;

    public Document(String id, String titre) {
        this.id = id;
        this.titre = titre;
    }
    public String getId() { return id; }
    public String getTitre() { return titre; }
    public void setTitre(String t){ this.titre = t; }
    public abstract String getType();
    @Override
    public String toString(){
        return getType() + " | ID: " + id + " | Titre: " + titre;
    }
}
