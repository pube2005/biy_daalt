package mn.csa311.flashcard.organizer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import mn.csa311.flashcard.model.Card;

/**
 * Картуудыг санамсаргүй дарааллаар зохион байгуулна.
 */
public final class RandomSorter implements CardOrganizer {

    @Override
    public List<Card> organize(List<Card> cards) {
        List<Card> shuffled = new ArrayList<>(cards);
        Collections.shuffle(shuffled);
        return shuffled;
    }
}
