//Dynamic method dispatch
class A{
    public void show()
    {
        System.out.println("In a");
    }
}
class B extends A{
    public void show1()
    {
        System.out.println("In B");
    }
}

public class program13 {
    public static void main(String[] args) {
        A obj = (A)new B(); //upcasting
        obj.show();

        B obj1 = (B)obj; //downcasting
        obj1.show1();
        

    }
    
}
