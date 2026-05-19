package ws.soap.servidor;

import org.apache.commons.cli.CommandLine;
import org.apache.commons.cli.CommandLineParser;
import org.apache.commons.cli.DefaultParser;
import org.apache.commons.cli.HelpFormatter;
import org.apache.commons.cli.Option;
import org.apache.commons.cli.Options;
import org.apache.commons.cli.ParseException;

import jakarta.xml.ws.Endpoint;

public class MainServidor {

    static final int DefaultPortNumber = 8080;
    
    private static CommandLine commandLine;
    private static CommandLineParser commandLineParser;
    private static Options commandLineOptions;
	
    private static void showHelp() {
        String header = "";
        String message = "java <JVM options> -jar java-soap-temperature-servidor-semver.24.25-jar-with-dependencies.jar <arguments>";
        String footer = "\nPlease report issues to carlos.goncalves@isel.pt";

        HelpFormatter formatter = new HelpFormatter();
        formatter.printHelp(message, header, commandLineOptions, footer, false);
    }

    public static void main(String[] args) {
        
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
        
        final String endPoint = String.format( "http://localhost:%d/temperatura", portNumber );
        
        Endpoint.publish( 
                endPoint, 
                new ConversorTemperatura() );
        
        System.out.printf("Serviço SOAP publicado em %s\n", endPoint );
    }
}
