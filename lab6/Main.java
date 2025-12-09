import java.util.*;
public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            RedBlackTree tree = new RedBlackTree();

            System.out.println("Введiть числа через пробiл або натиснiть Enter для випадкових чисел:");
            String input = scanner.nextLine();

            int[] numbers;
            if (input.isEmpty()) {
                Random random = new Random();
                numbers = random.ints(10, 1, 100).toArray(); 
                System.out.println("Випадковi числа: " + Arrays.toString(numbers));
            } else {
                String[] parts = input.split("\\s+");
                numbers = Arrays.stream(parts).mapToInt(Integer::parseInt).toArray();
            }

            for (int num : numbers) {
                tree.insert(num);
            }

            System.out.println("\nIn-order обхiд дерева:");
            tree.inOrder();

            System.out.println("\n\nВiдображення дерева:");
            tree.display();
        }
    }
}
