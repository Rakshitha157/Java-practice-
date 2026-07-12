public class program8 {
    public static void main(String[] args) {
        String s1 = "Rakshi";
        String s2 = "Rakshi";

        String a = new String("Rakshi");
        String b = new String("Rakshi");

        System.out.println(s1==s2); //true because both s1 and s2 are referring to same string literal in the string pool
        System.out.println(s1.equals(s2)); //true because both s1 and s2 have the same content
        
        System.out.println(a==b); //false because a and b are referring to different objects in the heap
        System.out.println(a.equals(b)); //true because a and b have the same content

        //Basically String are immutable but it can be mutable using StringBuffer and StringBuilder classes

        StringBuffer sb = new StringBuffer("Rakshitha");
        System.out.println(sb.capacity());
        System.out.println(sb.append("Jaganth"));

    }
    
}
