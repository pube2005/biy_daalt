package mn.csa311.flashcard.achievement;

import mn.csa311.flashcard.model.CardStats;

/**
 * CONFIDENT амжилт: Нэг картад дор хаяж 3 удаа зөв хариулсан тохиолдолд нээгдэнэ.
 */
public final class ConfidentAchievement implements Achievement {

    private static final int THRESHOLD = 3;

    @Override
    public String id() {
        return "CONFIDENT";
    }

    @Override
    public String description() {
        return "Нэг картад дор хаяж " + THRESHOLD + " удаа зөв хариулсан.";
    }

    @Override
    public boolean isUnlocked(SessionState state) {
        for (CardStats stats : state.cardStats().values()) {
            if (stats.correctCount() >= THRESHOLD) {
                return true;
            }
        }
        return false;
    }
}
