package ws.soap.servidor;

import jakarta.jws.WebService;

@WebService( endpointInterface = "ws.soap.servidor.IConversorTemperatura" )
public class ConversorTemperatura implements IConversorTemperatura {
    
    public ConversorTemperatura() {
        System.out.println( "ConversorTemperatura#ctor()" );
    }

    @Override
    public double celsiusParaFahrenheit(double celsius) {
        System.out.printf( "ConversorTemperatura#celsiusParaFahrenheit(%f)\n", celsius );
        
        return (celsius * 9/5) + 32;
    }
    
    @Override
    public double fahrenheitParaCelsius(double fahrenheit) {
        System.out.printf( "ConversorTemperatura#fahrenheitParaCelsius(%f)\n", fahrenheit );
        
        return (fahrenheit - 32) * 5/9;
    }
}
