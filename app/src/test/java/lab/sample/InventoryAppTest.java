package lab.sample;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class InventoryAppTest {
    private final HttpClient client = HttpClient.newHttpClient();
    private HttpServer server;

    @BeforeEach
    void start() throws IOException {
        server = InventoryApp.start(new InetSocketAddress("127.0.0.1", 0));
    }

    @AfterEach
    void stop() {
        if (server != null) {
            server.stop(0);
        }
    }

    @Test
    void reportsHealthy() throws Exception {
        assertResponse("GET", "/health", 200, "OK");
    }

    @Test
    void reportsAvailableAndOutOfStockItems() throws Exception {
        assertResponse("GET", "/stock/pencils", 200, "12");
        assertResponse("GET", "/stock/notebooks", 200, "0");
    }

    @Test
    void distinguishesUnknownItemsAndRoutes() throws Exception {
        assertResponse("GET", "/stock/unknown", 404, "Unknown item");
        assertResponse("GET", "/missing", 404, "Not found");
    }

    @Test
    void rejectsWrites() throws Exception {
        HttpResponse<String> response = assertResponse("POST", "/stock/pencils", 405, "Method not allowed");
        assertEquals("GET", response.headers().firstValue("Allow").orElseThrow());
    }

    private HttpResponse<String> assertResponse(String method, String path, int status, String body) throws Exception {
        URI uri = URI.create("http://127.0.0.1:" + server.getAddress().getPort() + path);
        HttpRequest request = HttpRequest.newBuilder(uri).timeout(Duration.ofSeconds(5))
                .method(method, HttpRequest.BodyPublishers.noBody()).build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        assertEquals(status, response.statusCode());
        assertEquals(body + "\n", response.body());
        return response;
    }
}
