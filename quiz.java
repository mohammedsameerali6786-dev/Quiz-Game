import java.util.Scanner;
import java.util.*;
public class QuizGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] questions = {
            "1. What is the capital of France?",
            "2. Who wrote 'Romeo and Juliet'?",
            "3. What is 5 * 6?",
            "4. Which language is used for Android development?",
            "5. Who is the CEO of Tesla?"
        };

        String[][] options = {
            {"A. London", "B. Paris", "C. Berlin", "D. Rome"},
            {"A. Shakespeare", "B. Charles Dickens", "C. Mark Twain", "D. J.K. Rowling"},
            {"A. 30", "B. 25", "C. 20", "D. 35"},
            {"A. Python", "B. Java", "C. Swift", "D. C++"},
            {"A. Jeff Bezos", "B. Elon Musk", "C. Sundar Pichai", "D. Bill Gates"}
        };

        char[] answers = {'B', 'A', 'A', 'B', 'B'};

        int score = 0;

        System.out.println("🎮 Welcome to the Quiz Game!");
        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        for (int i = 0; i < questions.length; i++) {
            System.out.println("\n" + questions[i]);
            for (String option : options[i]) {
                System.out.println(option);
            }
            System.out.print("Your answer (A/B/C/D): ");
            char answer = sc.next().toUpperCase().charAt(0);

            if (answer == answers[i]) {
                System.out.println("Correct!");
                score++;
            } else {
                System.out.println("Wrong! The correct answer is: " + answers[i]);
            }
        }

        System.out.println("\n"+name + ", your final score is: " + score + "/" + questions.length);

        sc.close();
    }
}