package mn.csa311.flashcard.session;

/**
 * Хэрэглэгчтэй харилцах I/O абстракци.
 */
public interface UserInteraction {

    /** Мессеж харуулна. */
    void show(String message);

    /**
     * Хэрэглэгчээс оролт авна.
     *
     * @param prompt харуулах текст
     * @return хэрэглэгчийн оролт, эсвэл EOF үед null
     */
    String prompt(String prompt);
}
