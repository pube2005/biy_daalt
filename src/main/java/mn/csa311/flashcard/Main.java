package mn.csa311.flashcard;

import java.io.IOException;
import java.util.List;

import mn.csa311.flashcard.achievement.AchievementTracker;
import mn.csa311.flashcard.cli.CliOptions;
import mn.csa311.flashcard.cli.CliParseException;
import mn.csa311.flashcard.cli.CliParser;
import mn.csa311.flashcard.io.CardLoader;
import mn.csa311.flashcard.model.Card;
import mn.csa311.flashcard.organizer.CardOrganizer;
import mn.csa311.flashcard.organizer.RandomSorter;
import mn.csa311.flashcard.organizer.RecentMistakesFirstSorter;
import mn.csa311.flashcard.organizer.WorstFirstSorter;
import mn.csa311.flashcard.session.ConsoleInteraction;
import mn.csa311.flashcard.session.FlashcardSession;

/**
 * Flashcard аппликейшний нэвтрэх цэг.
 */
public final class Main {

    private Main() {
        // Application entry point
    }

    public static void main(String[] args) {
        int exitCode = run(args);
        if (exitCode != 0) {
            System.exit(exitCode);
        }
    }

    /** Тестэд хялбар байлгах үүднээс гадна гаргасан run() метод. */
    static int run(String[] args) {
        CliOptions options;
        try {
            options = CliParser.parse(args);
        } catch (CliParseException e) {
            System.err.println("Алдаа: " + e.getMessage());
            System.err.println();
            System.err.println(CliParser.helpText());
            return 2;
        }

        if (options.isHelpRequested()) {
            System.out.println(CliParser.helpText());
            return 0;
        }

        List<Card> cards;
        try {
            cards = CardLoader.load(options.cardsFile());
        } catch (IOException e) {
            System.err.println("Файл уншихад алдаа: " + e.getMessage());
            return 1;
        } catch (IllegalArgumentException e) {
            System.err.println("Файлын формат буруу: " + e.getMessage());
            return 1;
        }

        CardOrganizer organizer = createOrganizer(options.order());
        AchievementTracker tracker = AchievementTracker.defaultTracker();
        FlashcardSession session = new FlashcardSession(
                cards, options, organizer, new ConsoleInteraction(), tracker);
        session.run();
        return 0;
    }

    private static CardOrganizer createOrganizer(CliOptions.Order order) {
        return switch (order) {
            case RANDOM -> new RandomSorter();
            case WORST_FIRST -> new WorstFirstSorter();
            case RECENT_MISTAKES_FIRST -> new RecentMistakesFirstSorter();
        };
    }
}
