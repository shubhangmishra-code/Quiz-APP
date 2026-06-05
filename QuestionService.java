import java.util.Scanner;
public class QuestionService {
    Question[] questions=new Question[5];
    String[] Selection=new String[5];
     
    public QuestionService(){
        questions[0]=new Question(1 , " In 1995 which language was released?", "C++", "Java", "Python", "C#", "Java");
        questions[1]=new Question(2 , "Which company developed Java?", "Microsoft", "Google", "Sun Microsystems", "Apple", "Sun Microsystems");
        questions[2]=new Question(3 , "Which of the following is not a Java feature?", "Object-oriented", "Use of pointers", "Portable", "Dynamic and Extensible", "Use of pointers");
        questions[3]=new Question(4 , "Which of these cannot be used for a Java program?", "JVM", "JRE", "JDK", "JAR", "JAR");
        questions[4]=new Question(5 , "What is the default value of a boolean variable in Java?", "true", "false", "null", "undefined", "false");

    }

    public void playquiz(){
        Scanner sc = new Scanner(System.in);
        int i=0;
        for(Question q: questions){
            System.out.println("Question " + q.getId());
            System.out.println(q.getQuestion());
            System.out.println("1. " + q.getOpt1());
            System.out.println("2. " + q.getOpt2());
            System.out.println("3. " + q.getOpt3());
            System.out.println("4. " + q.getOpt4());
            System.out.print("Enter option number (1-4) or answer text: ");
            String input = sc.hasNextLine() ? sc.nextLine() : "";
            String selected;
            if(input != null && input.trim().matches("[1-4]")){
                switch(input.trim()){
                    case "1": selected = q.getOpt1(); break;
                    case "2": selected = q.getOpt2(); break;
                    case "3": selected = q.getOpt3(); break;
                    default: selected = q.getOpt4(); break;
                }
            } else {
                selected = (input == null) ? "" : input.trim();
            }
            Selection[i] = selected;
            i++;
        }
        for(String s: Selection){
            System.out.println(s);
        }
    }
    public void printscore(){
        int score=0;
        for(int i=0; i<questions.length; i++){
            Question que=questions[i];
            String answer=que.getAnswer();
            String userAnswer=Selection[i];
        if(answer.equals(userAnswer))   {
            score++;
        }        
     }
        System.out.println("Your score is: " + score);
    }
}
