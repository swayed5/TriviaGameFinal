// Interface used by two classes
public interface Answerable
{
    boolean checkAnswer(String answer)
            throws InvalidAnswerException;
}