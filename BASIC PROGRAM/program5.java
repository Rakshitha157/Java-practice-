public class program5 {
    public static void main(String[] args) {
        //if else statement
        int a = 10;
        int b = 20;

        if(a<b)
            System.out.println("a is less than b");
        else 
            System.out.println("a is greater than or equal to b");

        //ternary perator
        int n = 10;

        String result = n%2==0 ? "Even":"Odd";
        System.out.println(result);

        //nested loop using while loop
        int i =1;
        while(i<=3){
            System.out.println("Outer loop: "+i);
            int j = 1;
            while(j<=2){
                System.out.println("Inner loop: "+j);
                j++;
            }
            i++;
        }

        //do while loop
        int k = 6;
        do {
            System.out.println("Hey..."+k); 
            
        }while(k<=5);

        //for loop in different ways
        int l=1;
        for(;l<=5;){
            System.out.println("Hey hi..."+l);
            l++;
        }
        
    }

    
}
