package vn.edu.epu.snake;

import java.util.ArrayList;
import java.util.List;

/** Ve khung game tai cho bang ANSI, khong xoa toan man hinh moi nhip. */
public final class ConsoleRenderer {
    private static boolean firstFrame = true;
    private ConsoleRenderer() { }

    public static synchronized void render(char[][] board, int score, int level, long tickMillis,
                                          List<Integer> topScores) {
        List<String> lines = new ArrayList<>(board.length + 14);
        lines.add("SNAKE CONSOLE");
        lines.add(String.format("Diem: %d    Cap do: %d    Nhip: %d ms", score, level, tickMillis));
        lines.add("Ky luc: " + formatScores(topScores));
        String border = "+" + "-".repeat(GameState.COLS) + "+";
        lines.add(border);
        for (char[] row : board) lines.add("|" + new String(row) + "|");
        lines.add(border);
        lines.add("W/A/S/D hoac mui ten: di chuyen    Q: dung van");
        lines.add("Moi 5 thuc an (50 diem) tang mot cap do.");

        StringBuilder output = new StringBuilder(2048);
        if (firstFrame) output.append("\u001B[2J");
        output.append("\u001B[H");
        for (String line : lines) {
            output.append("\u001B[2K").append(line).append("\r\n");
        }
        output.append("\u001B[J");
        System.out.print(output);
        System.out.flush();
        firstFrame = false;
    }

    private static String formatScores(List<Integer> topScores) {
        if (topScores.isEmpty()) return "chua co";
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < topScores.size(); i++) {
            if (i > 0) result.append("  ");
            result.append(i + 1).append(") ").append(topScores.get(i));
        }
        return result.toString();
    }
}
