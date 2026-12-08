package vn.edu.epu.snake;

import java.util.List;

/** Diem vao chuong trinh, Game Loop va luong choi lai. */
public final class SnakeGame {
    private SnakeGame() { }

    public static void main(String[] args) {
        ConsoleInput input = new ConsoleInput();
        input.start();
        ScoreBoard scoreBoard = new ScoreBoard();
        boolean exit = false;

        while (!exit) {
            GameState game = new GameState();
            boolean inputEnded = false;

            while (!game.isGameOver()) {
                String command;
                while ((command = input.pollLine()) != null) {
                    if (ConsoleInput.END_OF_INPUT.equals(command)) {
                        inputEnded = true;
                        game.quit();
                        break;
                    }
                    if (command.equalsIgnoreCase("Q")) {
                        game.quit();
                        break;
                    }
                    game.requestDirection(Direction.fromInput(command));
                }

                if (game.isGameOver()) break;
                ConsoleRenderer.render(game.getBoardSnapshot(), game.getScore(),
                        game.getLevel(), game.getTickMillis(), scoreBoard.getTopScores());
                try {
                    Thread.sleep(game.getTickMillis());
                    drainCommands(input, game);
                } catch (InterruptedException exception) {
                    Thread.currentThread().interrupt();
                    game.quit();
                    inputEnded = true;
                    break;
                }
                game.tick();
            }

            ConsoleRenderer.render(game.getBoardSnapshot(), game.getScore(),
                    game.getLevel(), game.getTickMillis(), scoreBoard.getTopScores());
            System.out.println(game.getEndReason());
            System.out.println("Diem cuoi cung: " + game.getScore());

            boolean saved = scoreBoard.record(game.getScore());
            if (!saved) System.out.println("Khong luu duoc scores.txt, diem van duoc hien thi o tren.");
            printTopScores(scoreBoard.getTopScores());

            if (inputEnded) break;
            System.out.println("Choi lai? Nhan Y de choi tiep hoac N de thoat.");
            while (true) {
                String answer;
                try {
                    answer = input.takeLine();
                } catch (InterruptedException exception) {
                    Thread.currentThread().interrupt();
                    exit = true;
                    break;
                }
                if (ConsoleInput.END_OF_INPUT.equals(answer)) {
                    exit = true;
                    break;
                }
                if (answer.equalsIgnoreCase("Y")) break;
                if (answer.equalsIgnoreCase("N")) {
                    exit = true;
                    break;
                }
                System.out.println("Vui long nhan Y hoac N.");
            }
        }
    }

    private static void drainCommands(ConsoleInput input, GameState game) {
        String command;
        while ((command = input.pollLine()) != null) {
            if (ConsoleInput.END_OF_INPUT.equals(command) || command.equalsIgnoreCase("Q")) {
                game.quit();
                return;
            }
            game.requestDirection(Direction.fromInput(command));
        }
    }

    private static void printTopScores(List<Integer> scores) {
        System.out.println("Bang diem cao nhat:");
        if (scores.isEmpty()) {
            System.out.println("  Chua co diem duoc luu.");
            return;
        }
        for (int i = 0; i < scores.size(); i++) {
            System.out.printf("  %d. %d diem%n", i + 1, scores.get(i));
        }
    }
}
