package mn.csa311.flashcard.session;

import java.util.Scanner;

/**
 * Стандарт консолоор хэрэглэгчтэй харилцах хэрэгжүүлэлт.
 */
public final class ConsoleInteraction implements UserInteraction {

    private final Scanner scanner = new Scanner(System.in, java.nio.charset.StandardCharsets.UTF_8);

    @Override
    public void show(String message) {
        System.out.println(message);
    }

    @Override
    public String prompt(String prompt) {
        System.out.print(prompt);
        if (scanner.hasNextLine()) {
            return scanner.nextLine();
        }
        return null;
    }
}
