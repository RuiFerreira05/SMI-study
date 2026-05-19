
package ws.soap.proxy;

import javax.xml.namespace.QName;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlElementDecl;
import jakarta.xml.bind.annotation.XmlRegistry;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the ws.soap.proxy package. 
 * <p>An ObjectFactory allows you to programatically 
 * construct new instances of the Java representation 
 * for XML content. The Java representation of XML 
 * content can consist of schema derived interfaces 
 * and classes representing the binding of schema 
 * type definitions, element declarations and model 
 * groups.  Factory methods for each of these are 
 * provided in this class.
 * 
 */
@XmlRegistry
public class ObjectFactory {

    private final static QName _CelsiusParaFahrenheit_QNAME = new QName("http://enidh.cd/temperatura", "celsiusParaFahrenheit");
    private final static QName _CelsiusParaFahrenheitResponse_QNAME = new QName("http://enidh.cd/temperatura", "celsiusParaFahrenheitResponse");
    private final static QName _FahrenheitParaCelsius_QNAME = new QName("http://enidh.cd/temperatura", "fahrenheitParaCelsius");
    private final static QName _FahrenheitParaCelsiusResponse_QNAME = new QName("http://enidh.cd/temperatura", "fahrenheitParaCelsiusResponse");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: ws.soap.proxy
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link CelsiusParaFahrenheit }
     * 
     */
    public CelsiusParaFahrenheit createCelsiusParaFahrenheit() {
        return new CelsiusParaFahrenheit();
    }

    /**
     * Create an instance of {@link CelsiusParaFahrenheitResponse }
     * 
     */
    public CelsiusParaFahrenheitResponse createCelsiusParaFahrenheitResponse() {
        return new CelsiusParaFahrenheitResponse();
    }

    /**
     * Create an instance of {@link FahrenheitParaCelsius }
     * 
     */
    public FahrenheitParaCelsius createFahrenheitParaCelsius() {
        return new FahrenheitParaCelsius();
    }

    /**
     * Create an instance of {@link FahrenheitParaCelsiusResponse }
     * 
     */
    public FahrenheitParaCelsiusResponse createFahrenheitParaCelsiusResponse() {
        return new FahrenheitParaCelsiusResponse();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link CelsiusParaFahrenheit }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link CelsiusParaFahrenheit }{@code >}
     */
    @XmlElementDecl(namespace = "http://enidh.cd/temperatura", name = "celsiusParaFahrenheit")
    public JAXBElement<CelsiusParaFahrenheit> createCelsiusParaFahrenheit(CelsiusParaFahrenheit value) {
        return new JAXBElement<CelsiusParaFahrenheit>(_CelsiusParaFahrenheit_QNAME, CelsiusParaFahrenheit.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link CelsiusParaFahrenheitResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link CelsiusParaFahrenheitResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://enidh.cd/temperatura", name = "celsiusParaFahrenheitResponse")
    public JAXBElement<CelsiusParaFahrenheitResponse> createCelsiusParaFahrenheitResponse(CelsiusParaFahrenheitResponse value) {
        return new JAXBElement<CelsiusParaFahrenheitResponse>(_CelsiusParaFahrenheitResponse_QNAME, CelsiusParaFahrenheitResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link FahrenheitParaCelsius }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link FahrenheitParaCelsius }{@code >}
     */
    @XmlElementDecl(namespace = "http://enidh.cd/temperatura", name = "fahrenheitParaCelsius")
    public JAXBElement<FahrenheitParaCelsius> createFahrenheitParaCelsius(FahrenheitParaCelsius value) {
        return new JAXBElement<FahrenheitParaCelsius>(_FahrenheitParaCelsius_QNAME, FahrenheitParaCelsius.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link FahrenheitParaCelsiusResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link FahrenheitParaCelsiusResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://enidh.cd/temperatura", name = "fahrenheitParaCelsiusResponse")
    public JAXBElement<FahrenheitParaCelsiusResponse> createFahrenheitParaCelsiusResponse(FahrenheitParaCelsiusResponse value) {
        return new JAXBElement<FahrenheitParaCelsiusResponse>(_FahrenheitParaCelsiusResponse_QNAME, FahrenheitParaCelsiusResponse.class, null, value);
    }

}
