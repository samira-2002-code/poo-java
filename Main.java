import java.security.spec.RSAOtherPrimeInfo;

  //========================challenge 1 =======================================================
 /*class Personne {
   private String name;
  private  int age;
  private Passeport passeport;




    Personne(String name, int age,Passeport passeport) {
        this.name = name;
        this.age = age;
        this.passeport=passeport;


    }
   public String  getNom(){
        return name;
   }
   public void setName(String newName){
        this.name=newName;
   }
   public int getAge(){
        return age;
   }
    public void setAge(int newAge){
        this.age=newAge;
    }
    public Passeport getPasseport(){
        return  passeport;
    }
    public void setPasseport( Passeport newPasseport ){
        this.passeport=newPasseport;
    }


      void afficherInfos(){
        System.out.println("nom :" +name );
        System.out.println(" age : " +age );


    }
}

class Passeport{
    int numero;
    String nationalite;
    String dateExpiration;

    Passeport(int numero,String nationalite,String dateExpiration){
        this.numero=numero;
        this.nationalite=nationalite;
        this.dateExpiration=dateExpiration;
    }
    public int getNumero(){
        return numero;
    }
    public void setNumero( int newNumero  ){
        this.numero=newNumero;
    }



    public String getNationalite() {
        return nationalite;
    }
    public void setNationalite( ){
        this.nationalite=nationalite;
    }
    public String getDateExpiration() {
        return dateExpiration;
    }
    public void setDateExpiration(  ){
      this.dateExpiration=dateExpiration;
    }
}
public class Main {
    public static void main(String[] args ){
        Passeport p1=new Passeport(122,"fvgyuhijo","1234");

        Personne s1= new Personne("lina",23,p1);
        s1.setName("yassmin");
        s1.setAge(23);

        s1.afficherInfos();
        System.out.println(s1.getNom());
        System.out.println(s1.getAge());

    }

}



  */




 // =================================challenge 2 ===============================================
java
class Instructeur{
    private  int id;
    private String name;
  private   String specialisation;
    private List<Cours> coursSuivis = new ArrayList<>();

}
