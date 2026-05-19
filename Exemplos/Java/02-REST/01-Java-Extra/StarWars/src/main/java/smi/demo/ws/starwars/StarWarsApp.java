package smi.demo.ws.starwars;

import java.io.IOException;
import org.glassfish.grizzly.http.server.HttpServer;
import org.glassfish.jersey.grizzly2.httpserver.GrizzlyHttpServerFactory;

import java.net.URI;
import org.glassfish.jersey.server.ResourceConfig;

public class StarWarsApp {
    public static void main(String[] args) throws IOException {
        URI baseUri = URI.create("http://localhost:8082/");
        ResourceConfig config = new StartWarsConfig();
        HttpServer server = GrizzlyHttpServerFactory.createHttpServer(baseUri, config);

        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            server.shutdownNow();
        }));

        System.out.println("Press enter to stop the server...");
        System.in.read();        

    }
}