class Subdivision {
    protected String name;
    protected String location;
    protected int areaSqm;
    protected String price;

    public Subdivision(String name, String location, int areaSqm, String price) {
        this.name = name;
        this.location = location;
        this.areaSqm = areaSqm;
        this.price = price;
    }

    public String getDescription() {
        return String.format("%s is located in %s, and has a %dsqm wide per unit with the price of %s",
                name, location, areaSqm, price);
    }
}


class HouseModel extends Subdivision {
    public HouseModel(String name, String location, int areaSqm, String price) {
        super(name, location, areaSqm, price);
    }
    
}


public class Homes {
    public static void main(String[] args) {
        HouseModel camilla = new HouseModel("The Camilla Homes", "Sta Rosa Laguna", 200, "5M");
        HouseModel fabella = new HouseModel("The Fabella Homes", "Sta Maria Bulacan", 300, "7M");

        System.out.println("Start: " + camilla.getDescription() + ".");
        System.out.println();
        System.out.println("Stop: " + fabella.getDescription() + ".");
    }
}