class Mobile{
    //Static variables
    String brand;
    static String name;
    int price;

    public void show()
{
    System.out.println(brand + " : " + name + " :" + price);
}

}


public class program11 {
    public static void main(String[] args) {
        Mobile obj = new Mobile();
        obj.brand="Samsung";
        obj.name="Smartphone";
        obj.price=2000;

        Mobile obj1 = new Mobile();
        obj1.brand="apple";
        obj1.name="Smartphone";
        obj1.price=5000;

        Mobile.name = "Rakshitha phone"; //static variables can alaso be accessed using CLASS NAME(best option)
        //static variables sets a default value for a instance variable and it affects all the values and makes it same for all

        obj.show();
        obj1.show();
    }
    
}
