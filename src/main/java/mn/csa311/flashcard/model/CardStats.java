package mn.csa311.flashcard.model;

/**
 * Нэг картын хариулалтын статистик.
 */
public final class CardStats {

    private int correctCount;
    private int incorrectCount;

    public void recordCorrect() {
        correctCount++;
    }

    public void recordIncorrect() {
        incorrectCount++;
    }

    public int correctCount() {
        return correctCount;
    }

    public int incorrectCount() {
        return incorrectCount;
    }

    public int totalAttempts() {
        return correctCount + incorrectCount;
    }
}
