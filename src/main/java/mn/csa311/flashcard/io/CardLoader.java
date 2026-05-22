package mn.csa311.flashcard.io;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import mn.csa311.flashcard.model.Card;

/**
 * Текст файлаас картуудыг уншиж ачаалдаг класс.
 *
 * Файлын формат:
 *   - Мөр бүрд нэг карт: асуулт TAB хариулт
 *   - # тэмдгээр эхэлсэн мөр ба хоосон мөрийг алгасна
 */
public final class CardLoader {

    private CardLoader() { }

    /**
     * Файлаас картуудыг унших.
     *
     * @param path файлын зам
     * @return картуудын жагсаалт
     * @throws IOException файл уншихад алдаа гарвал
     * @throws IllegalArgumentException файлын формат буруу бол
     */
    public static List<Card> load(Path path) throws IOException {
        List<Card> cards = new ArrayList<>();
        try (BufferedReader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            String line;
            int lineNumber = 0;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                String trimmed = line.trim();
                if (trimmed.isEmpty() || trimmed.startsWith("#")) {
                    continue;
                }
                int tabIndex = trimmed.indexOf('\t');
                if (tabIndex < 0) {
                    throw new IllegalArgumentException(
                            lineNumber + "-р мөрт TAB тусгаарлагч олдсонгүй: " + trimmed);
                }
                String question = trimmed.substring(0, tabIndex).trim();
                String answer = trimmed.substring(tabIndex + 1).trim();
                if (question.isEmpty()) {
                    throw new IllegalArgumentException(
                            lineNumber + "-р мөрт асуулт хоосон байна.");
                }
                cards.add(new Card(question, answer));
            }
        }
        if (cards.isEmpty()) {
            throw new IllegalArgumentException("Файлд карт олдсонгүй.");
        }
        return cards;
    }
}
