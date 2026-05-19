package ws.rest.rs.server;

import jakarta.ws.rs.Path;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/")
public class TemperatureService {
    
    public static class TemperatureFahrenheitResponse {
        public double fahrenheit;

        // necessário para serialização/deserialização JSON
        public TemperatureFahrenheitResponse() {}

        public TemperatureFahrenheitResponse(double fahrenheit) {
            this.fahrenheit = fahrenheit;
        }
    }
    
    public static class TemperatureCelsiusResponse {
        public double celsius;

        // necessário para serialização/deserialização JSON
        public TemperatureCelsiusResponse() {}

        public TemperatureCelsiusResponse(double celsius) {
            this.celsius = celsius;
        }
    }
    
    public TemperatureService() {
        System.out.printf( "TemperatureService#ctor()\n" );
    }

    @GET
    @Path( "/celsiusParaFahrenheit" )
    @Produces( MediaType.APPLICATION_JSON )
    public TemperatureFahrenheitResponse celsiusParaFahrenheit(@QueryParam( "celsius" ) double celsius) {
        System.out.printf( "TemperatureService#celsiusParaFahrenheit(%f)\n", celsius );
        
        TemperatureFahrenheitResponse response = new TemperatureFahrenheitResponse();
        
        response.fahrenheit = (celsius * 9.0 / 5.0) + 32.0;
        
        return response;
    }
    
    @GET
    @Path( "/fahrenheitParaCelsius" )
    @Produces( MediaType.APPLICATION_JSON )
    public TemperatureCelsiusResponse fahrenheitParaCelsius(@QueryParam( "fahrenheit" ) double fahrenheit) {
        System.out.printf( "TemperatureService#fahrenheitParaCelsius(%f)\n", fahrenheit );
        
        TemperatureCelsiusResponse response = new TemperatureCelsiusResponse();
        
        response.celsius = (fahrenheit - 32.0 ) * 5.0 / 9.0;
        
        return response;
    }
}