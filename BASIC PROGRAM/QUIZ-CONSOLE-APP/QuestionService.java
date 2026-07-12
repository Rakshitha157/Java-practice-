import java.util.Scanner;

public class QuestionService {

    Question[] questions = new Question[5];
    String selection[] = new String[5];

    //create a constructor
    public QuestionService() 
    {
        questions[0] = new Question("Delhi", 0, "Mumbai", "Chennai", "Kolkata", "Delhi", "What is the capital of India?");
        questions[1] = new Question("Peacock", 1, "Eagle", "Sparrow", "Peacock", "Owl", "What is the national bird of India?");
        questions[2] = new Question("Tiger", 2, "Lion", "Tiger", "Bear", "Wolf", "What is the national animal of India?");
        questions[3] = new Question("Lotus", 3, "Rose", "Lily", "Jasmine", "Lotus", "What is the national flower of India?");
        questions[4] = new Question("Mango", 4, "Apple", "Mango", "Grape", "Banana", "What is the national fruit of India?");
    }

    //public void displayQuestions(){
        //--to get one question
        //System.out.println(questions[0].getQuestion());
        //for (Question q : questions) {
            //--System.out.println(q.getQuestion());
            //System.out.println(q);
        //}
    
    public void playQuiz()
    {
        int i=0;
        for(Question q : questions){
            
            System.out.println("Question no: "+q.getId());
            System.out.println(q.getQuestion());
            System.out.println(q.getOp1());
            System.out.println(q.getOp2());
            System.out.println(q.getOp3());
            System.out.println(q.getOp4());
            Scanner sc = new Scanner(System.in);
            System.out.print("Type your answer :  ");
            selection[i] = sc.nextLine();
            
            i++;
        }
        for(String s: selection){
            
            System.out.println(s);
        }

    }
    public void printScore()
    {
        int score = 0;
        for(int i=0;i<questions.length;i++){
            Question que = questions[i];
            String actualAnswer = que.getAnswer();
            String userAnswer = selection[i];

            if(actualAnswer.equals(userAnswer)){
                score++;
            }
            
        }
        System.out.println("Your score is: "+score);
    }
    }
    

