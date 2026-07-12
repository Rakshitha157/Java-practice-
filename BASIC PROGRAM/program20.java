enum Laptop{
    HP(1000), DELL(3000), MACBOOK, ASUS(2000);

    private int price;

    //default constructor
    private Laptop(){
        price = 50000;
    }

    //constructor
    private Laptop(int price) {
        this.price = price;
    }
    //getter and setter

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }
    
}

public class program20 {
    public static void main(String[] args) {
        //Laptop lap = Laptop.MACBOOK;
        //System.out.println(lap + " : " + lap.getPrice());

        for(Laptop lap : Laptop.values()){
            System.out.println(lap + " : " + lap.getPrice());
        }
        
    }
    
}
