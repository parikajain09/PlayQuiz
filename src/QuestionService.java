import java.sql.SQLOutput;
import java.util.Scanner;

public class QuestionService {
    Question[] questions = new Question[5];
    String[] selection = new String[5];
    public QuestionService(){
        questions[0] = new Question(1, "Who invented Java?", "Guido van Rossum", "James Gosling", "Dennis Ritchie", "Bjarne Stroustrup", "James Gosling");
        questions[1] = new Question(2, "In which year Java was developed?", "1987", "1995", "2004", "2023", "1995");
        questions[2] = new Question(3, "Which keyword is used to inherit a class in Java", "implement", "extends", "inherits", "super", "extends");
        questions[3] = new Question(4, "Which method is the entry point of a Java program?", "start()", "run()", "main()", "init()", "main()");
        questions[4] = new Question(5, "Which keyword is used to prevent inheritance?", "static", "const", "private", "final", "final");
    }
    public void playQuiz(){
        int i = 0;
        for(Question q : questions) {
            System.out.println("Quesion no. :" +q.getId());
            System.out.println(q.getQuestion());
            System.out.println(q.getOpt1());
            System.out.println(q.getOpt2());
            System.out.println(q.getOpt3());
            System.out.println(q.getOpt4());
            Scanner sc = new Scanner(System.in);
            selection[i] = sc.nextLine();
            i++;


        }
        for(String s : selection ){
            System.out.println(s);
        }
    }

    public void displayScore(){
        int score = 0;

        for(int i  = 0; i < questions.length; i++){
            Question que = questions[i];
            String actualAns = que.getAnswer();
            String userAns = selection[i];

            if(actualAns.equals(userAns)){
                score++;
            }

        }
        System.out.println("Your total score is: " + score);
    }
}
