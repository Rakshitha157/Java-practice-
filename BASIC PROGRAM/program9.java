//Encapsulation
class Human{
    //private String name= "rakshitha";
    //private int age = 11;

    private String name;
    private int age;
//getter methods
public String getName(){ //we use getter methods to access the private variables that is declared outside the classeg: private int age=10;)
    return name;
}

public int getAge(){
    return age;
}
//setter methods
public void setAge(int a){ //we use setter methods to set the value of the private variables that is declared outside the class(eg: private int age;)
    age = a;
}
public void setName(String n){
    name = n;
}
}

public class program9 {
    public static void main(String[] args) {
        Human h = new Human();
        //h.age=20;  we cant access the private variables outside the class but we do it with getter and setter methods
        //h.name="rakshi";
        h.setAge(21);
        h.setName("Rakshuuu");
        System.out.println(h.getName() + " : " + h.getAge());
    }
    
}
