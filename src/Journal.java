package src;
public class Journal extends Document {
    private String date;
    public Journal(String id, String titre, String date){
        super(id, titre);
        this.date = date;
    }
    @Override
    public String getType(){ return "Journal"; }
}
