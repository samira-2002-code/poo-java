import java.util.ArrayList;

public class Instructeur {
    private int id;
    private String nom;
    private String specialisation;
    private ArrayList<Cours> coursEnseignes= new ArrayList<>();
    Instructeur(int id,String nom,String specialisation){
        this.id=id;
        this.nom=nom;
        this.specialisation=specialisation;
    }
}





