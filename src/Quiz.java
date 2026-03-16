
import java.util.ArrayList;
import java.util.Scanner;

public class Quiz {
    private ArrayList<Question> questions;
    private int score;
    private Scanner scan = new Scanner(System.in);

    public Quiz(ArrayList<Question> questions) {
        this.questions = questions;
        this.score = 0;
    }

    public int getScore() {
        return score;
    }

    public int getQuestions() {
        return questions.size();
    }

    public void showQuestion(Question question) {
        System.out.println(question.getQuestion());
        for (int i = 0; i < question.getOptions().size(); i++) {
            System.out.println((i + 1) + ". " + question.getOptions().get(i));
        }
    }

    public void checkAnswer(Question question) {
        while (true) {
            int userChoice = - 1;
            try {
                userChoice = scan.nextInt();
                if (userChoice < 1 || userChoice > question.getOptions().size()) {
                    System.out.println("Please type a number between 1 and " + (question.getOptions().size()));
                    scan.nextLine();
                } else {
                    if (question.getOptions().get(userChoice - 1).equals(question.getAnswer())) {
                        score++;
                        System.out.println("Correct answer. You score is " + score);
                    } else {
                        System.out.println("Incorrect answer. You score is " + score);
                        System.out.println("The correct answer is: " + question.getAnswer());
                    }
                }
                break;
            } catch (Exception e) {
                System.out.println("Number expected");
                scan.nextLine();
            }
        }
    }

    public void quizEngine() {
        for (Question question : questions) {
            showQuestion(question);
            checkAnswer(question);
        }
        System.out.println("The score is " + score);
    }
}




