package mn.csa311.flashcard.organizer;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import mn.csa311.flashcard.model.Card;

/**
 * Өмнөх тойрогт буруу хариулсан картуудыг эхэнд тавьдаг зохион байгуулагч.
 *
 * Үйл ажиллагаа:
 *   - Өмнөх тойрогт буруу хариулсан картууд жагсаалтын эхэнд гарч ирнэ.
 *   - Зөв, буруу хариулсан картуудын дотоод (групп доторх) дараалал
 *     эх дарааллаас өөрчлөгдөхгүй (тогтвортой/stable хуваалт).
 *
 * Жишээ:
 *   Эх дараалал: [A, B, C, D, E]
 *   Өмнөх тойрогт буруу: {B, D}
 *   Үр дүн:           [B, D, A, C, E]
 */
public final class RecentMistakesFirstSorter implements CardOrganizer {

    /** Одоогийн тойргийн үр дүн (картуудыг бүртгэх явцад дүүргэгдэнэ). */
    private final Map<Card, Boolean> currentRoundResults = new HashMap<>();

    /** Өмнөх тойрогт буруу хариулсан картууд. organize() үед уншигдана. */
    private Set<Card> previousMistakes = new HashSet<>();

    @Override
    public void recordResult(Card card, boolean correct) {
        currentRoundResults.put(card, correct);
    }

    /**
     * Шинэ тойрог эхлэхэд дуудна. Одоогийн тойргийн үр дүнг
     * "өмнөх тойргийн алдаа" болгож шилжүүлнэ.
     */
    @Override
    public void startNewRound() {
        Set<Card> mistakes = new HashSet<>();
        for (Map.Entry<Card, Boolean> entry : currentRoundResults.entrySet()) {
            if (Boolean.FALSE.equals(entry.getValue())) {
                mistakes.add(entry.getKey());
            }
        }
        previousMistakes = mistakes;
        currentRoundResults.clear();
    }

    @Override
    public List<Card> organize(List<Card> cards) {
        List<Card> mistakes = new ArrayList<>();
        List<Card> rest = new ArrayList<>();
        for (Card c : cards) {
            if (previousMistakes.contains(c)) {
                mistakes.add(c);
            } else {
                rest.add(c);
            }
        }
        List<Card> result = new ArrayList<>(mistakes.size() + rest.size());
        result.addAll(mistakes);
        result.addAll(rest);
        return result;
    }

    /** Тестэд зориулсан getter. */
    Set<Card> previousMistakesSnapshot() {
        return new HashSet<>(previousMistakes);
    }
}
