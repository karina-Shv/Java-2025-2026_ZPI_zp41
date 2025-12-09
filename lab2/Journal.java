import java.util.ArrayList;
import java.util.List;

public class Journal {
    private List<JournalEntry> entries;

    public Journal() {
        entries = new ArrayList<>();
    }

    public void addEntry(JournalEntry entry) {
        entries.add(entry);
    }

    public List<JournalEntry> getEntries() {
        return entries;
    }

    public void displayEntries() {
        if (entries.isEmpty()) {
            System.out.println("Журнал порожній.");
        } else {
            for (JournalEntry entry : entries) {
                System.out.println(entry);
            }
        }
    }
}
