class A{
    int age;
    public void show()
    {
        System.out.println("In show");
    }
    class B extends A{
        public void config()
        {
            System.out.println("In config");
        }
    }
}

public class program15 {
    public static void main(String[] args) {
        A obj = new A();
        obj.show();

        A.B obj1 = obj.new B();
        obj1.config();
        
    }
    
}
