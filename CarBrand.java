public class CarBrand extends  Car {
    private String Name;
    private String Manifact;
    private int yearOfProduction;
    private boolean isCar;
    // constructor
    public CarBrand(){

    }
    //param construct
    public CarBrand(String Name , String Manifact,int yearOfProduction){
        super( Name ,Manifact,yearOfProduction);
        this.isCar=isCar;
    }
}

