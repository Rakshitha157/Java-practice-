@FunctionalInterface
interface a{
    int add(int i,int j);
}

public class program2 {
    public static void main(String[] args) {
        a obj = (i,j) -> i+j;

        int result = obj.add(5,4);
        System.out.println("Result: " + result);
        
    }
    
}
