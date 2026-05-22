package mn.csa311.flashcard.achievement;

/**
 * CORRECT амжилт: Сүүлийн тойрогт бүх картыг зөв хариулсан тохиолдолд нээгдэнэ.
 */
public final class CorrectAchievement implements Achievement {

    @Override
    public String id() {
        return "CORRECT";
    }

    @Override
    public String description() {
        return "Сүүлийн тойрогт бүх картыг зөв хариулсан.";
    }

    @Override
    public boolean isUnlocked(SessionState state) {
        SessionState.RoundResult last = state.lastRound();
        return last != null && last.allCorrect();
    }
}
