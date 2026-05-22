package mn.csa311.flashcard.cli;

/**
 * Командын мөрийн параметр буруу үед шиддэг эксепшн.
 */
public class CliParseException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public CliParseException(String message) {
        super(message);
    }
}
