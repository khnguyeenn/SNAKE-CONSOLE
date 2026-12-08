package vn.edu.epu.snake;

import java.awt.Point;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;

/** Luu trang thai va ap dung luat choi Snake tren ban dang luoi. */
public final class GameState {
    public static final int ROWS = 36;
    public static final int COLS = 72;
    public static final long TICK_MILLIS = 180L;
    public static final int SCORE_PER_FOOD = 10;
    private static final int MAX_PENDING_DIRECTIONS = 2;

    private final LinkedList<Point> snake = new LinkedList<>();
    private final char[][] board = new char[ROWS][COLS];
    private final Random random = new Random();

    private Direction direction = Direction.RIGHT;
    private final ArrayDeque<Direction> requestedDirections = new ArrayDeque<>();
    private Point food;
    private int score;
    private boolean gameOver;
    private String endReason = "";

    public GameState() {
        snake.add(new Point(COLS / 2, ROWS / 2));
        snake.add(new Point(COLS / 2 - 1, ROWS / 2));
        snake.add(new Point(COLS / 2 - 2, ROWS / 2));
        spawnFood();
        rebuildBoard();
    }

    /** Nhan huong moi, chan quay nguoc so voi huong dang cho hoac dang chay. */
    public synchronized void requestDirection(Direction candidate) {
        if (candidate == null || gameOver) return;
        Direction reference = requestedDirections.peekLast();
        if (reference == null) reference = direction;
        if (candidate != reference
                && !candidate.isOppositeOf(reference)
                && requestedDirections.size() < MAX_PENDING_DIRECTIONS) {
            requestedDirections.addLast(candidate);
        }
    }

    /** Cap nhat trang thai dung mot nhip game. */
    public synchronized void tick() {
        if (gameOver) return;

        Direction nextRequestedDirection = requestedDirections.pollFirst();
        if (nextRequestedDirection != null) direction = nextRequestedDirection;

        Point head = snake.getFirst();
        Point next = new Point(head.x + direction.dx(), head.y + direction.dy());
        if (next.x < 0 || next.x >= COLS || next.y < 0 || next.y >= ROWS) {
            finish("Ran da va vao tuong.");
            return;
        }

        boolean growing = next.equals(food);
        int checkedSegments = growing ? snake.size() : snake.size() - 1;
        for (int i = 0; i < checkedSegments; i++) {
            if (snake.get(i).equals(next)) {
                finish("Ran da va vao than minh.");
                return;
            }
        }

        snake.addFirst(next);
        if (growing) {
            score += SCORE_PER_FOOD;
            if (!spawnFood()) {
                rebuildBoard();
                finish("Ran da lap day toan bo ban choi.");
                return;
            }
        } else {
            snake.removeLast();
        }
        rebuildBoard();
    }

    private boolean spawnFood() {
        boolean[][] occupied = new boolean[ROWS][COLS];
        for (Point part : snake) occupied[part.y][part.x] = true;

        List<Point> emptyCells = new ArrayList<>();
        for (int y = 0; y < ROWS; y++) {
            for (int x = 0; x < COLS; x++) {
                if (!occupied[y][x]) emptyCells.add(new Point(x, y));
            }
        }
        if (emptyCells.isEmpty()) {
            food = null;
            return false;
        }
        food = emptyCells.get(random.nextInt(emptyCells.size()));
        return true;
    }

    private void rebuildBoard() {
        for (char[] row : board) Arrays.fill(row, ' ');
        if (food != null) board[food.y][food.x] = '*';
        for (int i = snake.size() - 1; i >= 1; i--) {
            Point part = snake.get(i);
            board[part.y][part.x] = 'o';
        }
        if (!snake.isEmpty()) {
            Point head = snake.getFirst();
            board[head.y][head.x] = '@';
        }
    }

    private void finish(String reason) {
        gameOver = true;
        endReason = reason;
    }

    public synchronized void quit() {
        finish("Nguoi choi da thoat.");
    }

    public synchronized void stopAfterInputError() {
        finish("Khong the tiep tuc doc lenh tu Console.");
    }

    public synchronized boolean isGameOver() { return gameOver; }
    public synchronized int getScore() { return score; }
    public synchronized int getLevel() { return score / (SCORE_PER_FOOD * 5) + 1; }
    public synchronized long getTickMillis() {
        return Math.max(70L, TICK_MILLIS - (getLevel() - 1L) * 20L);
    }
    public synchronized String getEndReason() { return endReason; }

    /** Tra ve ban sao de bo ve khong the sua truc tiep trang thai noi bo. */
    public synchronized char[][] getBoardSnapshot() {
        char[][] copy = new char[ROWS][COLS];
        for (int y = 0; y < ROWS; y++) copy[y] = board[y].clone();
        return copy;
    }
}
