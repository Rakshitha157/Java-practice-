class A{
    public A()
    { 
        System.out.println("In A");
    }
    public A(int n)
    {
        System.out.println("In a int");
    }

}

class B extends A{
    public B()
    {
        super(5);
        System.out.println("In B");
    }
    public B(int n)
    {
        this();
        //super(n);  every constructor has the HIDDEN METHOD Super() ==> which calls the parent constructor 1st
        System.out.println("In B int");
    }

}
public class program12 {
    public static void main(String[] args) {
        B obj = new B(5);
        
    }
    
}
