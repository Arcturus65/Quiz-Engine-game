import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class ScoreSaver {
    public static void scoreSaver(String name, int score, int nrOfQuestions, long time) throws IOException {
       BufferedWriter writer = new BufferedWriter(new FileWriter("src/results.txt", true));
       writer.write(name + " had a score of " + score + " answered a number of " +  nrOfQuestions + " questions " + "and completed the quiz in " + time + " seconds.");
       writer.newLine();
       writer.close();
    }
}
