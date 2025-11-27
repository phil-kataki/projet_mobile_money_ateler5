package src;
import java.util.*;

public class Service {
    private List<Document> documents = new ArrayList<>();

    public void ajouter(Document d){
        documents.add(d);
        System.out.println("Document ajouté !");
    }
    public void afficher(){
        if(documents.isEmpty()) System.out.println("Aucun document.");
        for(Document d : documents) System.out.println(d);
    }
    public void supprimer(String id){
        documents.removeIf(d -> d.getId().equals(id));
        System.out.println("Supprimé si ID existait.");
    }
}
