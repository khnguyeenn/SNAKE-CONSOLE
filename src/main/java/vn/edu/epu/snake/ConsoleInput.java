package vn.edu.epu.snake;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/** Nhan lenh tu cau noi phim truc tiep cua run.ps1 qua stdin. */
public final class ConsoleInput implements Runnable {
    public static final String END_OF_INPUT = "\u0000<EOF>";
    private final BlockingQueue<String> lines = new LinkedBlockingQueue<>();

    public String pollLine() { return lines.poll(); }
    public void clearPending() { lines.removeIf(line -> !END_OF_INPUT.equals(line)); }
    public String takeLine() throws InterruptedException { return lines.take(); }

    @Override
    public void run() {
        try {
            BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
            String line;
            while ((line = reader.readLine()) != null) {
                lines.put(line.replace("\uFEFF", "").trim());
            }
        } catch (IOException exception) {
            // EOF marker below lets the main loop exit cleanly.
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
        } finally {
            lines.offer(END_OF_INPUT);
        }
    }

    public Thread start() {
        Thread thread = new Thread(this, "snake-console-input");
        thread.setDaemon(true);
        thread.start();
        return thread;
    }
}
