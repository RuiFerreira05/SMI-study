package ws.soap.cliente;

import ws.soap.proxy.ConversorTemperaturaService;
import java.net.URI;

import org.apache.commons.cli.CommandLine;
import org.apache.commons.cli.CommandLineParser;
import org.apache.commons.cli.DefaultParser;
import org.apache.commons.cli.HelpFormatter;
import org.apache.commons.cli.Option;
import org.apache.commons.cli.Options;
import org.apache.commons.cli.ParseException;

public class MainCliente {
    
    static final String DefaultHostName = "localhost";
    static final int DefaultPortNumber = 8080;
    static final String DefaultEndPointName = "temperatura";
    
    private static CommandLine commandLine;
    private static CommandLineParser commandLineParser;
    private static Options commandLineOptions;
	
    private static void showHelp() {
        String header = "";
        String message = "java <JVM options> -jar java-soap-temperature-cliente-semver.24.25-jar-with-dependencies.jar <arguments>";
        String footer = "\nPlease report issues to carlos.goncalves@isel.pt";

        HelpFormatter formatter = new HelpFormatter();
        formatter.printHelp(message, header, commandLineOptions, footer, false);
    }

    public static void main(String[] args) throws Exception {
        commandLineOptions = new Options();

        Option optionHelp = new Option(
                "h", 
                "help", 
                false, 
                "Show help");
        Option optionHostName = new Option( 
                "h", 
                "host", 
                true, 
                "Service host name" );
        Option optionPortNumber = new Option( 
                "p", 
                "port", 
                true, 
                "Service port number" );
        Option optiontEndPointName = new Option( 
                "n", 
                "name", 
                true, 
                "Service end point name" );

        commandLineOptions.addOption( optionHelp );
        commandLineOptions.addOption( optionHostName );
        commandLineOptions.addOption( optionPortNumber );
        commandLineOptions.addOption( optiontEndPointName );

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
        
        String hostName;
        if ( commandLine.hasOption( "host" ) ) {
        	hostName = commandLine.getOptionValue( "host" );
        }
        else {
            System.out.println( "Using default service host name." );
            hostName = DefaultHostName;
        }
        
        int portNumber;
        if ( commandLine.hasOption( "port" ) ) {
        	portNumber = Integer.parseInt( commandLine.getOptionValue( "port" ) );
        }
        else {
            System.out.println( "Using default service port number." );
            portNumber = DefaultPortNumber;
        }
        
        String endPointName;
        if ( commandLine.hasOption( "name" ) ) {
        	endPointName = commandLine.getOptionValue( "name" );
        }
        else {
            System.out.println( "Using default service host name." );
            endPointName = DefaultEndPointName;
        }
        
        final String endPoint = String.format( "http://%s:%d/%s", hostName, portNumber, endPointName );
        
        System.out.printf("Serviço SOAP localizado em %s\n", endPoint );
        
        ConversorTemperaturaService service = 
                new ConversorTemperaturaService( new URI( endPoint ).toURL() );
        
        // Para o servidor em Java ou PHP
        //ws.soap.proxy.IConversorTemperatura port = service.getConversorTemperaturaPort();
        
        // Para o servidor em Python
        //ws.soap.proxy.ConversorTemperaturaPort port = service.getConversorTemperaturaPort();
        
        double cIn = 25.0;
        
        double f = service.getConversorTemperaturaPort().celsiusParaFahrenheit( cIn );
        System.out.printf( "%5.3f° C = %5.3f° F\n", cIn, f );
        
        double c = service.getConversorTemperaturaPort().fahrenheitParaCelsius( f );
        System.out.printf( "%5.3f° F = %5.3f° C\n", f, c );
    }
}
