import java.util.*;
import java.util.concurrent.ThreadLocalRandom;

public class RBTreeDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        RedBlackTree tree = new RedBlackTree();

        System.out.println("Введіть кількість чисел для вставки:");
        int n = sc.nextInt();

        System.out.println("Введіть 1 - випадкові числа, 2 - впорядковані:");
        int choice = sc.nextInt();

        int[] arr = new int[n];
        if (choice == 1) {
            for (int i = 0; i < n; i++) {
                arr[i] = ThreadLocalRandom.current().nextInt(0, 100);
            }
        } else {
            for (int i = 0; i < n; i++) arr[i] = i + 1;
        }

        System.out.println("Масив чисел для додавання: " + Arrays.toString(arr));

        for (int num : arr) tree.add(num);

        System.out.println("\nДерево:");
        tree.printTree();

        sc.close();
    }
}