package vn.edu.epu.snake;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/** Bang thanh tich ba diem cao nhat, luu bang tep van ban UTF-8. */
public final class ScoreBoard {
    private static final int MAX_SCORES = 3;
    private final Path file = Path.of("scores.txt");
    private final List<Integer> scores = new ArrayList<>();

    public ScoreBoard() {
        load();
    }

    public synchronized List<Integer> getTopScores() {
        return List.copyOf(scores);
    }

    /** Luu diem va tra false neu khong ghi duoc tep. */
    public synchronized boolean record(int score) {
        if (score <= 0) return true;
        scores.add(score);
        normalize();
        try {
            Files.write(file, scores.stream().map(String::valueOf).toList(), StandardCharsets.UTF_8);
            return true;
        } catch (IOException exception) {
            return false;
        }
    }

    private void load() {
        if (!Files.exists(file)) return;
        try {
            for (String line : Files.readAllLines(file, StandardCharsets.UTF_8)) {
                try {
                    int score = Integer.parseInt(line.trim());
                    if (score > 0) scores.add(score);
                } catch (NumberFormatException ignored) {
                    // Bo qua dong hong de tep diem con lai van dung duoc.
                }
            }
            normalize();
        } catch (IOException ignored) {
            // Co the choi binh thuong du chua doc duoc bang thanh tich cu.
        }
    }

    private void normalize() {
        scores.sort(Comparator.reverseOrder());
        if (scores.size() > MAX_SCORES) {
            scores.subList(MAX_SCORES, scores.size()).clear();
        }
    }
}
