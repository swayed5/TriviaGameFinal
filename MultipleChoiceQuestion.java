// Child class
public class MultipleChoiceQuestion
        extends Question
        implements Answerable
{
    private String choiceA;
    private String choiceB;
    private String choiceC;
    private String choiceD;

    public MultipleChoiceQuestion(
            String question,
            String correctAnswer,
            String choiceA,
            String choiceB,
            String choiceC,
            String choiceD)
    {
        super(question, correctAnswer);

        this.choiceA = choiceA;
        this.choiceB = choiceB;
        this.choiceC = choiceC;
        this.choiceD = choiceD;
    }

    // Overridden method
    @Override
    public String getDisplayText()
    {
        return question
                + "   A. " + choiceA
                + "   B. " + choiceB
                + "   C. " + choiceC
                + "   D. " + choiceD;
    }

    // Throws custom exception
    @Override
    public boolean checkAnswer(String answer)
            throws InvalidAnswerException
    {
        if (!answer.equalsIgnoreCase("A")
                && !answer.equalsIgnoreCase("B")
                && !answer.equalsIgnoreCase("C")
                && !answer.equalsIgnoreCase("D"))
        {
            throw new InvalidAnswerException(
                    "Please enter A, B, C, or D.");
        }

        return answer.equalsIgnoreCase(correctAnswer);
    }
}