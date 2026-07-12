interface Computer{
    public abstract void code(); //in interface every method is abstract by default.
    }

class Desktop implements Computer{ //class always implements interface
    public void code(){
        System.out.println("code,compile,run..Faster");
    }
}

class Laptop implements Computer{
    public void code(){
        System.out.println("code,compile,run..");
    }
}
class Developer {
    public void devApp(Computer lap){
        lap.code();
    }
}



public class program17 {
    public static void main(String[] args){

        Computer desk = new Desktop();
        Computer lap = new Laptop();
        
        Developer rakshi = new Developer();
        rakshi.devApp(desk);

    }
    
}
