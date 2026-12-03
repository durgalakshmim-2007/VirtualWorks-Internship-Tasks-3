
import java.util.Scanner;

public class QuizGame {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] questions = {
            "1. Which language is used for Android development?",
            "2. Which company developed Java?",
            "3. Which keyword is used to create a class in Java?",
            "4. Which method is the entry point of Java?",
            "5. Which symbol is used to end a Java statement?"
        };

        String[][] options = {
            {"1. Python", "2. Java", "3. HTML", "4. CSS"},
            {"1. Microsoft", "2. Google", "3. Sun Microsystems", "4. Apple"},
            {"1. create", "2. class", "3. define", "4. object"},
            {"1. start()", "2. run()", "3. main()", "4. execute()"},
            {"1. .", "2. :", "3. ;", "4. ,"}
        };

        int[] answers = {2, 3, 2, 3, 3};

        int score = 0;

        System.out.println("==================================");
        System.out.println("          JAVA QUIZ GAME");
        System.out.println("==================================");
        System.out.println("Answer the following questions!");
        
        for (int i = 0; i < questions.length; i++) {

            System.out.println("\n" + questions[i]);

            for (int j = 0; j < 4; j++) {
                System.out.println(options[i][j]);
            }

            System.out.print("Enter your answer (1-4): ");
            int choice = sc.nextInt();

            while (choice < 1 || choice > 4) {
                System.out.print("Invalid input! Enter 1-4: ");
                choice = sc.nextInt();
            }

            if (choice == answers[i]) {
                System.out.println("Correct Answer!");
                score++;
            } else {
                System.out.println("Wrong Answer!");
            }

            System.out.println("Current Score: " + score);
        }

        System.out.println("\n==================================");
        System.out.println("          QUIZ RESULT");
        System.out.println("==================================");
        System.out.println("Total Questions : " + questions.length);
        System.out.println("Correct Answers : " + score);
        System.out.println("Wrong Answers   : " + (questions.length - score));
        System.out.println("Final Score     : " + score + "/" + questions.length);

        double percentage = (score * 100.0) / questions.length;

        System.out.printf("Percentage      : %.2f%%\n", percentage);

        System.out.println("==================================");

        if (score >= 4) {
            System.out.println("Excellent Performance!");
        } else if (score >= 3) {
            System.out.println("Good Job!");
        } else {
            System.out.println("Keep Practicing!");
        }

        System.out.println("Thank you for playing!");

        sc.close();
    }
}
