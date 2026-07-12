class A extends Thread{
    public void run(){
        for(int i=1;i<=50;i++){
            System.out.println("In run...");
        }
    }
}
class B extends Thread{
    public void run(){
        for(int i=1;i<=50;i++){
            System.out.println("hello...");
            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
        }
    }
}



public class program5 {
    public static void main(String[] args){
        A obj1 = new A();
        B obj2 = new B();

        obj1.start();
        obj2.start();

        System.out.println(obj1.getPriority());
        System.out.println(obj2.getPriority());
        obj2.setPriority(Thread.MAX_PRIORITY);
        
    }
    
}
