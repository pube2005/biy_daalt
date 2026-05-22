package mn.csa311.flashcard.achievement;

/**
 * Анхны (одоогийн) амжилт: нэг тойрогт дундаж хариулах хугацаа 5 секундээс доош үед нээгдэнэ.
 */
public final class FastResponseAchievement implements Achievement {

    private static final double THRESHOLD_SECONDS = 5.0;

    @Override
    public String id() {
        return "FAST_RESPONSE";
    }

    @Override
    public String description() {
        return "Нэг тойрогт дундаж хариулт " + THRESHOLD_SECONDS + " секундээс доош хугацаатай байсан.";
    }

    @Override
    public boolean isUnlocked(SessionState state) {
        SessionState.RoundResult last = state.lastRound();
        return last != null
                && last.totalCards() > 0
                && last.averageSeconds() > 0
                && last.averageSeconds() < THRESHOLD_SECONDS;
    }
}
