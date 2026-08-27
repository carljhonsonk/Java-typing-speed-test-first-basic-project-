import java.util.Scanner;

public class Word {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String original = "The quick brown fox jumps over the lazy dog helping ambulance charger";

        System.out.println("===== Java Typing Speed Test =====");
        System.out.println("Type the following text:");
        System.out.println(original);
        System.out.println();

        
        long startTime = System.currentTimeMillis();

        
        String user = input.nextLine();

        long endTime = System.currentTimeMillis();

        
        long timeTaken = endTime - startTime;
        double seconds = timeTaken / 1000.0;
        double minutes = seconds / 60.0;
        int minLength = Math.min(original.length(), user.length());

        int correct = 0;
        int mistakes = 0;

        for (int i = 0; i < minLength; i++) {

            if (original.charAt(i) == user.charAt(i)) {
                correct++;
            } else {
                mistakes++;
            }

        }
        mistakes += Math.abs(original.length() - user.length());
        double accuracy = ((double) correct / original.length()) * 100;
        double wordsTyped = correct / 5.0;
        double wpm = (minutes > 0) ? wordsTyped / minutes : 0;
        System.out.println();
        System.out.println("========== RESULT ==========");
        System.out.printf("Time Taken : %.2f seconds%n", seconds);
        System.out.println("Correct    : " + correct);
        System.out.println("Mistakes   : " + mistakes);
        System.out.printf("Accuracy   : %.2f%%%n", accuracy);
        System.out.printf("WPM        : %.2f%n", wpm);
        System.out.println("============================");

        input.close();
    }
}
