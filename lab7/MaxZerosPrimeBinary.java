import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MaxZerosPrimeBinary {
    public static boolean isPrime(int num) {
        if (num < 2) return false;
        for (int i = 2; i * i <= num; i++) {
            if (num % i == 0) return false;
        }
        return true;
    }
    public static int countZerosInBinary(int num) {
        String binary = Integer.toBinaryString(num);
        int count = 0;
        for (char c : binary.toCharArray()) {
            if (c == '0') count++;
        }
        return count;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введiть n: ");
        int n = sc.nextInt();
        int maxZeros = -1;
        List<Integer> primesWithMaxZeros = new ArrayList<>();
        for (int i = 2; i <= n; i++) {
            if (isPrime(i)) {
                int zeros = countZerosInBinary(i);
                if (zeros > maxZeros) {
                    maxZeros = zeros;
                    primesWithMaxZeros.clear();
                    primesWithMaxZeros.add(i);
                } else if (zeros == maxZeros) {
                    primesWithMaxZeros.add(i);
                }
            }
        }
        if (!primesWithMaxZeros.isEmpty()) {
            System.out.println("Простi числа з максимальною кiлькiстю нулiв у двiйковiй формi:");
            for (int prime : primesWithMaxZeros) {
                System.out.println(prime + " -> " + Integer.toBinaryString(prime) + " (нуль(iв): " + maxZeros + ")");
            }
        } else {
            System.out.println("Простих чисел у заданому дiапазонi немає.");
        }
        sc.close();
    }
}
