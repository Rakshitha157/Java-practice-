public class Demo {
    public static void main(String[] args) {
        Calc c = new Calc();  //inhertitance concept
        int sum = c.add(3,4);
        int diff = c.sub(7,8);

        System.out.println("Sum: " + sum);
        System.out.println("Difference: " + diff);
    }
    
}
