package lab.sample;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.Map;

public final class InventoryApp {
    public static void main(String[] args) throws IOException {
        int port = Integer.parseInt(System.getenv().getOrDefault("PORT", "8080"));
        start(new InetSocketAddress(port));
    }

    static HttpServer start(InetSocketAddress address) throws IOException {
        HttpServer server = HttpServer.create(address, 0);
        server.createContext("/", InventoryApp::handle);
        server.start();
        return server;
    }

    private static void handle(HttpExchange exchange) throws IOException {
        try {
            String path = exchange.getRequestURI().getPath();
            if (!"GET".equals(exchange.getRequestMethod())) {
                exchange.getResponseHeaders().set("Allow", "GET");
                send(exchange, 405, "Method not allowed");
            } else if ("/health".equals(path)) {
                send(exchange, 200, "OK");
            } else if (path.startsWith("/stock/")) {
                respond(exchange, path);
            } else {
                send(exchange, 404, "Not found");
            }
        } finally {
            exchange.close();
        }
    }

    private static final Map<String, Integer> STOCK = Map.of("pencils", 12, "notebooks", 0);

    private static void respond(HttpExchange exchange, String path) throws IOException {
        Integer quantity = STOCK.get(path.substring("/stock/".length()));
        if (quantity == null) {
            send(exchange, 404, "Unknown item");
        } else {
            send(exchange, 200, quantity.toString());
        }
    }

    private static void send(HttpExchange exchange, int status, String message) throws IOException {
        byte[] body = (message + "\n").getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().set("Content-Type", "text/plain; charset=utf-8");
        exchange.sendResponseHeaders(status, body.length);
        exchange.getResponseBody().write(body);
    }
}
