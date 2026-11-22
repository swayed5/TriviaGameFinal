import java.io.*;

public class ScoreFile
{
    // Reads high score from file
    public int readHighScore()
    {
        int score = 0;

        try
        {
            BufferedReader reader =
                    new BufferedReader(
                            new FileReader("highscore.txt"));

            score = Integer.parseInt(
                    reader.readLine());

            reader.close();
        }
        catch (Exception e)
        {
            score = 0;
        }

        return score;
    }

    // Writes high score to file
    public void saveHighScore(int score)
    {
        try
        {
            PrintWriter writer =
                    new PrintWriter(
                            new FileWriter("highscore.txt"));

            writer.println(score);

            writer.close();
        }
        catch (IOException e)
        {
            System.out.println(
                    "Could not save high score.");
        }
    }
}