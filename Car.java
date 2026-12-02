public class Car {
private String Name;
private String ManiFacture;
private int yearOfProduction;

//constructor
    //default constructor
    public Car(){

         }
         //param constructor
         public Car(String Name,String ManiFacture,int yearOfProduction){
            this.Name=Name;
            this.ManiFacture=ManiFacture;
            this.yearOfProduction=yearOfProduction;
         }
         //getter and setters
    public String getName(){
        return Name;
    }
    public String getManiFacture() {
        return ManiFacture;
    }
    public int getYear(){
        return yearOfProduction;
    }
    public void setName(String Name) {
        this.Name=Name;
    }
    public void setManiFacture(String ManiFacture){
        this.ManiFacture=ManiFacture;
    }
    public void setYear(int yearOfProduction) {
        this.yearOfProduction=yearOfProduction;
    }
    //method
public void Display(){
        System.out.println("My freind "+this.Name+"'s Car was manifactured in "+this.ManiFacture+" in "+this.yearOfProduction+".");
}
}
