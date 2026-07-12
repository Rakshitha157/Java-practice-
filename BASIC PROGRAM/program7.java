class student{
    int rollno;
    String name;
    int marks;
}
public class program7 {
    public static void main(String[] args) {
        //creating an array object
        int num[] = new int[5];
        num[0]=10;
        num[1]=20;
        num[2]=30;
        

        for(int i=1;i<num.length;i++){
            System.out.println(num[i]);
        }

        //creating array of students
        student s1 = new student();  //creating an object of student class
        s1.rollno = 1;
        s1.name="Rakshitha";
        s1.marks=100;

        student s2 = new student();
        s2.rollno = 2;
        s2.name="Priya";
        s2.marks=90;

        student s3 = new student();
        s3.rollno = 3;
        s3.name="Sneha";
        s3.marks=80;
        //System.out.println(s3);

        student[] students = new student[3];  //creating an array of student references
        students[0] = s1;
        students[1] = s2;
        students[2] = s3;

        for(int i=0;i<students.length;i++){
            System.out.println(students[i].rollno + " : " + students[i].name + " : " + students[i].marks);
        }

        //using enhanced for loop for pritning the output(student details)
        for(student stud: students){
            System.out.println(stud.rollno + " :"  + stud.name);
        }

    }
    
}
