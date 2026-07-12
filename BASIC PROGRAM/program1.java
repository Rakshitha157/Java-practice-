import java.util.Scanner;
//BASIC JAVA PROGRAMS

public class program1{
    public static void main(String[] args) {
        //Hello world program
        System.out.println("Hello World");

        Scanner sc = new Scanner(System.in);
        
        //Getting the input from the user
        System.out.println("Enter your age");
        int age = sc.nextInt();
        System.out.println("Your age is:"+age);

        System.out.println("Enter your name");
        String name = sc.nextLine();
        System.err.println("Congragulations on your offer Rakshitha!!");
        
        //adding two numbers
        int a=10;
        int b=20;
        int c= a+b;
        System.out.println("Addition is"+c);

        //swapping two numbers using temp
        int temp = a;
        a=b;
        b=temp;
        System.out.println("After swapping: A = "+a);
        System.out.println("After swapping: B = "+b);

        //swapping two numbers without temp
        //cant redeclare as we declared it already
        a=10;
        b=20;
        
        a=a+b;
        b=a-b;
        a=a-b;
        System.out.println("After swapping without temp A= "+a);
        System.out.println("After swapping without temp B= "+b);

        //checking odd or even
        System.out.println("Enter any number: ");
        int num = sc.nextInt();
        if(num % 2==0){
            System.out.println("Even number");
        }else{
            System.out.println("Odd number");
        }

        //checking if a number is positive,negative or zero
        if(num<0){
            System.out.println("Negative number");
        }else if(num>0){
            System.out.println("Positive number");
        }else{
            System.out.println("Zero");
        }
        //checking if which number is largest amoung 3
        System.out.println("Enter number 1");
        int x=sc.nextInt();
        System.out.println("Enter number 2");
        int y=sc.nextInt();
        System.out.println("Enter number 3");
        int z=sc.nextInt();
        if(x>=y && x>=z){
            System.out.println("x is the largest");
        }else if(y>=x && y>=z){
            System.out.println("y is the largest");
        }else{
            System.out.println("z is the largest");
        }



    }
}
