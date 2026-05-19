package ws.rest.rs.client;

import com.google.gson.Gson;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.util.Locale;

import org.apache.commons.cli.CommandLine;
import org.apache.commons.cli.CommandLineParser;
import org.apache.commons.cli.DefaultParser;
import org.apache.commons.cli.HelpFormatter;
import org.apache.commons.cli.Option;
import org.apache.commons.cli.Options;
import org.apache.commons.cli.ParseException;

public class ClientTemperatureServiceMain {
    
    class TemperatureFahrenheitResponse {
        double fahrenheit;
    }
    
    class TemperatureCelsiusResponse {
        double celsius;
    }
    
    private static final String DefaultServiceHostName = "localhost";
    private static final int DefaultServicePortNumber = 9096;
    private static final String DefaultServicePath = "api";
    
    private static CommandLine commandLine;
    private static CommandLineParser commandLineParser;
    private static Options commandLineOptions;
    
    private static void showHelp() {
        String header = "";
        String message = "java <JVM options> -jar java-rest-temperature-client-semver.24.25-jar-with-dependencies.jar <arguments>";
        String footer = "\nPlease report issues to carlos.goncalves@isel.pt";

        HelpFormatter formatter = new HelpFormatter();
        formatter.printHelp(message, header, commandLineOptions, footer, false);
    }
    
    private static void c2f(String baseEndpoint, double temperature) throws Exception {
        System.out.printf( "c2f(%f) called.\n", temperature );
        
        String serviceEndpoint = String.format( Locale.US, "%s/celsiusParaFahrenheit?celsius=%f", baseEndpoint, temperature );
        
        System.out.printf( "Service end point: %s\n", serviceEndpoint );
        
        HttpRequest request = 
                HttpRequest.newBuilder()
                        .uri( new URI(serviceEndpoint ) )
                        .header( "Accept", "application/json" )
                        .build();
        
        HttpClient httpClient = HttpClient.newHttpClient();
        
        HttpResponse<String> response;
        response = httpClient.send( request, BodyHandlers.ofString() );
        
        String rawResponse = response.body();
                
        System.out.printf( "c2f(...) raw response:\n%s\n\n", rawResponse );
        
        System.out.printf( 
                "%5.3f° C > %5.3f° F\n", 
                temperature, 
                ( new Gson().fromJson( rawResponse, TemperatureFahrenheitResponse.class ) ).fahrenheit );
    }

    private static void f2c(String baseEndpoint, double temperature) throws Exception {
        System.out.printf( "f2c(%f) called.\n", temperature );
        
        String serviceEndpoint = String.format( Locale.US, "%s/fahrenheitParaCelsius?fahrenheit=%f", baseEndpoint, temperature );
        
        System.out.printf( "Service end point: %s\n", serviceEndpoint );
        
        HttpRequest request = 
                HttpRequest.newBuilder()
                        .uri( new URI(serviceEndpoint ) )
                        .header( "Accept", "application/json" )
                        .build();
        
        HttpClient httpClient = HttpClient.newHttpClient();
        
        HttpResponse<String> response;
        response = httpClient.send( request, BodyHandlers.ofString() );
        
        String rawResponse = response.body();
                
        System.out.printf( "c2f(...) raw response:\n%s\n\n", rawResponse );

        System.out.printf( 
                "%5.3f° F > %5.3f° C\n", 
                temperature,
                (new Gson().fromJson( rawResponse, TemperatureCelsiusResponse.class ) ).celsius );
    }
    
    public static void main(String[] args) throws Exception {
        commandLineOptions = new Options();

        Option optionHelp = new Option(
                "h", 
                "help", 
                false, 
                "Show help");
        Option optionHost = new Option( 
                "h", 
                "host", 
                true, 
                "Service host name" );        
        Option optionPort = new Option( 
                "p", 
                "port", 
                true, 
                "Service port mumber" );
        Option optionPath = new Option( 
                "a", 
                "path", 
                true, 
                "Service path" );
        Option optionOperation = new Option( 
                "o", 
                "operation", 
                true, 
                "Operation (c2f or f2c)" );
        Option optionTemperature = new Option( 
                "t", 
                "temperature", 
                true, 
                "Temperature to convert" );
        

        commandLineOptions.addOption( optionHelp );
        commandLineOptions.addOption( optionHost );
        commandLineOptions.addOption( optionPort );
        commandLineOptions.addOption( optionPath );
        commandLineOptions.addOption( optionOperation );
        commandLineOptions.addOption( optionTemperature );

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
        
        String operation = null;
        if ( commandLine.hasOption( "operation" ) ) {
            operation = commandLine.getOptionValue( "operation" );
            
            if ( !operation.equals( "c2f") && !operation.equals( "f2c") ) {
                System.out.printf( "%s operation is invalid!\n", operation );
                showHelp();
                System.exit(0);
            }
        }
        else {
            System.out.println( "No operation!" );
            showHelp();
            System.exit(0);
        }
        
        double temperature = 0;
        if ( commandLine.hasOption( "temperature" ) ) {
            temperature = Double.parseDouble( commandLine.getOptionValue( "temperature" ) );
        }
        else {
            System.out.println( "No temperature value!" );
            showHelp();
            System.exit(0);
        }
        
        String serviceHostName;
        if ( commandLine.hasOption( "host" ) ) {
            serviceHostName = commandLine.getOptionValue( "host" );
        }
        else {
            System.out.println( "Using default service host name." );
            serviceHostName = DefaultServiceHostName;
        }
        
        int servicePortNumber;
        if ( commandLine.hasOption( "port" ) ) {
            servicePortNumber = Integer.parseInt( commandLine.getOptionValue( "port" ) );
        }
        else {
            System.out.println( "Using default service port number." );
            servicePortNumber = DefaultServicePortNumber;
        }
        
        String servicePath;
        if ( commandLine.hasOption( "path" ) ) {
            servicePath = commandLine.getOptionValue( "path" );
        }
        else {
            System.out.println( "Using default service path." );
            servicePath = DefaultServicePath;
        }
        
        final String baseEndPoint = String.format( 
                "http://%s:%d/%s", 
                serviceHostName,
                servicePortNumber,
                servicePath );
        
        System.out.printf( "Base URL: %s\n", baseEndPoint );
        
        switch ( operation ) {
            case "c2f":
                c2f( baseEndPoint, temperature );
                break;
            
            case "f2c":
                f2c( baseEndPoint, temperature );
                break;
        }
    }            
}