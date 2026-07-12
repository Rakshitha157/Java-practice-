interface I1{
    void add();
    void sub();
}
interface I2{
    void mul();
    void div();
}

class child implements I1,I2{
    public void add(){
        System.out.println("Addition");
    }
    public void sub(){
        System.out.println("Subraction");
    }
    public void mul(){
        System.out.println("Multiplication");
    }
    public void div(){
        System.out.println("Division");
    }
}

public class program4 {
    public static void main(String[] args) {
        child c = new child();
        c.add();
        c.sub();
        c.mul();
        c.div();

    }
    
}
