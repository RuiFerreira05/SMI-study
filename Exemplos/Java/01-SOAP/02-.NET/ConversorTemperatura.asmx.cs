using System.Web.Services;

[WebService( Namespace = "http://enidh.cd/temperatura" ) ]
[WebServiceBinding( ConformsTo = WsiProfiles.BasicProfile1_1 ) ]
public class ConversorTemperatura : WebService {
    [WebMethod]
    public double CelsiusParaFahrenheit(double celsius) {
        return (celsius * 9.0 / 5.0) + 32;
    }

    [WebMethod]
    public double FahrenheitParaCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5.0 / 9.0;
    }
}
