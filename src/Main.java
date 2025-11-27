package src;
import java.util.Scanner;

public class Main {
    public static final String RESET ="\u001b[0m" ;
    public static final String CYAN ="\u001b[36m" ;
    public static final String GREEN ="\u001b[32m" ;
    public static final String YELLOW ="\u001b[33m" ;
    public static final String BLUE ="\u001b[34m" ;
    public static final String RED ="\u001b[31m" ;
    public static final String PURPLE ="\u001b[35m" ;

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Service  service = new Service();
        int choix;

        do{
            System.out.println(CYAN +"=====  MENU GESTION DOCUMENT  ====="+RESET);
            System.out.println(GREEN+"1-Ajouter Livre"+BLUE);
            System.out.println(GREEN+"2-Ajouter journal"+RESET);
            System.out.println(GREEN+"3-Ajouter Magazine"+RESET);
            System.out.println(GREEN+"4-Ajouter Disque"+RESET);
            System.out.println(GREEN+"5-Afficher les documents enregistre"+RESET);
            System.out.println(GREEN+"6-Supprimer"+RESET);
            System.out.println(GREEN+"0-Quitter"+RESET);
            System.out.print(GREEN+"Entre votre Choix : "+RESET);


            choix = sc.nextInt(); sc.nextLine();

            switch(choix){
                //LIVRE
                case 1:
                    System.out.print("ID: "); String id = sc.nextLine();
                    System.out.print("Titre: "); String t = sc.nextLine();
                    System.out.print("Auteur: "); String a = sc.nextLine();
                    System.out.print("Nombre pages: "); String np = sc.nextLine();
                    System.out.print("Annee publication: "); String ap = sc.nextLine();
                    service.ajouter(new Livre(id, t, a,ap,np));
                    break;
                //JOURNAL
                case 2:
                    System.out.print("ID: "); String idj = sc.nextLine();
                    System.out.print("Titre: "); String tj = sc.nextLine();
                    System.out.print("Date de parution: "); String datej = sc.nextLine();
                    service.ajouter(new Journal(idj, tj, datej));
                    break;
                //MAGAZINE
                case 3:
                    System.out.print("ID: "); String idM = sc.nextLine();
                    System.out.print("Titre: "); String tM = sc.nextLine();
                    System.out.print("Numero: "); int numM  = sc.nextInt();
                    service.ajouter(new Magazine(idM, tM, numM));
                    break;
                //DISQUE
                case 4:
                    System.out.print("ID: "); String idD = sc.nextLine();
                    System.out.print("Titre: "); String tD = sc.nextLine();
                    System.out.print("Artiste: "); String artD = sc.nextLine();
                    service.ajouter(new Disque(idD, tD, artD));
                    break;

                case 5:
                    service.afficher();
                    break;
                case 6:
                    System.out.print("ID à supprimer: ");
                    service.supprimer(sc.nextLine());
                    break;
                case 0:
                    System.out.print("Fermeture......Au revor! ");
                    break;
                default:
                    System.out.print("Choix invalide! ");
            }
        } while(choix != 0);

        sc.close();
    }
}
