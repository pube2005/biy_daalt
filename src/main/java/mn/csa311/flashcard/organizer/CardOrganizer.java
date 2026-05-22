package mn.csa311.flashcard.organizer;

import java.util.List;

import mn.csa311.flashcard.model.Card;

/**
 * Карт зохион байгуулагч интерфейс.
 *
 * Хэрэгжүүлэгч класс нь өгөгдсөн картны жагсаалтыг өөр дараалалд оруулна.
 * Хэрэгжүүлэлт нь дотоод төлөв (state) хадгалж болно - тухайлбал
 * RecentMistakesFirstSorter нь өмнөх тойргийн үр дүнг хадгална.
 */
public interface CardOrganizer {

    /**
     * Өгөгдсөн картуудыг тодорхой дарааллаар буцаана.
     *
     * @param cards эх дараалалтай картны жагсаалт
     * @return шинэ дараалалтай картны жагсаалт
     */
    List<Card> organize(List<Card> cards);

    /**
     * Нэг картны хариултыг бүртгэнэ (зохион байгуулагчид хэрэгтэй бол).
     * Default үйлдэл нь юу ч хийхгүй.
     *
     * @param card бүртгэх карт
     * @param correct зөв хариулсан эсэх
     */
    default void recordResult(Card card, boolean correct) {
        // default: state хэрэглэдэггүй зохион байгуулагчид зориулсан no-op
    }

    /**
     * Шинэ тойрог эхлэхэд дуудна. Default үйлдэл нь юу ч хийхгүй.
     */
    default void startNewRound() {
        // default no-op
    }
}
