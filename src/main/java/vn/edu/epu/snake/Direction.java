package vn.edu.epu.snake;

import java.util.Locale;

/** Huong di chuyen va chuyen doi lenh WASD thanh huong tren luoi. */
public enum Direction {
    UP(0, -1),
    DOWN(0, 1),
    LEFT(-1, 0),
    RIGHT(1, 0);

    private final int dx;
    private final int dy;

    Direction(int dx, int dy) {
        this.dx = dx;
        this.dy = dy;
    }

    int dx() { return dx; }
    int dy() { return dy; }

    boolean isOppositeOf(Direction other) {
        return dx + other.dx == 0 && dy + other.dy == 0;
    }

    /** Tra ve null neu dong nhap khong phai mot lenh WASD. */
    public static Direction fromInput(String input) {
        if (input == null || input.isBlank()) return null;
        return switch (input.trim().toUpperCase(Locale.ROOT)) {
            case "W" -> UP;
            case "S" -> DOWN;
            case "A" -> LEFT;
            case "D" -> RIGHT;
            default -> null;
        };
    }
}
