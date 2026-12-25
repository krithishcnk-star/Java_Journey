
abstract class Question {
    String questionText;
    final int maximumMarks;

    Question(String questionText, int maximumMarks) {
        this.questionText = questionText;
        this.maximumMarks = maximumMarks;
    }

    void displayQuestion() {
        System.out.println("Question: " + questionText);
        System.out.println("Maximum Marks: " + maximumMarks);
    }

    abstract void evaluateAnswer(String answer);
}

class MCQ extends Question {
    String correctAnswer;

    MCQ(String questionText, int maximumMarks, String correctAnswer) {
        super(questionText, maximumMarks);
        this.correctAnswer = correctAnswer;
    }

    @Override
    void evaluateAnswer(String answer) {
        if (answer.equalsIgnoreCase(correctAnswer)) {
            System.out.println("Correct Answer!");
            System.out.println("Marks Awarded: " + maximumMarks);
        } else {
            System.out.println("Wrong Answer!");
            System.out.println("Marks Awarded: 0");
        }
    }
}

class DescriptiveQuestion extends Question {

    DescriptiveQuestion(String questionText, int maximumMarks) {
        super(questionText, maximumMarks);
    }

    @Override
    void evaluateAnswer(String answer) {
        if (answer.length() >= 20) {
            System.out.println("Answer Accepted!");
            System.out.println("Marks Awarded: " + maximumMarks);
        } else {
            System.out.println("Answer is too short!");
            System.out.println("Marks Awarded: 0");
        }
    }
}

public class Examination3 {
    public static void main(String[] args) {

        MCQ m1 = new MCQ(
            "What is 10 + 10?", 2, "20"
        );

        System.out.println("MCQ Details");
        m1.displayQuestion();
        m1.evaluateAnswer("20");

        System.out.println();

        DescriptiveQuestion d1 =
            new DescriptiveQuestion(
                "Explain inheritance in Java.", 10
            );

        System.out.println("Descriptive Question Details");
        d1.displayQuestion();
        d1.evaluateAnswer(
            "Inheritance allows one class to acquire the properties and methods of another class."
        );
    }
}
