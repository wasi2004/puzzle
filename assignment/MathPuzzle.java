import java.io.*;
import java.util.*;

public class MathPuzzle {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        try {
            System.out.print("Enter your name: ");
            String name = input.nextLine();

            System.out.print("Enter difficulty level (easy / medium / hard): ");
            String level = input.nextLine().toLowerCase();

            System.out.println("\n--- Math Puzzle Started ---\n");

            File file = new File("questions.txt");
            Scanner fileReader = new Scanner(file);

            int score = 0;

            while (fileReader.hasNextLine()) {
                String question = fileReader.nextLine().trim();

                if (question.isEmpty()) continue;

                System.out.print(question + " = ");

                String[] parts = question.split(" ");

                int num1 = Integer.parseInt(parts[0]);
                String operator = parts[1];
                int num2 = Integer.parseInt(parts[2]);

                int correctAnswer = 0;

                switch (operator) {
                    case "+":
                        correctAnswer = num1 + num2;
                        break;
                    case "-":
                        correctAnswer = num1 - num2;
                        break;
                    case "*":
                        correctAnswer = num1 * num2;
                        break;
                    case "/":
                        if (num2 != 0) {
                            correctAnswer = num1 / num2;
                        }
                        break;
                }

                // Get user answer
                int userAnswer = input.nextInt();

                // Check answer
                if (userAnswer == correctAnswer) {
                    System.out.println("Correct!\n");
                    score++;
                } else {
                    System.out.println("Wrong! Correct Answer = " + correctAnswer + "\n");
                }
            }

            fileReader.close();
            FileWriter writer = new FileWriter("scores.txt", true);
            writer.write(name + " | Difficulty: " + level + " | Score: " + score + "\n");
            writer.close();

            System.out.println("Game Over!");
            System.out.println("Your Score: " + score);
            System.out.println("Score saved to scores.txt");

        } catch (Exception e) {
            System.out.println("An error occurred!");
            System.out.println(e.getMessage());
        }
    }
}
