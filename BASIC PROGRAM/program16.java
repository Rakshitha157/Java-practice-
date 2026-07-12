abstract class Computer{
    public abstract void code();
    }

class Desktop extends Computer{
    public void code(){
        System.out.println("code,compile,run..Faster");
    }
}

class Laptop extends Computer{
    public void code(){
        System.out.println("code,compile,run..");
    }
}
class Developer {
    public void devApp(Computer lap){
        lap.code();
    }
}



public class program16 {
    public static void main(String[] args){

        Computer desk = new Desktop();
        Computer lap = new Laptop();
        
        Developer rakshi = new Developer();
        rakshi.devApp(desk);

    }
    
}
