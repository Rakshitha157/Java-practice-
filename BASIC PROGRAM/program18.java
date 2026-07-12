//Enum part1
enum Status{
    Running, Failed, Success, Pending;
}

public class program18 {
    public static void main(String[] args) {
        //Status s = Status.Running;
        //System.out.println(s);
        //System.out.println(s.ordinal());

        Status[] ss = Status.values();

        for(Status s : ss){ 
            System.out.println(s + " : " + s.ordinal());
        }
        
    }
    
}
