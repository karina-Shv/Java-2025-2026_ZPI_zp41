import java.io.*;

public class CaesarCipher {
    
    public static void encryptFile(String inputFile, String outputFile, char key) throws IOException {
        try (FileInputStream fis = new FileInputStream(inputFile);
             FileOutputStream fos = new FileOutputStream(outputFile)) {

            int ch;
            while ((ch = fis.read()) != -1) {
                fos.write(ch + key);
            }
        }
    }

    public static void decryptFile(String inputFile, String outputFile, char key) throws IOException {
        try (FileInputStream fis = new FileInputStream(inputFile);
             FileOutputStream fos = new FileOutputStream(outputFile)) {

            int ch;
            while ((ch = fis.read()) != -1) {
                fos.write(ch - key);
            }
        }
    }

    public static void main(String[] args) throws IOException {
        String original = "input.txt";
        String encrypted = "encrypted.txt";
        String decrypted = "decrypted.txt";
        char key = 'C';

        encryptFile(original, encrypted, key);
        decryptFile(encrypted, decrypted, key);

        System.out.println("Шифрування та дешифрування виконано.");
    }
}
