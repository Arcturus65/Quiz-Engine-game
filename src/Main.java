import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        ArrayList<Question> quizQuestions;
        quizQuestions = QuestionLoader.loadQuestions("src/questions.txt");
        Quiz quiz = new Quiz(quizQuestions);
//      Taking player input for name;
        Scanner input = new Scanner(System.in);
        System.out.println("What is your name?");
        String playerName = input.nextLine();
        while (true) {
            if (playerName.matches("[A-Za-z]+")) {
                break;
            } else {
                System.out.println("You need to enter your name!");
                playerName = input.nextLine();
            }
        }
        //Begin counting time
        long startTime = System.currentTimeMillis();
//      Start the quiz.
        quiz.quizEngine();
//      End of quiz.
//      Stop time count.
        long endTime = System.currentTimeMillis();
//      Convert to seconds.
        long elapsedTimeInSeconds = (endTime - startTime) / 1000;
//      Begin file write.
        ScoreSaver saver = new ScoreSaver();
        saver.scoreSaver(playerName, quiz.getScore(), quiz.getQuestions(), elapsedTimeInSeconds);

    }
}


