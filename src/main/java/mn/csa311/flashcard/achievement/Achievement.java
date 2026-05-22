package mn.csa311.flashcard.achievement;

/**
 * Амжилт (achievement) интерфейс.
 * Хэрэгжүүлэгч нь өөрийн нэр болон тайлбартай байх ба
 * сессийн төлөвийг шалган нээгдсэн эсэхийг буцаана.
 */
public interface Achievement {

    /** Достижение-ийн нэр (уникал ID). */
    String id();

    /** Хэрэглэгчид зориулсан танилцуулга текст. */
    String description();

    /**
     * Achievement нээгдсэн эсэхийг шалгана.
     *
     * @param state одоогийн сессийн төлөв
     * @return нээгдсэн бол true
     */
    boolean isUnlocked(SessionState state);
}
