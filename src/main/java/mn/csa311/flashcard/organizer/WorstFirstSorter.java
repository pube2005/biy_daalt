package mn.csa311.flashcard.organizer;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import mn.csa311.flashcard.model.Card;

/**
 * Хамгийн буруу хариулалттай картуудыг эхэнд тавьдаг зохион байгуулагч.
 */
public final class WorstFirstSorter implements CardOrganizer {

    private final Map<Card, Integer> incorrectCounts = new HashMap<>();

    @Override
    public void recordResult(Card card, boolean correct) {
        if (!correct) {
            incorrectCounts.merge(card, 1, Integer::sum);
        }
    }

    @Override
    public List<Card> organize(List<Card> cards) {
        List<Card> sorted = new ArrayList<>(cards);
        sorted.sort(Comparator.comparingInt(
                (Card c) -> incorrectCounts.getOrDefault(c, 0)).reversed());
        return sorted;
    }
}
