import java.io.BufferedReader;
import java.io.IOException;
import java.io.FileReader;
import java.util.ArrayList;

public class QuestionLoader {

    public static ArrayList<Question> loadQuestions(String questionsFile) throws IOException {
        ArrayList<Question> questions = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new FileReader(questionsFile));
        String line;
        String question = null;
        ArrayList<String> options = new ArrayList<>();
        String correctAnswer = null;
        while ((line = reader.readLine()) != null) {
            if (line.isEmpty()) {
                Question question1 = new Question(question, options, correctAnswer);
                questions.add(question1);
                correctAnswer = null;
                question = null;
                options = new ArrayList<>();
            } else if (Character.isDigit(line.charAt(0))) {
                question = line.substring(line.indexOf(" ") + 1);
            } else if (Character.isLetter(line.charAt(0))) {
                if (line.endsWith("*")) {
                    String option = line.substring(line.indexOf(" ") + 1, line.length() - 1);
                    options.add(option);
                    correctAnswer = option;
                } else {
                    options.add(line.substring(line.indexOf(" ") + 1, line.length()));
                }
            }

        }
        reader.close();
        if (question != null) {
            Question question2 = new Question(question, options, correctAnswer);
            questions.add(question2);
        }
        return questions;
    }
}
