//Demostration of the OOPS CONCEPT Abstraction
abstract class AbstrationDemo {

    abstract void method();
    abstract int method2();
    void method3(){
        System.out.println("This is normal method and must be implemented in abstract class and the same method can be called by child class also and that is overriding");
    }
}
class child extends AbstrationDemo{
            void method(){
                System.out.println("This is method 1");
            }
            int method2(){
                System.out.println("This is method 2");
                return 10;
            }
        

        }
public class program3{ 
    public static void main(String[] args) {
        child c = new child();
        c.method();
        c.method2();
        
    }
    
    }


    

