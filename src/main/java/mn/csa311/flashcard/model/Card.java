package mn.csa311.flashcard.model;

import java.util.Objects;

/**
 * Нэг flashcard (асуулт + хариулт).
 */
public final class Card {

    private final String question;
    private final String answer;

    public Card(String question, String answer) {
        this.question = Objects.requireNonNull(question);
        this.answer = Objects.requireNonNull(answer);
    }

    public String question() {
        return question;
    }

    public String answer() {
        return answer;
    }

    /** Асуулт ба хариултыг солисон шинэ карт буцаана. */
    public Card inverted() {
        return new Card(answer, question);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Card other)) {
            return false;
        }
        return question.equals(other.question) && answer.equals(other.answer);
    }

    @Override
    public int hashCode() {
        return Objects.hash(question, answer);
    }

    @Override
    public String toString() {
        return question + " → " + answer;
    }
}
