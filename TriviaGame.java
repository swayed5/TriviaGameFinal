import java.awt.*;
import java.util.LinkedList;
import javax.swing.*;

public class TriviaGame
{
    private JFrame frame;

    private JLabel scoreLabel;
    private JLabel correctLabel;
    private JLabel questionLabel;

    private JTextField answerField;

    private JButton submitButton;

    // Uses LinkedList
    private LinkedList<Question> questions =
            new LinkedList<>();

    private Question currentQuestion;

    private int score = 0;
    private int highScore;

    private ScoreFile scoreFile =
            new ScoreFile();

    public TriviaGame()
    {
        frame = new JFrame("Trivia Game");

        frame.setSize(750, 300);

        frame.setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE);

        // Uses BorderLayout
        frame.setLayout(new BorderLayout());

        // JLabel
        scoreLabel = new JLabel();

        correctLabel =
                new JLabel("Correct!");

        correctLabel.setVisible(false);

        JPanel topPanel = new JPanel();

        topPanel.add(scoreLabel);
        topPanel.add(correctLabel);

        frame.add(
                topPanel,
                BorderLayout.NORTH);

        questionLabel =
                new JLabel(
                        "Question will appear here.",
                        SwingConstants.CENTER);

        frame.add(
                questionLabel,
                BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel();

        // JTextField
        answerField =
                new JTextField(10);

        // JButton
        submitButton =
                new JButton("Submit Answer");

        bottomPanel.add(answerField);
        bottomPanel.add(submitButton);

        frame.add(
                bottomPanel,
                BorderLayout.SOUTH);

        submitButton.addActionListener(
                e -> checkAnswer());

        highScore =
                scoreFile.readHighScore();

        addQuestions();

        updateScore();

        nextQuestion();

        frame.setVisible(true);
    }

    private void addQuestions()
{
    questions.add(
            new MultipleChoiceQuestion(
                    "Which animal can sleep standing up?",
                    "B",
                    "Dog",
                    "Horse",
                    "Cat",
                    "Rabbit"));

    questions.add(
            new MultipleChoiceQuestion(
                    "Which food is technically a berry?",
                    "C",
                    "Strawberry",
                    "Raspberry",
                    "Banana",
                    "Cherry"));

    questions.add(
            new TrueFalseQuestion(
                    "Octopuses have three hearts.",
                    "true",
                    2));

    questions.add(
            new MultipleChoiceQuestion(
                    "Which planet has the most moons?",
                    "D",
                    "Earth",
                    "Mars",
                    "Jupiter",
                    "Saturn"));

    questions.add(
            new TrueFalseQuestion(
                    "A group of flamingos is called a flamboyance.",
                    "true",
                    2));
}

    private void nextQuestion()
    {
        if (questions.isEmpty())
        {
            endGame();
            return;
        }

        currentQuestion =
                questions.removeFirst();

        questionLabel.setText(
                currentQuestion.getDisplayText());

        answerField.setText("");
    }

    private void checkAnswer()
    {
        String answer =
                answerField.getText();

        try
        {
            if (currentQuestion.checkAnswer(answer))
            {
                score +=
                        currentQuestion.getPoints();

                showCorrectAnimation();
            }
            else
            {
                JOptionPane.showMessageDialog(
                        frame,
                        "Incorrect.");
            }

            updateScore();

            nextQuestion();
        }

        // Custom exception caught here
        catch (InvalidAnswerException e)
        {
            JOptionPane.showMessageDialog(
                    frame,
                    e.getMessage());
        }
    }

    private void updateScore()
    {
        scoreLabel.setText(
                "Score: " + score
                + "     High Score: "
                + highScore);
    }

    // Simple animation
    private void showCorrectAnimation()
    {
        correctLabel.setVisible(true);

        Timer timer =
                new Timer(
                        600,
                        e ->
                        {
                            correctLabel.setVisible(false);
                        });

        timer.setRepeats(false);

        timer.start();
    }

    private void endGame()
    {
        if (score > highScore)
        {
            highScore = score;

            scoreFile.saveHighScore(
                    highScore);
        }

        updateScore();

        JOptionPane.showMessageDialog(
                frame,
                "Game Over!\nYour score: "
                + score);

        questionLabel.setText(
                "Game Over");

        answerField.setEnabled(false);
        submitButton.setEnabled(false);
    }

    public static void main(String[] args)
    {
        new TriviaGame();
    }
}