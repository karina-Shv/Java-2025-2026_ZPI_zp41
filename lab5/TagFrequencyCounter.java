import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class TagFrequencyCounter {

    public static void main(String[] args) throws Exception {
        String url = "https://www.w3schools.com/sql/sql_null_values.asp";
        String html = fetchHTML(url);

        Map<String, Integer> tagCounts = countTags(html);

        System.out.println("Теги за алфавiтом:");
        tagCounts.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .forEach(entry -> System.out.println(entry.getKey() + ": " + entry.getValue()));
        System.out.println("\nТеги за частотою появи:");
        tagCounts.entrySet().stream()
                .sorted(Map.Entry.comparingByValue())
                .forEach(entry -> System.out.println(entry.getKey() + ": " + entry.getValue()));
    }

    public static String fetchHTML(String url) throws Exception {
        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        return response.body();
    }

    public static Map<String, Integer> countTags(String html) {
        Map<String, Integer> counts = new HashMap<>();

        Pattern pattern = Pattern.compile("<\\s*([a-zA-Z0-9]+)(\\s|>)");
        Matcher matcher = pattern.matcher(html);

        while (matcher.find()) {
            String tag = matcher.group(1).toLowerCase();
            counts.put(tag, counts.getOrDefault(tag, 0) + 1);
        }

        return counts;
    }
}
