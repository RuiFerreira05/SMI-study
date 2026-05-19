package ws.rest.rs.server;

import java.io.IOException;
import org.glassfish.grizzly.http.server.HttpServer;
import org.glassfish.jersey.grizzly2.httpserver.GrizzlyHttpServerFactory;

import java.net.URI;
import org.apache.commons.cli.CommandLine;
import org.apache.commons.cli.CommandLineParser;
import org.apache.commons.cli.DefaultParser;
import org.apache.commons.cli.HelpFormatter;
import org.apache.commons.cli.Option;
import org.apache.commons.cli.Options;
import org.apache.commons.cli.ParseException;
import org.glassfish.jersey.server.ResourceConfig;

public class TemperatureApp {
    private static final int DefaultPortNumber = 9096;
    
    private static CommandLine commandLine;
    private static CommandLineParser commandLineParser;
    private static Options commandLineOptions;
    
    private static void showHelp() {
        String header = "";
        String message = "java <JVM options> -jar java-rest-temperature-server-jaxrs-semver.24.25-jar-with-dependencies.jar <arguments>";
        String footer = "\nPlease report issues to carlos.goncalves@isel.pt";

        HelpFormatter formatter = new HelpFormatter();
        formatter.printHelp(message, header, commandLineOptions, footer, false);
    }
    
    public static void main(String[] args) throws IOException {
        commandLineOptions = new Options();

        Option optionHelp = new Option(
                "h", 
                "help", 
                false, 
                "Show help");
        Option optionPort = new Option( 
                "p", 
                "port", 
                true, 
                "Service port" );

        commandLineOptions.addOption( optionHelp );
        commandLineOptions.addOption( optionPort );

        commandLineParser = new DefaultParser();
        try {
            commandLine = commandLineParser.parse(commandLineOptions, args);
        } catch (ParseException e) {
            System.out.println( "Parsing failed. Reason: " + e.getMessage() );
            showHelp();
            System.exit(0);
        }

        if ( commandLine.hasOption("help") ) {
            showHelp();
            System.exit(0);
        }
        
        int portNumber;
        if ( commandLine.hasOption( "port" ) ) {
        	portNumber = Integer.parseInt( commandLine.getOptionValue( "port" ) );
        }
        else {
            System.out.println( "Using default service port number." );
            portNumber = DefaultPortNumber;
        }
        
        final String endPoint = String.format( "http://localhost:%d/api", portNumber );
        
        URI baseUri = URI.create(endPoint );
        
        ResourceConfig config = new TemperatureConfig();
        HttpServer server = GrizzlyHttpServerFactory.createHttpServer(baseUri, config);

        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            server.shutdownNow();
        }));
        
        System.out.printf("Serviço REST publicado em %s\n", endPoint );

        System.out.println("Press enter to stop the server...");
        System.in.read();        
    }
}