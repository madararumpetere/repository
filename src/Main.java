import com.sun.net.httpserver.HttpServer;
import java.io.OutputStream;
import java.net.InetSocketAddress;

public class Main {
    public static void main(String[] args) throws Exception {
        // Create server on port 8080
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
        
        // Define a route
        server.createContext("/", exchange -> {
            String response = "Hello from Java Localhost!";
            exchange.sendResponseHeaders(200, response.getBytes().length);
            try (OutputStream os = exchange.getOutputStream()) {
                os.write(response.getBytes());
            }
        });

        server.start();
        System.out.println("Server running at http://localhost:8080");
    }
}