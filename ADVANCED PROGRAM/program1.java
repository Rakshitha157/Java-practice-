@FunctionalInterface
interface a{
    void show(int i);
}

public class program1 {
    public static void main(String[] args) {
        a obj = (int i) -> //lambda expression
        {
                System.out.println("In show..."+ i);
        };

        
        obj.show(5);
        
    }
    
}
