package mn.csa311.flashcard.session;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import mn.csa311.flashcard.achievement.Achievement;
import mn.csa311.flashcard.achievement.AchievementTracker;
import mn.csa311.flashcard.achievement.SessionState;
import mn.csa311.flashcard.cli.CliOptions;
import mn.csa311.flashcard.model.Card;
import mn.csa311.flashcard.organizer.CardOrganizer;

/**
 * Flashcard сургалтын гол loop-ыг удирддаг класс.
 *
 * Үйл ажиллагаа:
 *   1. Картуудыг зохион байгуулагчаар эрэмбэлнэ
 *   2. Карт болгоныг асууж, хариуг шалгана
 *   3. Хариулсан удаа, зөв буруугаар нь тоолно
 *   4. Тойргийн төгсгөлд achievement шалгана
 *   5. Бүх карт --repetitions удаа зөв болтол давтана
 */
public final class FlashcardSession {

    private final List<Card> cards;
    private final CardOrganizer organizer;
    private final int requiredCorrectStreak;
    private final UserInteraction io;
    private final SessionState state = new SessionState();
    private final AchievementTracker tracker;

    public FlashcardSession(List<Card> cards, CliOptions options,
                            CardOrganizer organizer, UserInteraction io,
                            AchievementTracker tracker) {
        if (options.invertCards()) {
            List<Card> inverted = new ArrayList<>(cards.size());
            for (Card c : cards) {
                inverted.add(c.inverted());
            }
            this.cards = inverted;
        } else {
            this.cards = new ArrayList<>(cards);
        }
        this.organizer = organizer;
        this.requiredCorrectStreak = options.repetitions();
        this.io = io;
        this.tracker = tracker;
    }

    /**
     * Сессийг ажиллуулна. Бүх карт шаардлагатай удаа зөв хариулагдтал давтана.
     */
    public void run() {
        // Бүх картын зөв зөв-хариултын одоогийн streak. Шаардлагатай тоонд хүрэх ёстой.
        Map<Card, Integer> correctStreak = new HashMap<>();
        for (Card c : cards) {
            correctStreak.put(c, 0);
        }

        int roundNumber = 0;
        while (!allCompleted(correctStreak)) {
            roundNumber++;
            organizer.startNewRound();
            List<Card> ordered = organizer.organize(remainingCards(correctStreak));

            io.show("");
            io.show("=== Тойрог " + roundNumber + " (" + ordered.size() + " карт) ===");

            RoundStats roundStats = playRound(ordered, correctStreak);
            state.setLastRound(new SessionState.RoundResult(
                    roundStats.total,
                    roundStats.correct,
                    roundStats.averageSeconds(),
                    roundStats.wrong));

            announceUnlocked();
        }

        io.show("");
        io.show("🎉 Бүх картыг зөв хариуллаа! Хичээл амжилттай дууссан.");
        printSummary();
    }

    private List<Card> remainingCards(Map<Card, Integer> correctStreak) {
        List<Card> remaining = new ArrayList<>();
        for (Card c : cards) {
            if (correctStreak.get(c) < requiredCorrectStreak) {
                remaining.add(c);
            }
        }
        return remaining;
    }

    private boolean allCompleted(Map<Card, Integer> correctStreak) {
        for (int v : correctStreak.values()) {
            if (v < requiredCorrectStreak) {
                return false;
            }
        }
        return true;
    }

    private RoundStats playRound(List<Card> ordered, Map<Card, Integer> correctStreak) {
        RoundStats stats = new RoundStats();
        stats.total = ordered.size();

        for (Card card : ordered) {
            io.show("");
            long t0 = System.nanoTime();
            String input = io.prompt("Q: " + card.question() + "\nA: ");
            long t1 = System.nanoTime();

            if (input == null) {
                io.show("(EOF - сессийг тасаллаа)");
                return stats;
            }
            double seconds = (t1 - t0) / 1_000_000_000.0;
            stats.totalSeconds += seconds;

            boolean correct = isCorrect(input, card.answer());
            organizer.recordResult(card, correct);

            if (correct) {
                stats.correct++;
                state.statsFor(card).recordCorrect();
                correctStreak.merge(card, 1, Integer::sum);
                io.show("✓ Зөв!");
            } else {
                stats.wrong.add(card);
                state.statsFor(card).recordIncorrect();
                correctStreak.put(card, 0); // streak дахин эхлэнэ
                io.show("✗ Буруу. Зөв хариу: " + card.answer());
            }
        }
        return stats;
    }

    private boolean isCorrect(String input, String expected) {
        return input.trim().equalsIgnoreCase(expected.trim());
    }

    private void announceUnlocked() {
        List<Achievement> newly = tracker.evaluate(state);
        for (Achievement a : newly) {
            io.show("🏆 Шинэ амжилт нээгдлээ: [" + a.id() + "] " + a.description());
        }
    }

    private void printSummary() {
        io.show("");
        io.show("=== Хураангуй ===");
        for (Card c : cards) {
            var s = state.statsFor(c);
            io.show(c.question() + "  →  зөв " + s.correctCount()
                    + " / буруу " + s.incorrectCount());
        }

        io.show("");
        io.show("Нээгдсэн амжилтууд:");
        if (tracker.unlockedIds().isEmpty()) {
            io.show("  (одоохондоо алийг нь ч аваагүй)");
        } else {
            for (Achievement a : tracker.allAchievements()) {
                if (tracker.unlockedIds().contains(a.id())) {
                    io.show("  • [" + a.id() + "] " + a.description());
                }
            }
        }
    }

    /** Тойргийн доторх статистикыг хадгалах internal класс. */
    private static final class RoundStats {
        int total;
        int correct;
        double totalSeconds;
        List<Card> wrong = new ArrayList<>();

        double averageSeconds() {
            return total > 0 ? totalSeconds / total : 0.0;
        }
    }
}
