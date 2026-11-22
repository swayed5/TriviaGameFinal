// Parent class
public abstract class Question implements Answerable
{
    protected String question;
    protected String correctAnswer;
    protected int points;

    public Question(String question, String correctAnswer)
    {
        this.question = question;
        this.correctAnswer = correctAnswer;
        this.points = 1;
    }

    // Overloaded constructor
    public Question(
            String question,
            String correctAnswer,
            int points)
    {
        this.question = question;
        this.correctAnswer = correctAnswer;
        this.points = points;
    }

    public int getPoints()
    {
        return points;
    }

    public abstract String getDisplayText();

    public abstract boolean checkAnswer(String answer)
            throws InvalidAnswerException;
}