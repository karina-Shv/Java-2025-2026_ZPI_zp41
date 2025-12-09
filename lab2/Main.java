import java.io.UnsupportedEncodingException;
import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws UnsupportedEncodingException{
        Journal journal = new Journal();
        try (Scanner scanner = new Scanner(System.in, "UTF-8")) {
            boolean continueInput = true;

            while (continueInput) {
                System.out.println("Введiть данi студента:");

                System.out.print("Прiзвище: ");
                String lastName = scanner.nextLine().trim();

                System.out.print("Iм'я: ");
                String firstName = scanner.nextLine().trim();

                LocalDate birthDate = null;
                while (birthDate == null) {
                    System.out.print("Дата народження (yyyy-MM-dd): ");
                    String dateStr = scanner.nextLine().trim();
                    birthDate = JournalEntry.parseDate(dateStr);
                    if (birthDate == null) {
                        System.out.println("Невiрний формат дати. Спробуйте ще раз.");
                    }
                }

                String phone = "";
                while (!JournalEntry.isValidPhone(phone)) {
                    System.out.print("Телефон (+380XXXXXXXXX): ");
                    phone = scanner.nextLine().trim();
                    if (!JournalEntry.isValidPhone(phone)) {
                        System.out.println("Невiрний формат телефону. Спробуйте ще раз.");
                    }
                }

                System.out.print("Адреса (вулиця, будинок, квартира): ");
                String address = scanner.nextLine().trim();

                JournalEntry entry = new JournalEntry(lastName, firstName, birthDate, phone, address);
                journal.addEntry(entry);

                System.out.println("Запис додано.");

                System.out.print("Бажаєте додати ще одного студента? (y/n): ");
                String response = scanner.nextLine().trim().toLowerCase();
                continueInput = response.equals("y");
            }
        }

        System.out.println("\nВсi записи журналу:");
        journal.displayEntries();
    }
} 
