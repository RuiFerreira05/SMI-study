package ws.soap.servidor;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;

@WebService( targetNamespace = "http://enidh.cd/temperatura" )
public interface IConversorTemperatura {
    
    @WebMethod(operationName = "celsiusParaFahrenheit")
    public double celsiusParaFahrenheit( @WebParam(name = "celsius") double celsius);
    
    @WebMethod(operationName = "fahrenheitParaCelsius")
    public double fahrenheitParaCelsius( @WebParam(name = "fahrenheit") double fahrenheit);
}
