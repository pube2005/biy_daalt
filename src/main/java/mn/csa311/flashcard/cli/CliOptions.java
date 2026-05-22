package mn.csa311.flashcard.cli;

import java.nio.file.Path;

/**
 * Командын мөрөөс задлан унших параметрүүдийг хадгална.
 */
public final class CliOptions {

    /** --order сонголтын боломжит утгууд. */
    public enum Order {
        RANDOM("random"),
        WORST_FIRST("worst-first"),
        RECENT_MISTAKES_FIRST("recent-mistakes-first");

        private final String token;

        Order(String token) {
            this.token = token;
        }

        public String token() {
            return token;
        }

        public static Order fromToken(String token) {
            for (Order o : values()) {
                if (o.token.equals(token)) {
                    return o;
                }
            }
            throw new IllegalArgumentException(
                    "Үл мэдэгдэх --order утга: '" + token
                            + "'. Боломжит: random, worst-first, recent-mistakes-first");
        }
    }

    private final boolean helpRequested;
    private final Path cardsFile;
    private final Order order;
    private final int repetitions;
    private final boolean invertCards;

    private CliOptions(boolean helpRequested, Path cardsFile, Order order,
                       int repetitions, boolean invertCards) {
        this.helpRequested = helpRequested;
        this.cardsFile = cardsFile;
        this.order = order;
        this.repetitions = repetitions;
        this.invertCards = invertCards;
    }

    public static CliOptions help() {
        return new CliOptions(true, null, Order.RANDOM, 1, false);
    }

    public static CliOptions run(Path cardsFile, Order order, int repetitions, boolean invertCards) {
        return new CliOptions(false, cardsFile, order, repetitions, invertCards);
    }

    public boolean isHelpRequested() {
        return helpRequested;
    }

    public Path cardsFile() {
        return cardsFile;
    }

    public Order order() {
        return order;
    }

    public int repetitions() {
        return repetitions;
    }

    public boolean invertCards() {
        return invertCards;
    }
}
