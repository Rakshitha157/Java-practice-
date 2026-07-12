//abstract keyword

abstract class Car{
    //Integer a = new Integer(5);
    abstract void drive();
    abstract void fly();

    public void playmusic(){
        System.out.println("playing music");
    }
}
abstract class WagonR extends Car{
    public void drive(){
        System.out.println("WagonR is driving");
    }
}
class updatedWagonR extends WagonR{
    public void fly(){
        System.out.println("WagonR is flying");
    }
}

public class program14 {
    public static void main(String[] args) {
        Car obj = new updatedWagonR();
        obj.drive();
        obj.playmusic();
        obj.fly();
    }
    
}
