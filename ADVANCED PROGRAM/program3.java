

public class program3 {
    public static void main(String[] args) {

        int i =2;
        int j =0;
        int nums[] = new int[5]; //creating an array of size 5

        try{
            j = 18/i;
            System.out.println(nums[5]);
        }
        catch(ArithmeticException e){
            System.out.print("cannot divide by zero.."+e);
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Array index is out of bounds..."+e);
        }
        catch(Exception e) //this is the parent class of all exceptions,so it should be at the end
        {
            System.out.println("Something went wrong..."+e);
        }

        System.out.println(j);
        System.out.println("Bye...");
        
    }
    
}
