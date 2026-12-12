import java.util.Scanner;

public class StarTypingSpeed {
    private static final String[] SAMPLE_PROMPTS = {
        "Java compiles source code into bytecode that runs across platforms.",
        "Practice every day to build speed and accuracy without looking down.",
        "Clean code is easier to read, test, and maintain over time."
    };

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("**************************************************");
        System.out.println("*          STAR TYPING SPEED TEST (JAVA)         *");
        System.out.println("**************************************************");
        System.out.println("Choose a prompt (1-" + SAMPLE_PROMPTS.length + ") or press Enter for random:");

        for (int i = 0; i < SAMPLE_PROMPTS.length; i++) {
            System.out.println("  [" + (i + 1) + "] " + SAMPLE_PROMPTS[i]);
        }

        System.out.print("\nSelection: ");
        String choice = scanner.nextLine().trim();
        String target = pickPrompt(choice);

        System.out.println("\nType this exact line and press ENTER when ready:");
        System.out.println("*------------------------------------------------*");
        System.out.println(target);
        System.out.println("*------------------------------------------------*");
        System.out.print("Press ENTER to start the timer...");
        scanner.nextLine();

        System.out.println("GO! (* typing *):");
        long startTime = System.nanoTime();
        String typed = scanner.nextLine();
        long endTime = System.nanoTime();

        double elapsedSeconds = Math.max(0.1, (endTime - startTime) / 1_000_000_000.0);
        double minutes = elapsedSeconds / 60.0;

        int correctChars = countMatchingChars(target, typed);
        double accuracy = target.isEmpty() ? 0.0 : (correctChars * 100.0) / target.length();

        // Standard WPM divides total typed characters by 5 (average word length)
        double grossWpm = (typed.length() / 5.0) / minutes;
        double netWpm = (correctChars / 5.0) / minutes;

        int stars = calculateStars(netWpm, accuracy);
        String starBar = "*".repeat(stars) + "-".repeat(5 - stars);

        System.out.println("\n**************************************************");
        System.out.println("*                     RESULTS                    *");
        System.out.println("**************************************************");
        System.out.printf("  Star Rating : [%s] (%d/5 stars)%n", starBar, stars);
        System.out.printf("  Time Taken  : %.2f seconds%n", elapsedSeconds);
        System.out.printf("  Net WPM     : %.1f WPM (Gross: %.1f WPM)%n", netWpm, grossWpm);
        System.out.printf("  Accuracy    : %.1f%% (%d/%d chars)%n",
                accuracy, correctChars, target.length());
        System.out.println("**************************************************");

        scanner.close();
    }

    private static String pickPrompt(String choice) {
        if (choice.matches("[1-" + SAMPLE_PROMPTS.length + "]")) {
            int idx = Integer.parseInt(choice) - 1;
            return SAMPLE_PROMPTS[idx];
        }
        int randomIdx = (int) (Math.random() * SAMPLE_PROMPTS.length);
        return SAMPLE_PROMPTS[randomIdx];
    }

    private static int countMatchingChars(String target, String typed) {
        int limit = Math.min(target.length(), typed.length());
        int matches = 0;
        for (int i = 0; i < limit; i++) {
            if (target.charAt(i) == typed.charAt(i)) {
                matches++;
            }
        }
        return matches;
    }

    private static int calculateStars(double netWpm, double accuracy) {
        if (accuracy < 70.0) return 1;
        if (netWpm >= 70.0 && accuracy >= 95.0) return 5;
        if (netWpm >= 50.0 && accuracy >= 90.0) return 4;
        if (netWpm >= 30.0 && accuracy >= 80.0) return 3;
        if (netWpm >= 15.0) return 2;
        return 1;
    }
}