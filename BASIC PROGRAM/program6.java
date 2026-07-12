class Computer{
    public void playMusic()
    {
        System.out.println("The music is playing...");
    }

    public String getMeAPen(){
        return "Here is your pen";
    }
}



public class program6 {
    public static void main(String[] args) {
        Computer obj = new Computer();
        obj.playMusic();
        String pen = obj.getMeAPen(); //as it has return keyword in the above method so we can store the value in the variable and print
        System.out.println(pen);

        //creating an array
        int nums[] = {1,2,3,4,5};
        System.out.println(nums[4]); //printing the fifth element of the array

        int num[] = new int[5];
        System.out.println(num[0]); //default values of the array is zero
        num[1]=10;
        num[2]=20;
        num[3]=30;

        //multi dimensional array
        int multi[][] = new int[2][3];

        for(int i=0;i<2;i++){
            for(int j=0;j<3;j++){
                System.out.print(multi[i][j] + " ");
            }
            System.out.println();
        }
        //creating a muti dimensional array with random numbers
        
        for(int i=0;i<2;i++){
            for(int j=0;j<3;j++){
                multi[i][j] = (int)(Math.random()*100);  
                System.out.print(multi[i][j] + " ");
            }
            System.out.println();
        }
        
    }
    
}
