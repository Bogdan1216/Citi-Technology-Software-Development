import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.time.Instant;
import java.util.LinkedList;
import java.util.Queue;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class App {

    // Un punct de date: prețul + momentul la care l-am citit
    static final class DataPoint {
        final double price;
        final Instant timestamp;

        DataPoint(double price, Instant timestamp) {
            this.price = price;
            this.timestamp = timestamp;
        }

        @Override
        public String toString() {
            return "price=" + price + ", timestamp=" + timestamp;
        }
    }

    private static final Queue<DataPoint> queue = new LinkedList<>();

    private static final HttpClient client = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(10))
            .build();

    // Extrage numărul din {"price":"420.15000"}
    private static final Pattern PRICE_PATTERN =
            Pattern.compile("\"price\"\\s*:\\s*\"([0-9.]+)\"");

    // Trimite cererea către Twelve Data și returnează prețul
    private static double fetchPrice(String apiKey) throws IOException, InterruptedException {
        String url = "https://api.twelvedata.com/price?symbol=DIA&apikey=" + apiKey;

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .timeout(Duration.ofSeconds(10))
                .GET()
                .build();

        HttpResponse<String> response =
                client.send(request, HttpResponse.BodyHandlers.ofString());
        String body = response.body();

        if (response.statusCode() != 200) {
            throw new IOException("HTTP " + response.statusCode() + ": " + body);
        }

        Matcher m = PRICE_PATTERN.matcher(body);
        if (!m.find()) {
            throw new IOException("No price in response: " + body);
        }
        return Double.parseDouble(m.group(1));
    }

    public static void main(String[] args) throws InterruptedException {
        String apiKey = System.getenv("TWELVE_DATA_API_KEY");
        if (apiKey == null || apiKey.isBlank()) {
            System.err.println("Missing TWELVE_DATA_API_KEY environment variable.");
            return;
        }

        int iterations = 8;

        for (int i = 0; i < iterations; i++) {
            try {
                double price = fetchPrice(apiKey);
                DataPoint point = new DataPoint(price, Instant.now());
                queue.offer(point);

                System.out.println("Added data point: " + point);
                System.out.println("Current queue size: " + queue.size());
            } catch (IOException e) {
                System.err.println("Request failed: " + e.getMessage());
            }

            if (i < iterations - 1) {
                Thread.sleep(15000);
            }
        }
    }
}
