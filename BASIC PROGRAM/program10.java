//Understanding about constructors
class Human{
    //private String name= "rakshitha";
    //private int age = 11;

    private String name;
    private int age;

//CONSTUCTOR
public Human()  //default constructor
{
    name = "rakshitha";
    age=21;

}
public Human(String name,int age) //parameterized constructor
{
    this.name = name;
    this.age = age;
}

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

public class program10 {
    public static void main(String[] args) {
        Human h = new Human();
        Human h2 = new Human("Rakshuuu", 21);
        
        System.out.println(h.getName() + " : " + h.getAge());
        System.out.println(h2.getName() + " : " + h2.getAge());
    }
    
}
