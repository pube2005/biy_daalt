package mn.csa311.flashcard.achievement;

import mn.csa311.flashcard.model.CardStats;

/**
 * REPEAT амжилт: Нэг картад 5-аас олон удаа хариулсан тохиолдолд нээгдэнэ.
 */
public final class RepeatAchievement implements Achievement {

    private static final int THRESHOLD = 5;

    @Override
    public String id() {
        return "REPEAT";
    }

    @Override
    public String description() {
        return "Нэг картад " + THRESHOLD + "-аас олон удаа хариулсан.";
    }

    @Override
    public boolean isUnlocked(SessionState state) {
        for (CardStats stats : state.cardStats().values()) {
            if (stats.totalAttempts() > THRESHOLD) {
                return true;
            }
        }
        return false;
    }
}
