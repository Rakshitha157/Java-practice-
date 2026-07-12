import java.util.Scanner;

public class program2 {
    public static void main(String[] args) {
        //print number from 1 to N
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number");
        int num = sc.nextInt();
        for(int i=1;i<=num;i++){
            System.out.println("The numbers are: "+i);
        }
        //Sum of first N natural numbers
        int sum=0;
        for(int j=1;j<=num;j++){
            sum=sum+j;
        }
        System.out.println("The sum of numbers is: "+sum);

        //Factorial of a number
        int fact=1;
        for(int i=1;i<=num;i++){
            fact=fact*i;
        }
        System.out.println("The factorial of numbers is"+fact);
    
        //Fibonacci series
        
        int a=0,b=1;
        for(int i=1;i<=num;i++){
            System.out.println(a + " ");
            int next=a+b;
            a=b;
            b=next;
       
        }  
        //Reverse a number
        System.out.println("Enter a number to reverse");
        int n = sc.nextInt();

        int rev=0;
        while(n!=0){
            int digit = n%10; //extracting the last digit
            rev=rev*10+digit;
            n=n/10; //removing the last digit
        }
        System.out.println("Reversed number: "+rev);

        //Count digits in a number
        System.out.println("Enter a number to count digits");
        int n1 = sc.nextInt();
        int count=0;
        if(n1==0){
            count=1;
        } else{
            while(n1!=0){
                n1=n1/10;
                count++;
            }
        
        }
        System.out.println("Number of digits: "+count);

        //Sum of digits
        int sum1=0;
        System.out.println("Enter a number sum the digits");
        int n2 = sc.nextInt();

        n2=Math.abs(n2); //to handle negative numbers
        while(n2 !=0){
            int digit = n2%10;
            sum1=sum1+digit;
            n2=n2/10;
        }
        System.out.println("Sum of digits: "+sum1);

        //Palindrome number
        System.out.println("Enter a number to check if it is palindrome");
        int n3 = sc.nextInt();

        int rev1=0;
        while(n3!=0){
            int digit = n3%10;
            rev1=rev1*10+digit;
            n3=n3/10;
        }
        if (rev1 == n3){
            System.out.println("The number is a palindrome");
        } else {
            System.out.println("The number is not a palindrome");
        }
        //Armstrong number
        
        System.out.println("Enter a number: ");
        int num3=sc.nextInt();
        int original = num;
        int temp = num3;
        int digit=0;
        int sum2=0;

        //count the digits
        while(temp!=0){
            temp=temp/10;
            digit++;
        }
        
        temp=num3;
        //armstrong
        while(temp!=0){
            int rem = temp%10;
            sum2+= Math.pow(rem,digit);
            temp=temp/10;
        }
        if(sum2==original){
            System.out.println("The number is an Armstrong number");
        } else {
            System.out.println("The number is not an Armstrong number");
        }
        //prime number
        System.out.println("To find a number is prime or not");
        int start=sc.nextInt();
        int end = sc.nextInt();

        for(int nm=start;nm<=end;nm++){
            if(nm<=1) continue;

            boolean prime = true;
            for(int i=2;i*i<=nm;i++){
                if(nm % i ==0){
                    prime = false;
                    break;
                }
            }
            if (prime){
                System.out.println("It is a prime number"+nm);
            }else{
                System.out.println("It is not a prime number");
            }
        }

        

        


        sc.close();    
    }
    
}
