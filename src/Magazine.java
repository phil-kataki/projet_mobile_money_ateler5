package src;
public class Magazine extends Document {
    private int numero;
    public Magazine(String id, String titre, int numero){
        super(id, titre);
        this.numero = numero;
    }
    @Override
    public String getType(){ return "Magazine"; }
}
