import java.io.*;

public class MaxWordsLine {
    public static void main(String[] args) {
        String fileName = "input.txt";
        String maxLine = "";
        int maxWords = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                int wordCount = line.trim().split("\\s+").length;
                if (wordCount > maxWords) {
                    maxWords = wordCount;
                    maxLine = line;
                }
            }
            System.out.println("Line with maximum number of words (" + maxWords + "):");
            System.out.println(maxLine);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
