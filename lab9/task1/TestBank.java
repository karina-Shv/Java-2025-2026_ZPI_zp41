import java.util.*;
import java.util.concurrent.*;

public class TestBank {
    public static void main(String[] args) throws InterruptedException {

        Random rnd = new Random();
        Bank bank = new Bank();

        int numAccounts = 500;
        int numThreads = 5000;

        List<Account> accounts = new ArrayList<>();
        for (int i = 0; i < numAccounts; i++) {
            accounts.add(new Account(i, rnd.nextInt(1000) + 100));
        }

        int initialTotal = accounts.stream().mapToInt(Account::getBalance).sum();
        System.out.println("Initial total: " + initialTotal);

        ExecutorService executor = Executors.newFixedThreadPool(20);

        for (int i = 0; i < numThreads; i++) {
            executor.submit(() -> {
                Account from = accounts.get(rnd.nextInt(numAccounts));
                Account to = accounts.get(rnd.nextInt(numAccounts));

                while (to == from) {
                    to = accounts.get(rnd.nextInt(numAccounts));
                }

                int amount = rnd.nextInt(50);

                bank.transfer(from, to, amount);
            });
        }

        executor.shutdown();
        executor.awaitTermination(1, TimeUnit.MINUTES);

        int finalTotal = accounts.stream().mapToInt(Account::getBalance).sum();
        System.out.println("Final total: " + finalTotal);

        if (initialTotal == finalTotal) {
            System.out.println("SUCCESS: Money is consistent!");
        } else {
            System.out.println("ERROR: Money mismatch!");
        }
    }
}
