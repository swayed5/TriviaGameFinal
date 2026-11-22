// Child class
public class TrueFalseQuestion
        extends Question
        implements Answerable
{
    public TrueFalseQuestion(
            String question,
            String correctAnswer,
            int points)
    {
        super(question, correctAnswer, points);
    }

    // Overridden method
    @Override
    public String getDisplayText()
    {
        return question + "   Enter true or false.";
    }

    @Override
    public boolean checkAnswer(String answer)
            throws InvalidAnswerException
    {
        if (!answer.equalsIgnoreCase("true")
                && !answer.equalsIgnoreCase("false"))
        {
            throw new InvalidAnswerException(
                    "Please enter true or false.");
        }

        return answer.equalsIgnoreCase(correctAnswer);
    }
}