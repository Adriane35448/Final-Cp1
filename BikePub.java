class Bike {
	
    private String brand;
    private String type;
    private int cc;
    
    public Bike(String brand, String type, int cc){
        this.brand = brand;
        this.type = type;
        this.cc = cc;
    }

    public String start(){
        return " The "+cc+"cc "+brand+""+type+" bike start";
    }
    
    
    public String stop(){
        return " The "+cc+"cc "+brand+""+type+" bike stops";
    }

}

    public class BikePub {
    	
        public static void main(String[] args){
        	
            Bike bike1 = new Bike (" Yamaha ", " Sport", 1000);
            Bike bike2 = new Bike (" Honda ", " ADV Adventure", 700);
            
            System.out.println(bike1.start());
            System.out.println(bike2.stop());
        }
    }