//switch cases goes well with enums
enum Status{
    Running, Failed, Success, Pending;
}
public class program19 {
    public static void main(String[] args) {
        Status s = Status.Success;

        if(s == Status.Running){
            System.out.println("All good");
        }
        else if(s == Status.Failed){
            System.out.println("Try again");
        }
        else if(s == Status.Success){
            System.out.println("Congratulations");
        }
        else{
            System.out.println("Invalid status");
        }

        switch(s){
            case Running:
                System.out.println("All good");
                break;
            case Failed:
                System.out.println("Try again");
                break;
            case Success:
                System.out.println("Congratulations");
                break;
            default:
                System.out.println("Invalid status");
                break;
        }
        
    }
    
}
