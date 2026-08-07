import java.time.Duration;
import java.util.concurrent.Executors;
import java.util.stream.IntStream;

public class Main {
    public static void main(String[] args) {
        // Virtual Threads can unmount itself from OS threads when blocking and remount when the operation is complete
        // This frees up OS threads for other processes to continue
        try(var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            IntStream.rangeClosed(1, 10_000).forEach(i -> {
                executor.submit(() -> {
                    System.out.println(i);
                    try {
                        Thread.sleep(Duration.ofSeconds(1));
                    }
                    catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                });
            });
        }
    }
}