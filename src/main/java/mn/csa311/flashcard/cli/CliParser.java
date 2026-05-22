package mn.csa311.flashcard.cli;

import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Командын мөрийн argument-уудыг задлан унших класс.
 *
 * Format:
 *   flashcard <cards-file> [options]
 *
 * Options:
 *   --help                          Тусламжийн мэдээлэл харуулах
 *   --order &lt;order&gt;           random | worst-first | recent-mistakes-first (default: random)
 *   --repetitions &lt;num&gt;       Зөв хариулах ёстой удаа (default: 1)
 *   --invertCards                   Асуулт ба хариултыг солих (default: false)
 *
 * --help аль ч сонголттой хослуулсан тохиолдолд зөвхөн help үзүүлж буцна.
 */
public final class CliParser {

    public static final String OPT_HELP = "--help";
    public static final String OPT_ORDER = "--order";
    public static final String OPT_REPETITIONS = "--repetitions";
    public static final String OPT_INVERT_CARDS = "--invertCards";

    private CliParser() {
        // Utility class
    }

    /**
     * Argument-уудыг задлан унших.
     *
     * @param args командын мөрөөс ирсэн string массив
     * @return CliOptions объект
     * @throws CliParseException формат буруу үед
     */
    public static CliOptions parse(String[] args) {
        // 1-р алхам: --help байгаа эсэхийг тэргүүн ээлжид шалгах.
        // (--help бусад сонголттой хосолсон ч зөвхөн help-г үзүүлээд гарах ёстой.)
        for (String arg : args) {
            if (OPT_HELP.equals(arg)) {
                return CliOptions.help();
            }
        }

        if (args.length == 0) {
            throw new CliParseException("Картны файлын зам шаардлагатай.");
        }

        // 2-р алхам: эхний параметр нь cards-file байх ёстой.
        // (Эхний параметр --xxx байх ёсгүй гэдэг шалгалт.)
        if (args[0].startsWith("--")) {
            throw new CliParseException(
                    "Эхний параметр нь картны файлын зам байх ёстой, '" + args[0] + "' биш.");
        }
        Path cardsFile = Paths.get(args[0]);

        // 3-р алхам: бусад сонголтуудыг уншина.
        CliOptions.Order order = CliOptions.Order.RANDOM;
        int repetitions = 1;
        boolean invertCards = false;

        int i = 1;
        while (i < args.length) {
            String arg = args[i];
            switch (arg) {
                case OPT_ORDER -> {
                    if (i + 1 >= args.length) {
                        throw new CliParseException(OPT_ORDER + " дараа утга шаардлагатай.");
                    }
                    try {
                        order = CliOptions.Order.fromToken(args[++i]);
                    } catch (IllegalArgumentException ex) {
                        throw new CliParseException(ex.getMessage());
                    }
                }
                case OPT_REPETITIONS -> {
                    if (i + 1 >= args.length) {
                        throw new CliParseException(OPT_REPETITIONS + " дараа тоо шаардлагатай.");
                    }
                    String value = args[++i];
                    try {
                        repetitions = Integer.parseInt(value);
                    } catch (NumberFormatException e) {
                        throw new CliParseException(
                                OPT_REPETITIONS + " тоо байх ёстой: '" + value + "'");
                    }
                    if (repetitions < 1) {
                        throw new CliParseException(
                                OPT_REPETITIONS + " 1 ба түүнээс дээш байх ёстой.");
                    }
                }
                case OPT_INVERT_CARDS -> invertCards = true;
                default -> throw new CliParseException("Үл мэдэгдэх сонголт: " + arg);
            }
            i++;
        }

        return CliOptions.run(cardsFile, order, repetitions, invertCards);
    }

    /**
     * Тусламжийн мэдээллийн текст.
     */
    public static String helpText() {
        return """
                Хэрэглээ:
                  flashcard <cards-file> [options]

                Аргументууд:
                  <cards-file>                Картны файлын зам (TAB-аар тусгаарласан асуулт/хариулт)

                Сонголтууд:
                  --help                      Энэ тусламжийн мэдээллийг харуулна
                  --order <order>             Картуудын дараалал. Боломжит утгууд:
                                                random (default)
                                                worst-first
                                                recent-mistakes-first
                  --repetitions <num>         Нэг картыг зөв хариулах шаардлагатай удаа (default: 1)
                  --invertCards               Асуулт ба хариултыг сольж харуулна (default: false)

                Жишээ:
                  flashcard cards.txt
                  flashcard cards.txt --order recent-mistakes-first --repetitions 3
                  flashcard cards.txt --invertCards --order worst-first
                """;
    }
}
