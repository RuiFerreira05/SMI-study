package smi.demo.java.clients.countries;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;
import com.google.gson.Gson;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;

public class ClientCountriesServiceMain {
    
    private static final String ServiceEndPoint = "http://localhost:8080/ServiceCountriesREST-Tomcat/rest/countries";
    
    private static void showCountries(Country[] countries) {
        System.out.println( "[" );
        for (Country country : countries) {
            System.out.printf( "\t%s\n", country.toString() );
        }
        System.out.println( "}" );
    }
    
    private static void listAllCountries() throws Exception {
        System.out.printf( "listAllCountries() called.\n" );
        
        HttpRequest request = 
                HttpRequest.newBuilder()
                .uri( new URI(ServiceEndPoint ) )
                .build();
        
        HttpClient httpClient = HttpClient.newHttpClient();
        
        HttpResponse<String> response;
        response = httpClient.send( request, BodyHandlers.ofString() );
        
        String rawResponse = response.body();
                
        System.out.printf( "listAllCountries(...) raw response:\n%s\n\n", rawResponse );
        
        System.out.printf( "listAllCountries(...) response:\n" );
        showCountries( 
                new Gson().fromJson( 
                        rawResponse, 
                        Country[].class ) );
        System.out.printf( "\n" );
    }
    
    private static Country addCountry(Country c) throws Exception {
        System.out.printf( "addCountry(%s) called.\n", c.toString() );
        
        Gson gson = new Gson();
        
        String args = gson.toJson( c );
        
        System.out.printf( "addCountry(...) arguments:\n%s\n\n", args );
        
        HttpRequest request = 
                HttpRequest.newBuilder()
                .uri( new URI(ServiceEndPoint ) )
                .header( "Content-Type", "application/json;charset=UTF-8" )
                .POST( HttpRequest.BodyPublishers.ofString( args ) )
                .build();
        
        HttpClient httpClient = HttpClient.newHttpClient();
        
        HttpResponse<String> response;
        response = httpClient.send( request, BodyHandlers.ofString() );
        
        String rawResponse = response.body();
        
        System.out.printf( "addCountry(...) raw response:\n%s\n\n", rawResponse );
        
        Country cResponse = gson.fromJson( rawResponse, Country.class );
        
        System.out.printf( "addCountry(...) response:\n%s\n\n", cResponse.toString() );
        
        return cResponse;
    }
    
    private static Country updateCountry(Country c) throws Exception {
        System.out.printf( "updateCountry(%s) called.\n", c.toString() );
        
        ObjectMapper mapper = new ObjectMapper();
        ObjectWriter ow = mapper.writer().withDefaultPrettyPrinter();
        
        String args = ow.writeValueAsString( c );
        
        System.out.printf( "updateCountry(...) arguments:\n%s\n\n", args );
        
        HttpRequest request = 
                HttpRequest.newBuilder()
                .uri( new URI(ServiceEndPoint ) )
                .header( "Content-Type", "application/json;charset=UTF-8" )
                .PUT( HttpRequest.BodyPublishers.ofString( args ) )
                .build();
        
        HttpClient httpClient = HttpClient.newHttpClient();
        
        HttpResponse<String> response;
        response = httpClient.send( request, BodyHandlers.ofString() );
        
        String rawResponse = response.body();
        
        System.out.printf( "updateCountry(...) raw response:\n%s\n\n", rawResponse );
        
        Country cResponse = mapper.readValue( rawResponse, Country.class );
        
        System.out.printf( "updateCountry(...) response:\n%s\n\n", cResponse.toString() );
        
        return cResponse;
    }
    
    private static Country getCountryByID(int id) throws Exception {
        System.out.printf( "getCountryByID(%d) called.\n", id );
        
        HttpRequest request = 
                HttpRequest.newBuilder()
                .uri( new URI(ServiceEndPoint + "/" + id ) )
                .build();
        
        HttpClient httpClient = HttpClient.newHttpClient();
        
        HttpResponse<String> response;
        response = httpClient.send(request, BodyHandlers.ofString() );
        
        System.out.printf( "getCountryByID(...) raw response: %s\n", response );
        
        Gson gson = new Gson();
        Country cResponse = gson.fromJson( response.body(), Country.class );
        
        System.out.printf( "getCountryByID(...) response: %s\n", cResponse.toString() );
        
        return cResponse;
    }
    
    private static void deleteCountryByID(int id) throws Exception {
        System.out.printf( "deleteCountryByID(%d) called.\n", id );

        HttpRequest request = 
                HttpRequest.newBuilder()
                .uri( new URI(ServiceEndPoint + "/" + id ) )
                .DELETE()
                .build();
        
        HttpClient httpClient = HttpClient.newHttpClient();
        
        httpClient.send( request, BodyHandlers.ofString() );        
    }
    
    public static void main(String[] args) throws Exception {
        listAllCountries();
        
        // Encode/Decode JSON using Gson
        addCountry( new Country( "Portugal", 123456 ) );
        
        listAllCountries();
        
        Country c = getCountryByID( 3 );
        c.setPopulation( c.getPopulation()*2 );
        // Encode/Decode JSON using Jackson
        updateCountry( c );
        
        
        listAllCountries();
        
        deleteCountryByID( 4 );
        
        listAllCountries();
    }            
}