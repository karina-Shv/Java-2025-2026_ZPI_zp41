import java.util.Scanner;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicLong;

public class ParallelMonteCarloPi {

    public static void main(String[] args) throws InterruptedException, ExecutionException {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введiть кiлькiсть потокiв: ");
        int numThreads = sc.nextInt();
        sc.close();

        long iterationsPerThread = 125_000_000; 
        long totalIterations = iterationsPerThread * numThreads;

        ExecutorService executor = Executors.newFixedThreadPool(numThreads);
        AtomicLong pointsInCircle = new AtomicLong(0);

        long startTime = System.nanoTime();

        Callable<Void> task = () -> {
            long inCircle = 0;
            ThreadLocalRandom random = ThreadLocalRandom.current();
            for (long i = 0; i < iterationsPerThread; i++) {
                double x = random.nextDouble();
                double y = random.nextDouble();
                if (x * x + y * y <= 1.0) {
                    inCircle++;
                }
            }
            pointsInCircle.addAndGet(inCircle);
            return null;
        };

        // Запуск потоків
        Future<?>[] futures = new Future<?>[numThreads];
        for (int i = 0; i < numThreads; i++) {
            futures[i] = executor.submit(task);
        }

        for (Future<?> f : futures) {
            f.get();
        }

        executor.shutdown();

        double piEstimate = 4.0 * pointsInCircle.get() / totalIterations;
        long endTime = System.nanoTime();

        System.out.println("PI is " + piEstimate);
        System.out.println("THREADS " + numThreads);
        System.out.println("ITERATIONS " + String.format("%,d", totalIterations));
        System.out.println("TIME " + String.format("%.2f ms", (endTime - startTime) / 1_000_000.0));
    }
}
