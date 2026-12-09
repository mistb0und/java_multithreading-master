import java.io.File;
import java.util.Arrays;

public class Main {
    private final static int NUM_THREAD = Runtime.getRuntime().availableProcessors();
    private final static String fromPath = "ImageResizer\\src\\fromImages";
    private final static String toPath = "ImageResizer\\src\\toImages";

    public static void main(String[] args) {
        File[] files = new File(fromPath).listFiles();
        if (files == null || files.length == 0) {
            System.out.println("No images found in " + fromPath);
            return;
        }

        long start = System.currentTimeMillis();
        int filesLength = files.length;
        Thread[] threads = new Thread[Math.min(NUM_THREAD, filesLength)];
        int partLength = filesLength / threads.length;

        for (int i = 0; i < threads.length; i++) {
            int startPosition = i * partLength;
            int endPosition = (i == threads.length - 1) ? filesLength : (i + 1) * partLength;
            File[] part = Arrays.copyOfRange(files, startPosition, endPosition);
            threads[i] = new Thread(new ImageResizer(part, toPath));
            threads[i].start();
        }

        for (Thread thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println("Duration all: " + (System.currentTimeMillis() - start));
    }
}