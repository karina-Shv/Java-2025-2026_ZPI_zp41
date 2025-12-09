import java.util.*;

public class MinUniqueCharsWord {
    public static String[] findWordWithMinUniqueChars(String input) {
        if (input == null || input.isEmpty()) {
            return new String[0];
        }

        String[] words = input.split("\\s+");
        String resultWord = null;
        int minUnique = Integer.MAX_VALUE;

        for (String word : words) {
            Set<Character> uniqueChars = new HashSet<>();
            for (char c : word.toCharArray()) {
                uniqueChars.add(c);
            }
            if (uniqueChars.size() < minUnique) {
                minUnique = uniqueChars.size();
                resultWord = word;
            }
        }

        return new String[]{resultWord};
    }

    public static void main(String[] args) {
        String input = "hello a ssssss abcde aи ssaa";
        String[] result = findWordWithMinUniqueChars(input);
        System.out.println(input);
        System.out.println(Arrays.toString(result));
    }
}
