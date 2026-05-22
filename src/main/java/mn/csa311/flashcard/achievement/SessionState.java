package mn.csa311.flashcard.achievement;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import mn.csa311.flashcard.model.Card;
import mn.csa311.flashcard.model.CardStats;

/**
 * Сесс хоорондын төлөвийг хадгалдаг класс. Achievement-ууд энэ дээр шалгана.
 */
public final class SessionState {

    private final Map<Card, CardStats> cardStats = new HashMap<>();
    private RoundResult lastRound;

    public Map<Card, CardStats> cardStats() {
        return Collections.unmodifiableMap(cardStats);
    }

    /**
     * Картны статистикийг авах эсвэл шинээр үүсгэх.
     */
    public CardStats statsFor(Card card) {
        return cardStats.computeIfAbsent(card, c -> new CardStats());
    }

    public RoundResult lastRound() {
        return lastRound;
    }

    public void setLastRound(RoundResult lastRound) {
        this.lastRound = lastRound;
    }

    /**
     * Нэг тойргийн нэгтгэсэн үр дүн.
     */
    public static final class RoundResult {
        private final int totalCards;
        private final int correctCards;
        private final double averageSeconds;
        private final List<Card> wrongCards;

        public RoundResult(int totalCards, int correctCards, double averageSeconds,
                           List<Card> wrongCards) {
            this.totalCards = totalCards;
            this.correctCards = correctCards;
            this.averageSeconds = averageSeconds;
            this.wrongCards = List.copyOf(wrongCards);
        }

        public int totalCards() {
            return totalCards;
        }

        public int correctCards() {
            return correctCards;
        }

        public double averageSeconds() {
            return averageSeconds;
        }

        public List<Card> wrongCards() {
            return wrongCards;
        }

        public boolean allCorrect() {
            return totalCards > 0 && correctCards == totalCards;
        }
    }
}
