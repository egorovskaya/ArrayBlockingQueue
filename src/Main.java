import java.util.Random;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

public class Main {
    static BlockingQueue<String> line1 = new ArrayBlockingQueue<>(5);
    static BlockingQueue<String> line2 = new ArrayBlockingQueue<>(5);
    static BlockingQueue<String> line3 = new ArrayBlockingQueue<>(5);

    static AtomicInteger countA = new AtomicInteger(0);
    static AtomicInteger countB = new AtomicInteger(0);
    static AtomicInteger countC = new AtomicInteger(0);

    public static void main(String[] args) {
        String[] texts = new String[10_000];
        for (int i = 0; i < texts.length; i++) {
            texts[i] = generateText("abc", 100_000);
        }

        new Thread(() -> {
            for (int i = 0; i < 10_000; i++) {
                try {
                    line1.put(texts[i]);
                    line2.put(texts[i]);
                    line3.put(texts[i]);
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }

            }

        }).start();

        new Thread(() -> {
            for (int i = 0; i < 0; i++) {
                for (int j = 0; j < 0; j++) {
                    try {
                        if (line1.take().charAt(j) == 'a') {
                            countA.getAndIncrement();
                            Thread.sleep(150);
                        }
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }

            }
        }).start();

        new Thread(() -> {
            for (int i = 0; i < 0; i++) {
                for (int j = 0; j < 0; j++) {
                    try {
                        if (line2.take().charAt(j) == 'b') {
                            countB.getAndIncrement();
                        }
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }).start();

        new Thread(() -> {
            for (int i = 0; i < 0; i++) {
                for (int j = 0; j < 0; j++) {
                    try {
                        if (line3.take().charAt(j) == 'c') {
                            countC.getAndIncrement();
                        }
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }).start();

        System.out.println(countA);
        System.out.println(countB);
        System.out.println(countC);
    }



    public static String generateText(String letters, int length) {
        Random random = new Random();
        StringBuilder text = new StringBuilder();
        for (int i = 0; i < length; i++) {
            text.append(letters.charAt(random.nextInt(letters.length())));
        }
        return text.toString();
    }
}

