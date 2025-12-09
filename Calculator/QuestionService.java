package Calculator;

// import java.util.Scanner;

public class QuestionService {
    Question[] questions = new Question[5];
    String[] selectedAnswers = new String[5];

    public QuestionService() {
        questions[0] = new Question(1, "What is the capital of France?", "Berlin", "London", "Paris", "Madrid",
                "Paris");
        questions[1] = new Question(2, "What is 2 + 2?", "3", "4", "5", "6", "4");
        questions[2] = new Question(3, "What is the largest planet?", "Earth", "Mars", "Jupiter", "Saturn", "Jupiter");
        questions[3] = new Question(4, "Who wrote 'Hamlet'?", "Charles Dickens", "William Shakespeare", "Mark Twain",
                "Jane Austen", "William Shakespeare");
        questions[4] = new Question(5, "What is the boiling point of water?", "90°C", "100°C", "110°C", "120°C",
                "100°C");
    }

    public void displayQuestions() {
        System.out.println("Displaying questions...");
        for (Question q : questions) {
            System.out.println("Question no: " + q.getId());
            System.out.println(q.getQuestion());
            System.out.println("1. " + q.getOpt1());
            System.out.println("2. " + q.getOpt2());
            System.out.println("3. " + q.getOpt3());
            System.out.println("4. " + q.getOpt4());
            // Scanner scanner = new Scanner(System.in);
            // selectedAnswers[q.getId() - 1] = scanner.nextLine();
            // scanner.close();
        }
        for (String answer : selectedAnswers) {
            System.out.println("Selected Answer: " + answer);
        }
    }

    public void evaluateAnswers() {
        int score = 0;
        for (int i = 0; i < questions.length; i++) {
            if (questions[i].getAnswer().equals(selectedAnswers[i])) {
                score++;
            }
        }
        System.out.println("Your total score is: " + score + " out of " + questions.length);
    }
}
