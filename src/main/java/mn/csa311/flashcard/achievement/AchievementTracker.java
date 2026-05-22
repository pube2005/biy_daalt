package mn.csa311.flashcard.achievement;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Амжилтуудыг бүртгэж, шинээр нээгдсэнийг илрүүлдэг класс.
 */
public final class AchievementTracker {

    private final List<Achievement> achievements;
    private final Set<String> unlocked = new HashSet<>();

    public AchievementTracker(List<Achievement> achievements) {
        this.achievements = List.copyOf(achievements);
    }

    /**
     * Default буюу анхдагч ачаалал: бүх achievement-уудтай tracker үүсгэнэ.
     */
    public static AchievementTracker defaultTracker() {
        List<Achievement> list = List.of(
                new FastResponseAchievement(),
                new CorrectAchievement(),
                new RepeatAchievement(),
                new ConfidentAchievement()
        );
        return new AchievementTracker(list);
    }

    /**
     * Одоогийн төлвөөр бүх амжилтыг шалгана. Шинээр нээгдсэнүүдийг буцаана.
     */
    public List<Achievement> evaluate(SessionState state) {
        List<Achievement> newlyUnlocked = new ArrayList<>();
        for (Achievement a : achievements) {
            if (!unlocked.contains(a.id()) && a.isUnlocked(state)) {
                unlocked.add(a.id());
                newlyUnlocked.add(a);
            }
        }
        return newlyUnlocked;
    }

    public Set<String> unlockedIds() {
        return Collections.unmodifiableSet(unlocked);
    }

    public List<Achievement> allAchievements() {
        return achievements;
    }
}
