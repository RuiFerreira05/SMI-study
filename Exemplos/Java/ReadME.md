
# Web Services: Conceitos, Arquitetura, Exemplos `SOAP`/`REST` e Comparação

## 1. Introdução aos Web Services

Web Services permitem que diferentes sistemas comuniquem entre si através da internet utilizando formatos e protocolos abertos. São usados para expor funcionalidades e dados, independentemente da linguagem ou plataforma.

Na secção [2](#2-perspetiva-histórica) apresenta-se um resumo da evolução dos sistemas distribuídos com foco nas tecnologias/*frameworks* que facilitaram o desenvolvimento de sistemas distribuídos. As arquiteturas atuais de que suportam o desenvolvimento de sistemas distribuídos são apresentados na secção [3](#3-arquiteturas-de-web-services).

Na seção [4](#4-comparação-entre-soap-e-rest) apresenta-se uma comparação entre *Web Services* `SOAP` e `REST`.

---

## 2. Perspetiva Histórica

A evolução dos *Web Services (WS)* está profundamente ligada à história dos sistemas distribuídos. Ao longo do tempo, diferentes tecnologias procuraram facilitar a comunicação entre aplicações localizadas em máquinas distintas. De seguida apresentam-se os principais marcos desta evolução.

### Décadas de 70 e 80: *Remote Procedure Call* (`RPC`)
- Conceito: Permitir que um programa invoque uma função que reside noutro computador como se fosse local.
- Funcionamento: O programador invoca uma função remota, e os detalhes de comunicação (serialização, envio, receção) são tratados por uma camada intermediária.
- Protocolos populares: `Sun RPC` (`ONC RPC`), `DCE-RPC`.
- Limitações:
  - Fortemente acoplado.
  - Utilização de protocolos binários (pouco interoperáveis).
  - Difícil de adaptar à Web.

### Década de 90: CORBA (*Common Object Request Broker Architecture*)
- Proposto por: *Object Management Group* (`OMG`).
- Objetivo: Fornecer interoperabilidade entre objetos distribuídos, escritos em diferentes linguagens de programação.
- Elementos-chave:
  - `IDL` (*Interface Definition Language*): descrevia as interfaces dos objetos.
  - `ORB` (*Object Request Broker*): intermediário que localizava objetos e encaminhava chamadas.
- Vantagens:
  - Multi-linguagem e multi-plataforma (em teoria).
- Desvantagens:
  - Complexidade excessiva.
  - Problemas de interoperabilidade na prática.
  - Incompatível com os princípios simples e abertos da Web.

### Fim da década de 90 (1997): `Java RMI` (Java *Remote Method Invocation*)
- Plataforma: Java.
- Objetivo: Permitir chamadas de métodos entre objetos distribuídos, mantendo o paradigma orientado a objetos.
- Características:
  - Serialização automática de objetos.
  - Integração nativa com o *Java Security Manager*.
- Vantagens:
  - Simples para programadores Java.
  - Transparência de chamada.
- Desvantagens:
  - Totalmente dependente da plataforma Java (sem interoperabilidade com outras linguagens).

### Década de 00: `.NET Remoting` e *Windows Communication Foundation* (`WCF`)

#### (2002) `.NET Remoting`:
- Plataforma: Microsoft `.NET Framework`.
- Semelhante ao `RMI`, mas para objetos `.NET`.
- Suportava canais binários, `HTTP` (*Hypertext Transfer Protocol*), `TCP` (*Transmission Control Protocol*).
- Problemas:
  - Forte acoplamento ao *stack* da Microsoft.
  - Pouca flexibilidade para interoperar fora do ecossistema `.NET`.

#### (2006) `WCF` (*Windows Communication Foundation*):
- Evolução do `.NET Remoting`.
- Suporte a múltiplos bindings: `TCP`, `HTTP`, `Named Pipes`, `MSMQ` (*Microsoft Message Queuing*).
- Permite o uso de `SOAP` (*Simple Object Access Protocol*) com contratos definidos por `WSDL` (*Web Services Description Language*).
- Ainda assim, complexo de configurar, com muitas opções e dependente da plataforma.

### Final dos anos 90: `XML-RPC` e o nascimento do `SOAP`

#### `XML-RPC`:
- Desenvolvido por: Dave Winer.
- Conceito: Simplificação de `RPC` usando `XML` (*Extensible Markup Language*) para representar chamadas e `HTTP` como transporte.
- Vantagens:
  - Muito mais simples que `CORBA`.
  - Mais alinhado com a Web.

#### SOAP (Simple Object Access Protocol):
- Evolução do `XML-RPC`.
- Introduz um modelo formal de mensagem com:
  - `Envelope`, `Header`, `Body`.
  - Suporte para extensões: segurança (`WS-Security`), fiabilidade, transações.
- Associado a `WSDL` para descrever contratos de serviço.
- Adotado por: Microsoft, IBM e W3C (*World Wide Web Consortium*).
- Limitações:
  - Verbosidade (`XML` pesado).
  - Complexidade na configuração e depuração (*debugging*).

### Ano 2000 em diante: `REST` (*Representational State Transfer*)
- Formalizado por: Roy Fielding (na sua tese de doutoramento, 2000).
- Conceito:
  - Estilo arquitetural baseado nos princípios da Web.
  - Utilização dos métodos `HTTP`: `GET`, `POST`, `PUT`, `DELETE`.
  - Recursos identificados por `URI` (*Uniform Resource Identifier*).
  - *Stateless* (sem estado entre pedidos).
- Vantagens:
  - Simplicidade e leveza (sem a obrigatoriedade da verbosidade do `XML`).
  - Alinhado com browsers e aplicações Web modernas.
  - Naturalmente compatível com `JSON` (JavaScript Object Notation) e outros formatos leves.
- Popularidade: Dominante em `API` (*Application Programming Interface*) Web, aplicações móveis, microserviços.

### Resumo da Evolução

| Período        | Tecnologia          | Características Principais                           | Limitações Principais                            |
|----------------|---------------------|------------------------------------------------------|--------------------------------------------------|
| Anos 70-80     | RPC                 | Chamada remota de funções (protocolos binários)     | Forte acoplamento, não compatível com a Web     |
| Anos 90        | CORBA               | Broker de objetos distribuídos com IDL              | Complexo, difícil interoperabilidade prática     |
| Anos 90        | Java RMI            | Objetos distribuídos em Java                        | Plataforma fechada (Java only)                  |
| Anos 2000      | .NET Remoting/WCF   | Comunicação entre objetos .NET, depois com SOAP     | Complexidade, dependência de plataforma          |
| Fim dos 90     | XML-RPC             | RPC via XML sobre HTTP                              | Limitado, base de transição para SOAP            |
| Início 2000s   | SOAP + WSDL         | Mensagens formais e extensíveis, contratos definidos| Verbosidade e complexidade                       |
| Pós-2000       | REST                | Leve, baseado em HTTP e URIs, ideal para Web        | Sem contrato formal, sem suporte nativo a estados|

### Referências Bibliográficas

**Erl, T.** (2016). *Service-Oriented Architecture: Analysis and Design for Services and Microservices* (2ª ed). Pearson Education. ISBN: 978-0133858587.
> Obra de referência que apresenta os fundamentos da arquitetura orientada a serviços (`SOA` - *Service-Oriented Architecture*), incluindo a evolução histórica desde `RPC` e `CORBA` até `SOAP` e `REST`.
> A segunda edição introduz os microserviços e a abstração de microtarefas como parte da arquitetura orientada a serviços, atualizando estudos de caso e ilustrações para explicar o modelo de microserviços em relação aos serviços tradicionais.

**Coulouris, G., Dollimore, J., Kindberg, T., & Blair, G.** (2011). *Distributed Systems: Concepts and Design* (5ª ed). Pearson Education. ISBN: 978-0132143011.
> A quinta edição deste texto abrangente continua a fornecer material detalhado sobre os princípios e práticas de sistemas distribuídos, incluindo novos capítulos sobre comunicação indireta e objetos distribuídos.

**van Steen, M., & Tanenbaum, A. S.** (2023). *Distributed Systems* (4ª ed). distributed-systems.net. ISBN: 978-0993937915.
> A quarta edição do livro foi revista e atualizada, incluindo novos tópicos como sistemas distribuídos baseados em *blockchain*. Os exemplos de código foram atualizados para Python 3. O pacote de canais foi revisto e simplificado.

**Curbera, F., Duftler, M., Khalaf, R., Nagy, W., Mukhi, N., & Weerawarana, S.** (2002).  
*Unraveling the Web Services Web: An Introduction to SOAP, WSDL, and UDDI*. *IEEE Internet Computing*, 6(2), 86–93. [https://doi.org/10.1109/4236.991449](https://doi.org/10.1109/4236.991449)
> Artigo que descreve o funcionamento e o ecossistema dos Web Services baseados em `XML`, introduzindo `SOAP`, `WSDL` e `UDDI` e contextualizando-os no panorama de interoperabilidade entre sistemas distribuídos.

**Pautasso, C., Zimmermann, O., & Leymann, F.** (2008).  
*RESTful Web Services vs. “Big” Web Services: Making the Right Architectural Decision*. *Proceedings of the 17th International Conference on World Wide Web (WWW '08)*, pp. 805–814. [https://doi.org/10.1145/1367497.1367606](https://doi.org/10.1145/1367497.1367606)
> Artigo que compara de forma sistemática os *Web Services* `REST` com os *Web Services* baseados em `SOAP`, destacando os critérios técnicos e arquiteturais que influenciam a escolha entre os dois modelos.

**Fielding, R. T.** (2000). *Architectural Styles and the Design of Network-based Software Architectures* (Doctoral dissertation). University of California, Irvine.  
> Tese de doutoramento que define os princípios fundamentais da arquitetura `REST` (*Representational State Transfer*), incluindo uma análise comparativa entre estilos arquiteturais distribuídos como `RPC`, `SOA`, e `REST`. A obra é considerada o ponto de partida formal para a definição do estilo `REST`.

**Winer, D.** (2003). *What is RSS?* [Weblog]. Scripting News. Disponível em: http://scripting.com/rss.xml
> Texto que descreve os fundamentos do `RSS` (*Really Simple Syndication*), tecnologia que desempenhou um papel determinante no estabeleciomento de padrões na distribuição de conteúdo entre plataformas Web. Este trabalho também inclui a co-autoria do protocolo `XML-RPC`, um dos precursores dos serviços Web modernos, influenciando diretamente o surgimento de `SOAP` e `REST`.
---

## 3. Exemplos de Web Services

*Web services* podem ser implementados com protocolos como `SOAP` ou `REST`, cada um com suas características e benefícios. De seguida apresentam-se exemplos, em diferentes liguagens de programação (**Java**, **.NET**, **Python** e **PHP**), para ambas as abordagens (`SOAP` e `REST`).

Como exemplo base vai ser utilizado um serviço de conversão de graus de/para Celsius/Fahrenheit.

Os exemplos em Java (Servidores e Clientes) estão disponíveis através de projetos **Maven** e assumem que a versão do **Java** utilizada é a `17`. Para facilitar a execução dos exemplos estão disponíveis os seguintes *scripts* gerais para ambiente Windows (`*.bat`):

- `go-01-Clean.bat` → Apagar os artefactos gerados (Servidores e Clientes)
- `go-02-Build.bat` → Gerar os artetactos (Servidores e Clientes)

A definição da localização da máquina virtual **Java** é efetuada no ficheiro `environment.bat`. Assim, antes de executar qualquer dos *scripts* acima indicados edite este ficheiro e defina o valor da variável **`JAVA_HOME`** com um valor que indique a localização do ambiente **Java** com a versão `17`.

Para os exemplos `SOAP` a compilação do cliente tem de garantir que o servidor está em execução. Para esse efeito pode executar a seguinte sequência de comandos:

```bash
go-02-Build.bat
go-xx-Server.bat
go-02-Build.bat
```

A primeira execução do comando `go-02-Build.bat` gera os artefactos do servidor o que possibilita a execução do mesmo (comando `go-xx-Server.bat`) disponibilizando a definição do serviço [http://localhost:8080/temperatura?wsdl](http://localhost:8080/temperatura?wsdl) o que já possibilita que a geração dos artefactos do cliente termine com sucesso.

O código do cliente é compatível com as implementações do serviço para as todas as linguagens (**Java**, **Python** e **PH**). No entanto, para que o cliente **Java** possa utilizar o serviço desenvolvido em **Python** é necessário que: quando se geram os artefactos o serviço ativo seja a versão em **Python**.

Na secção [3.1](#31-exemplos-de-serviços-soap) apresentam-se exemplos de serviços `SOAP` e os respetivos clientes são apresentados na secção [3.2](#32-clientes-soap). Como complemento na secção [3.3](#33-mensagens-xml-trocadas) são apresentados exemplos das mensagens `XML` `SOAP` utilizadas na comunicação entre os clientes e os serviços.

Exemplos de serviços `REST` são apresentados na secção [3.4](#34-exemplos-de-serviços-rest) e os clientes `REST` são apresentados na secção [3.5](#35-clientes-rest).

Estão ainda disponíveis exemplos extra `SOAP` e `REST` mas apenas para a linguagem Java. Estes exemplos estão disponíveis na diretoria `01-Java-Extra`.

### 3.1 Exemplos de Serviços `SOAP`

Serviço `SOAP` de conversão de temperatura em diferentes linguagens: **Java**, **.NET (C#)**, **Python** e **PHP**.

#### 3.1.1 Serviço `SOAP` em Java (`Java-WS` -- Java Web Services)

### Interface do Serviço (`IConversorTemperatura.java`)
```java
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
```

### Código do Serviço (`ConversorTemperatura.java`)
```java
import jakarta.jws.WebService;

@WebService( endpointInterface = "enidh.cd.soap.servidor.IConversorTemperatura" )
public class ConversorTemperatura implements IConversorTemperatura {

    @Override
    public double celsiusParaFahrenheit(double celsius) {
        return (celsius * 9/5) + 32;
    }
    
    @Override
    public double fahrenheitParaCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5/9;
    }
}
```

### Publicação do Serviço
```java
import javax.xml.ws.Endpoint;

public class Servidor {
    public static void main(String[] args) {
        Endpoint.publish( "http://localhost:8080/temperatura", new ConversorTemperatura() );
        System.out.println( "Serviço SOAP disponível em http://localhost:8080/temperatura?wsdl" );
    }
}
```

### Acesso
Após iniciar o servidor, o `WSDL` do serviço do esta disponível no endereço: [`http://localhost:8080/temperatura?wsdl`](http://localhost:8080/temperatura?wsdl)

#### 3.1.2 Serviço `SOAP` em `.NET ASP.NET`

### Código do Serviço (`ConversorTemperatura.asmx.cs`)
```csharp
using System.Web.Services;

[WebService(Namespace = "http://example.com/temperatura")]
[WebServiceBinding(ConformsTo = WsiProfiles.BasicProfile1_1)]
public class ConversorTemperatura : WebService
{
    [WebMethod]
    public double CelsiusParaFahrenheit(double celsius)
    {
        return (celsius * 9.0 / 5.0) + 32;
    }

    [WebMethod]
    public double FahrenheitParaCelsius(double fahrenheit)
    {
        return (fahrenheit - 32) * 5.0 / 9.0;
    }
}
```

### Publicação do Serviço
- Colocar o ficheiro numa aplicação `ASP.NET` com o nome `ConversorTemperatura.asmx`.
- O serviço fica disponível em: [`http://localhost:[porta]/ConversorTemperatura.asmx`](http://localhost:[porta]/ConversorTemperatura.asmx)

### Acesso 
Após iniciar o servidor, o `WSDL` estará disponível no endereço: [`http://localhost:[porta]/ConversorTemperatura.asmx?WSDL`](http://localhost:[porta]/ConversorTemperatura.asmx?WSDL)

#### 3.1.3 Serviço `SOAP` em **Python** (com `Spyne`)

### Requisitos
```bash
pip install spyne lxml werkzeug
```

### Código do Serviço (`Servidor.py`)

Defição do serviço.

```Python
from spyne import Application, rpc, ServiceBase, Double
from spyne.protocol.soap import Soap11
from spyne.server.wsgi import WsgiApplication
from wsgiref.simple_server import make_server

NAMESPACE = "http://servidor.soap.cd.enidh/"

class ConversorTemperaturaService(ServiceBase):

    @rpc(Double, _returns=Double)
    def celsiusParaFahrenheit(ctx, c):
        return c * 9.0 / 5.0 + 32

    @rpc(Double, _returns=Double)
    def fahrenheitParaCelsius(ctx, f):
        return (f - 32) * 5.0 / 9.0

application = Application(
    [ConversorTemperaturaService],
    tns=NAMESPACE,
    name='ConversorTemperaturaPort',
    in_protocol=Soap11(validator='lxml'),
    out_protocol=Soap11()
)

# Spyne WSGI app
spyne_app = WsgiApplication(application)

# WSGI dispatcher para responder apenas ao path '/temperatura'
def app(environ, start_response):
    if environ['PATH_INFO'] == '/temperatura':
        return spyne_app(environ, start_response)
    elif environ['PATH_INFO'] == '/temperatura?wsdl' or environ['PATH_INFO'] == '/temperatura/':
        environ['PATH_INFO'] = '/temperatura'
        return spyne_app(environ, start_response)
    else:
        start_response('404 Not Found', [('Content-Type', 'text/plain')])
        return [b'Not Found']

if __name__ == '__main__':
    print("Servidor SOAP Python disponível em http://localhost:8080/temperatura?wsdl")
    server = make_server('0.0.0.0', 8080, app)
    server.serve_forever()
```

### Execução do serviço

```bash
python Servidor.py
```

#### 3.1.4 Serviço `SOAP` em **PHP**

### Código do Serviço (`ConversorTemperaturaService.php`)
```PHP
<?php
class ConversorTemperatura {
    function celsiusParaFahrenheit($celsius) {
		$valor = is_object($celsius) ? $celsius->celsius : $celsius;
		
        $resultado = ( $valor * 9.0 / 5.0) + 32;

        return ['return' => $resultado];
    }

    function fahrenheitParaCelsius($fahrenheit) {
		$valor = is_object($fahrenheit) ? $fahrenheit->fahrenheit : $fahrenheit;
		
        $resultado = ( $valor - 32) * 5.0 / 9.0;
        
        return ['return' => $resultado];
    }
}

$server = new SoapServer( "ConversorTemperaturaService.wsdl" );
$server->setClass( "ConversorTemperatura" );
$server->handle();
?>
```

### 3.2 Clientes SOAP

De um modo geral os exemplos assumem que o `WSDL` do serviço está acessível em: [http://localhost:8080/temperatura?wsdl](http://localhost:8080/temperatura?wsdl)

#### 3.2.1 Cliente em **Java**

##### Geração do *proxy*
É necessário gerar as classes cliente (que implementam o *proxy*). Esta geração foi efetuada com base na ferramenta **maven** e no plugin `org.apache.cxf/cxf-codegen-plugin`:
```xml
...
<plugin>
  <groupId>org.apache.cxf</groupId>
  <artifactId>cxf-codegen-plugin</artifactId>

  <executions>
      <execution>
          <id>generate-sources</id>
          <phase>generate-sources</phase>
          <configuration>
              <sourceRoot>${project.build.directory}/generated-sources/cxf</sourceRoot>
              <wsdlOptions>
                  <wsdlOption>
                      <!--<wsdl>${basedir}/src/main/resources/wsdl/${ServiceWSDLFile}</wsdl>-->
                      
                      <wsdl>${ServiceEndPoint}</wsdl>

                      <packagenames>
                          <packagename>enidh.cd.soap.proxy</packagename>
                      </packagenames>
                  </wsdlOption>
              </wsdlOptions>
          </configuration>
          <goals>
              <goal>wsdl2java</goal>
          </goals>
      </execution>
  </executions>
</plugin>
...
```

##### Implementação
```java
import enidh.cd.soap.proxy.ConversorTemperaturaService;
import java.net.URI;

public class ClienteJava {
  public static void main(String[] args) throws Exception {
    String hostName = "localhost";
    int portNumber = 8080;
    String endPointName = "temperatura";

    final String endPoint = String.format( "http://%s:%d/%s", hostName, portNumber, endPointName );
        
    System.out.printf( "Serviço SOAP localizado em %s\n", endPoint );

    ConversorTemperaturaService service = new ConversorTemperaturaService( new URI( endPoint ).toURL() );
        
    // Para o servidor em Java ou PHP
    //enidh.cd.soap.proxy.IConversorTemperatura port = service.getConversorTemperaturaPort();
        
    // Para o servidor em Python
    //enidh.cd.soap.proxy.ConversorTemperaturaPort port = service.getConversorTemperaturaPort();
        
    double cIn = 25.0;
        
    double f = service.getConversorTemperaturaPort().celsiusParaFahrenheit( cIn );
    System.out.printf( "%5.3f ºC = %5.3f ºF\n", cIn, f );
        
    double c = service.getConversorTemperaturaPort().fahrenheitParaCelsius( f );
    System.out.printf( "%5.3f ºF = %5.3f ºC\n", f, c );
  }
}
```

#### 3.2.2 Cliente em `.Net`

##### Geração do *proxy*
A geração do *proxy* pode ser efetuada no `IDE` Visual Studio ("*Add Service Reference*") e indicar a localização do serviço [`http://localhost:8080/temperatura?wsdl`](http://localhost:8080/temperatura?wsdl)

##### Implementação
```csharp
using System;

class Program {
  static void Main() {
    // Criado via "Add Service Reference"
    var client = new ConversorTemperatura();
    double resultado = client.CelsiusParaFahrenheit(0);
    Console.WriteLine("0°C = " + resultado + "°F");
  }
}
```

#### 3.3.3 Cliente em **Python** (com `Zeep`)

##### Pre-requisitos
```bash
pip install zeep
```

##### Implementação
```python
from zeep import Client

# URL do WSDL exposto pelo servidor

wsdl = 'http://localhost:8080/temperatura?wsdl'

# Criação do cliente SOAP
client = Client(wsdl=wsdl)

# Exibir as operações disponíveis
print("Funções disponíveis:")
for service in client.wsdl.services.values():
    for port in service.ports.values():
        operations = port.binding._operations
        for operation in operations.values():
            print(operation.name)

# Invocar o método celsiusParaFahrenheit
celsius = 25.0
paramsC2F = {'c': celsius}

fahrenheit = 77.0
paramsF2C = {'f': fahrenheit}

try:
    resultC2F = client.service.celsiusParaFahrenheit(**paramsC2F)
    print( f"{celsius}°C = {resultC2F}°F")
    
    resultF2C = client.service.fahrenheitParaCelsius(**paramsF2C)
    print( f"{fahrenheit}°C = {resultF2C}°F")
    
except Exception as e:
    print(f"Erro ao invocar o serviço: {e}")
```

#### 3.3.4 Cliente em **PHP**

##### Pre-requisitos

A extensão `soap` tem de estar ativa no ficheiro `php.ini`

```ini
extension=soap
```

##### Implementação do formulário
```php
<form action="process.php" method="POST">
  <table>
      <tr>
          <td>
              <select size="1" name="wsdl" id="wsdls">
                  <option selected value="http://localhost/ConversorTemperaturaService.php?wsdl">Interno (localhost)</option>
                  <option selected value="http://host.docker.internal:8080/temperatura?wsdl">Externo (host.docker.internal)</option>
              </select>
          </td>
      </tr>
  </table>

  <label for="inputValueID">Input value</label>
  <input type="text" id="inputValueID" required pattern="^\d*\.?\d*$" name="inputValue"> <br>

  <label for="operationID">Celsius para Fahrenheit</label>
  <input type="radio" id="operation_c2f_ID" required name="operation" value="c2f" > <br>

  <label for="operationID">Fahrenheit para Celsius</label>
  <input type="radio" id="operation_f2c_ID" required name="operation" value="f2c" > <br>

  <input type="submit" value="Convert using proxy">
</form>
```

##### Processamento do formulário
```php
<?php
    $flagsInput[] = FILTER_NULL_ON_FAILURE;

    $wsdl = filter_input( INPUT_POST, 'wsdl', FILTER_SANITIZE_URL, $flagsInput );
    $value = filter_input( INPUT_POST, 'inputValue', FILTER_VALIDATE_FLOAT, $flagsInput );
    $operation = filter_input( INPUT_POST, 'operation', FILTER_UNSAFE_RAW, $flagsInput );

    if ( ($wsdl === null) or ($value === null) or ( $operation === null ) ) {
        echo "Invalid arguments.";
        echo "<br><hr><a href=\"javascript: history.go(-1)\">Back</a>";
        exit();
    }

    $options = array( 'cache_wsdl' => WSDL_CACHE_NONE );

    try {
        echo "Service location: $wsdl\n<br>";

        $proxy = new SoapClient( $wsdl, $options );

        $functions = $proxy->__getFunctions();
        echo "Available functions:\n<br>";
        foreach ($functions as $func => $funcName) {
            echo "$func: $funcName<br>\n";
        }

        echo "\n<br>";

        $types = $proxy->__getTypes();
        echo "Available types:\n<br>";
        foreach ($types as $type => $typeName) {
            echo "$type: $typeName<br>\n";
        }

        switch ( $operation ) {
            case "c2f":
                $args = array( "celsius"=> $value );
                $operationName = "celsiusParaFahrenheit";

                $inUnits = "C";
                $outUnits = "F";
                break;

            case "f2c":
                $args = array( "fahrenheit"=> $value );
                $operationName = "fahrenheitParaCelsius";

                $inUnits = "F";
                $outUnits = "C";
                break;
        }

        $result = $proxy->$operationName( $args );

        echo "\n<br>$value &deg $inUnits = $result->return &deg $outUnits\n<br>";

        echo "<br><hr><a href=\"javascript: history.go(-1)\">Back</a>";
    }

    catch (SoapFault $e) {
        echo "Could not execute WS. Cause:<br>\n";
        echo $e->faultstring . "<br>\n";
        echo $e->getTraceAsString() . "<br>\n";
    }
?>
```

### 3.3 Mensagens `XML` trocadas

#### 3.3.1 Requisição (`SOAP Request`)
```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                  xmlns:tem="http://servidor.soap.cd.enidh/">
   <soapenv:Header/>
   <soapenv:Body>
      <tem:celsiusParaFahrenheit>
         <tem:celsius>25</tem:celsius>
      </tem:celsiusParaFahrenheit>
   </soapenv:Body>
</soapenv:Envelope>
```

- O atributo `soapenv` é o prefixo padrão para o namespace `SOAP 1.1` [http://schemas.xmlsoap.org/soap/envelope/](http://schemas.xmlsoap.org/soap/envelope/).

- O atributo `tem` é o prefixo para o namespace do serviço [http://servidor.soap.cd.enidh/](http://servidor.soap.cd.enidh/).

- O corpo da mensagem (`<soapenv:Body>`) contém a chamada ao método (`celsiusParaFahrenheit`) e o parâmetro com nome (`celsius`), com o valor (`0.0`).

#### 3.3.2 Requisição (`SOAP Response`)
```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                  xmlns:tem="http://servidor.soap.cd.enidh/">
   <soapenv:Header/>
   <soapenv:Body>
      <tem:celsiusParaFahrenheitResponse>
         <tem:return>77</tem:return>
      </tem:celsiusParaFahrenheitResponse>
   </soapenv:Body>
</soapenv:Envelope>
```

- O elemento `<tem:celsiusParaFahrenheitResponse>` corresponde ao método chamado, com o sufixo `Response`.

- O elemento `<tem:return>` contém o valor retornado da função — neste caso, `32.0`.

### 3.4 Exemplos de Serviços REST

#### 3.3.1 Definição de API com Swagger/OpenAPI

```yaml
openapi: 3.0.0
info:
  title: API de Conversão de Temperatura
  description: API REST para converter temperaturas entre Celsius e Fahrenheit
  version: "1.0.0"

servers:
  - url: http://localhost:9091/api
    description: Versão Java
  - url: http://localhost:9093/api
    description: Versão Python
  - url: http://localhost:9094/api
    description: Versão PHP - Bare
  - url: http://localhost:9095/api
    description: Versão PHP - Slim

paths:
  /celsiusParaFahrenheit:
    get:
      summary: Converte temperatura de Celsius para Fahrenheit
      parameters:
        - in: query
          name: celsius
          required: true
          schema:
            type: number
          description: Temperatura em graus Celsius
      responses:
        '200':
          description: Resultado da conversão
          content:
            application/json:
              schema:
                type: object
                properties:
                  fahrenheit:
                    type: number
                    example: 32.0
        '400':
          description: Requisição malformada (parâmetro inválido)
          content:
            application/json:
              schema:
                $ref: '#/components/schemas/Erro'
        '500':
          description: Erro interno do servidor
          content:
            application/json:
              schema:
                $ref: '#/components/schemas/Erro'

  /fahrenheitParaCelsius:
    get:
      summary: Converte temperatura de Fahrenheit para Celsius
      parameters:
        - in: query
          name: fahrenheit
          required: true
          schema:
            type: number
          description: Temperatura em graus Fahrenheit
      responses:
        '200':
          description: Resultado da conversão
          content:
            application/json:
              schema:
                type: object
                properties:
                  celsius:
                    type: number
                    example: 0.0
        '400':
          description: Requisição malformada (parâmetro inválido)
          content:
            application/json:
              schema:
                $ref: '#/components/schemas/Erro'
        '500':
          description: Erro interno do servidor
          content:
            application/json:
              schema:
                $ref: '#/components/schemas/Erro'

components:
  schemas:
    Erro:
      type: object
      properties:
        codigo:
          type: integer
          example: 400
        mensagem:
          type: string
          example: "Parâmetro inválido: 'celsius' deve ser um número"
```

#### 3.4.2 Implementações do Serviço

##### Serviço em Java (Spring Boot):

```java
@javax.annotation.Generated(
        value = "io.swagger.codegen.v3.generators.java.SpringCodegen", 
        date = "2025-04-21T15:40:23.874668926Z[GMT]")
@RestController
public class CelsiusParaFahrenheitApiController implements CelsiusParaFahrenheitApi {

  ...

  public ResponseEntity<InlineResponse200> celsiusParaFahrenheitGet(
          @NotNull
          @Parameter(
                  in = ParameterIn.QUERY, 
                  description = "Temperatura em graus Celsius", 
                  required=true, 
                  schema=@Schema() )
          @Valid @RequestParam(
                  value = "celsius", 
                  required = true) BigDecimal celsius ) {

    String accept = request.getHeader("Accept");

    if (accept != null && accept.contains("application/json") ) {
        try {
            // Código a implementar - Begin
            BigDecimal fahrenheit = 
                    celsius.multiply(BigDecimal.valueOf(9) )
                    .divide(BigDecimal.valueOf(5), 2, RoundingMode.HALF_UP )
                    .add(BigDecimal.valueOf(32) );
                
            InlineResponse200 resposta = new InlineResponse200();
            resposta.setFahrenheit( fahrenheit );

            return new ResponseEntity<>(resposta, HttpStatus.OK );

            // Código a implementar - End
        }
        catch (Exception e) {
            log.error("Couldn't serialize response for content type application/json", e);
            return new ResponseEntity<InlineResponse200>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    return new ResponseEntity<InlineResponse200>(HttpStatus.NOT_IMPLEMENTED );
  }
}
```

##### Serviço em .Net (ASP.NET Core Web API):
```csharp
[ApiController]
[Route("api/[controller]")]
public class TemperaturaController : ControllerBase
{
    [HttpGet("celsius-para-fahrenheit")]
    public IActionResult CelsiusParaFahrenheit([FromQuery] double valor)
    {
        try
        {
            double resultado = (valor * 9 / 5) + 32;
            return Ok(new { resultado });
        }
        catch (Exception e)
        {
            return StatusCode(500, new { erro = e.Message });
        }
    }

    [HttpGet("fahrenheit-para-celsius")]
    public IActionResult FahrenheitParaCelsius([FromQuery] double valor)
    {
        try
        {
            double resultado = (valor - 32) * 5 / 9;
            return Ok(new { resultado });
        }
        catch (Exception e)
        {
            return StatusCode(500, new { erro = e.Message });
        }
    }
}
```

##### Serviço em Python (Flask):
```python
def celsius_para_fahrenheit_get(celsius):
    try:
        if celsius is None:
            raise BadRequest("Parâmetro 'celsius' é obrigatório e deve ser numérico.")

        try:
            valor = float(celsius)
        except ValueError:
            raise BadRequest("Parâmetro inválido: 'celsius' deve ser um número.")

        fahrenheit = valor * 9.0 / 5.0 + 32
        return jsonify({"fahrenheit": round(fahrenheit, 2)})
    
    except BadRequest as e:
        return jsonify({"codigo": 400, "mensagem": str(e)}), 400
    
    except Exception as e:
        return jsonify({"codigo": 500, "mensagem": f"Erro interno: {str(e)}"}), 500


def fahrenheit_para_celsius_get(fahrenheit):
    try:
        if fahrenheit is None:
            raise BadRequest("Parâmetro 'fahrenheit' é obrigatório e deve ser numérico.")

        try:
            valor = float(fahrenheit)
        except ValueError:
            raise BadRequest("Parâmetro inválido: 'fahrenheit' deve ser um número.")

        celsius = (valor - 32) * 5.0 / 9.0
        return jsonify({"celsius": round(celsius, 2)})

    except BadRequest as e:
        return jsonify({"codigo": 400, "mensagem": str(e)}), 400

    except Exception as e:
        return jsonify({"codigo": 500, "mensagem": f"Erro interno: {str(e)}"}), 500

```

##### Serviço em PHP (Bare):
```php
<?php
// Verificar o header Accept
if (!isset($_SERVER['HTTP_ACCEPT']) || stripos($_SERVER['HTTP_ACCEPT'], 'application/json') === false) {
    http_response_code(406); // Not Acceptable
    echo json_encode([
        'erro' => 'O cliente deve indicar Accept: application/json'
    ]);
    exit;
}

header('Content-Type: application/json');

// Verificar se o parâmetro 'celsius' está presente
if (!isset($_GET['celsius'])) {
    http_response_code(400);
    echo json_encode([
        'erro' => "Parâmetro 'celsius' é obrigatório."
    ]);
    exit;
}

$celsius = floatval($_GET['celsius']);
$fahrenheit = ($celsius * 9 / 5) + 32;

$response = [
    'fahrenheit' => round($fahrenheit, 2)
];

echo json_encode($response);
?>
```

```php
<?php
// Verificar o header Accept
if (!isset($_SERVER['HTTP_ACCEPT']) || stripos($_SERVER['HTTP_ACCEPT'], 'application/json') === false) {
    http_response_code(406); // Not Acceptable
    echo json_encode([
        'erro' => 'O cliente deve indicar Accept: application/json'
    ]);
    exit;
}

header('Content-Type: application/json');

// Verificar se o parâmetro 'fahrenheit' está presente
if (!isset($_GET['fahrenheit'])) {
    http_response_code(400);
    echo json_encode([
        'erro' => "Parâmetro 'fahrenheit' é obrigatório."
    ]);
    exit;
}

$fahrenheit = floatval($_GET['fahrenheit']);
$celsius = ($fahrenheit - 32) * 5 / 9;

$response = [
    'celsius' => round($celsius, 2)
];

echo json_encode($response);
?>
```

##### Serviço em PHP (Slim Framework):
```php
use Psr\Http\Message\ResponseInterface as Response;
use Psr\Http\Message\ServerRequestInterface as Request;
use Slim\Factory\AppFactory;

require __DIR__ . '/../vendor/autoload.php';

$app = AppFactory::create();

$app->get('/api/temperatura/celsius-para-fahrenheit', function (Request $request, Response $response) {
    $valor = $request->getQueryParams()['valor'] ?? null;
    try {
        $resultado = ($valor * 9 / 5) + 32;
        $response->getBody()->write(json_encode(['resultado' => $resultado]));
        return $response->withHeader('Content-Type', 'application/json');
    } catch (Exception $e) {
        $response->getBody()->write(json_encode(['erro' => $e->getMessage()]));
        return $response->withStatus(500)->withHeader('Content-Type', 'application/json');
    }
});

$app->get('/api/temperatura/fahrenheit-para-celsius', function (Request $request, Response $response) {
    $valor = $request->getQueryParams()['valor'] ?? null;
    try {
        $resultado = ($valor - 32) * 5 / 9;
        $response->getBody()->write(json_encode(['resultado' => $resultado]));
        return $response->withHeader('Content-Type', 'application/json');
    } catch (Exception $e) {
        $response->getBody()->write(json_encode(['erro' => $e->getMessage()]));
        return $response->withStatus(500)->withHeader('Content-Type', 'application/json');
    }
});

$app->run();
```

### 3.5 Clientes REST

#### 3.5.1 cURL (Client for URL)
Teste do serviço utilizando a ferramenta de linha de comando curl assumindo que o serviço está disponível no URL `http://host:port/api/`.

### 1. Celsius para Fahrenheit
```bash
curl -X GET "http://localhost:8080/api/celsius-para-fahrenheit?valor=25"
```
**Descrição**: Envia um pedido GET com o valor 25 como parâmetro (graus Celsius). Espera-se a resposta `{ "resultado": 77.0 }`.

### 2. Fahrenheit para Celsius
```bash
curl -X GET "http://localhost:8080/api/fahrenheit-para-celsius?valor=77"
```
**Descrição**: Envia um pedido GET com o valor 77 (graus Fahrenheit). Espera-se a resposta `{ "resultado": 25.0 }`.

### 3. Teste de erro (ex: valor inválido)
```bash
curl -X GET "http://localhost:8080/api/celsius-para-fahrenheit?valor=abc"
```
**Descrição**: Fornece um valor inválido, o que deve resultar numa resposta de erro do tipo `{ "erro": "mensagem de erro" }` e um HTTP status `500`.

Cada um dos serviços REST acima apresentados oferece as mesmas funcionalidades com estrutura de erro padronizada e resultados no formato JSON.

As chamadas com `curl` podem ser usadas para testar qualquer das linguagens, assumindo o mesmo `endpoint` e `path` para consistência entre plataformas.

#### 3.5.2 Exemplos cURL

##### Operações HTTP Comuns

###### GET – Obter dados
```bash
curl -X GET "http://localhost:8080/api/recurso"
```

Pode ser simplificado para
```bash
curl GET "http://localhost:8080/api/recurso"
```

Com argumentos (parâmetros) na `query string`
```bash
curl "http://localhost:8080/api/recurso?param1=valor1&param2=valor2"
```
###### POST – Criar recurso (com dados JSON inline)
```bash
curl -X POST "http://localhost:8080/api/recurso" \
     -H "Content-Type: application/json" \
     -d '{"campo1": "valor1", "campo2": 2}'
```

###### PUT – Atualizar recurso
```bash
curl -X PUT "http://localhost:8080/api/recurso/123" \
     -H "Content-Type: application/json" \
     -d '{"campoAtualizado": "novoValor"}'
```

###### DELETE – Remover recurso
```bash
curl -X DELETE "http://localhost:8080/api/recurso/123"
```
##### Enviar dados a partir de um ficheiro
Dados de entrada (contidos no ficheiro `dados.json`)
```json
{
  "temperatura": 100,
  "escalaOrigem": "C",
  "escalaDestino": "F"
}
```

###### POST com ficheiro
```bash
curl -X POST http://localhost:8080/api/temperatura \
     -H "Content-Type: application/json" \
     -d @dados.json
```

###### PUT com ficheiro
```bash
curl -X PUT http://localhost:8080/api/temperatura/123 \
     -H "Content-Type: application/json" \
     -d @dados.json
```

##### Cabeçalhos personalizados

###### Enviar um token de autenticação
```bash
curl -X GET http://localhost:8080/api/privado \
     -H "Authorization: Bearer abc123"
```

##### Outras opções úteis

###### Ver cabeçalhos de resposta
```bash
curl -i http://localhost:8080/api/recurso
```

###### Ver apenas o código de estado HTTP
```bash
curl -s -o /dev/null -w "%{http_code}" http://localhost:8080/api/recurso
```

###### Guardar resposta num ficheiro
```bash
curl http://localhost:8080/api/dados -o resposta.json
```

##### Enviar formulários (`application/x-www-form-urlencoded`)
```bash
curl -X POST http://localhost:8080/api/login \
     -d "username=joao&password=segredo
```

##### Exemplo completo com JSON a partir de ficheiro e cabeçalhos
```bash
curl -X POST http://localhost:8080/api/temperatura \
     -H "Content-Type: application/json" \
     -H "Authorization: Bearer abc123" \
     -d @dados.json
```

#### 3.5.3 Clientes

Assume que o serviço está disponível no url `http://localhost:8080/api/temperatura` e aceita pedidos no formato `JSON`:

```json
{
  "valor": 100,
  "de": "C",
  "para": "F"
}
```

A resposta é igualmente em formato `JSON`:

```json
{
  "resultado": 212.0
}
```

##### Cliente em Java (utilizando `HttpClient` - Java 11+):

```java
import java.net.http.*;
import java.net.URI;
import java.net.http.HttpResponse.BodyHandlers;

public class ClienteJava {
    public static void main(String[] args) throws Exception {
        HttpClient client = HttpClient.newHttpClient();
        String json = "{\"valor\":100, \"de\":\"C\", \"para\":\"F\"}";

        HttpRequest request = HttpRequest.newBuilder()
            .uri(new URI("http://localhost:8080/api/temperatura"))
            .header("Content-Type", "application/json")
            .POST(HttpRequest.BodyPublishers.ofString(json))
            .build();

        HttpResponse<String> response = client.send(request, BodyHandlers.ofString());

        System.out.println("Resposta: " + response.body());
    }
}
```

##### Cliente em .Net (C# - utilizando `HttpClient`):
```csharp
using System;
using System.Net.Http;
using System.Text;
using System.Threading.Tasks;

class ClienteDotNet
{
    static async Task Main()
    {
        var client = new HttpClient();
        var json = "{\"valor\":100, \"de\":\"C\", \"para\":\"F\"}";
        var content = new StringContent(json, Encoding.UTF8, "application/json");

        var response = await client.PostAsync("http://localhost:8080/api/temperatura", content);
        string result = await response.Content.ReadAsStringAsync();

        Console.WriteLine("Resposta: " + result);
    }
}
```

##### Cliente em Python (utilizando `requests`):
```python
import requests

url = "http://localhost:8080/api/temperatura"
dados = {
    "valor": 100,
    "de": "C",
    "para": "F"
}

resposta = requests.post(url, json=dados)

print("Resposta:", resposta.json())
```

É pre requisito ter o módulo `requests` instalado
```bash
pip install requests
```

##### Cliente em PHP (utilizando cURL):
```php
<?php
$url = "http://localhost:8080/api/temperatura";
$dados = [
    "valor" => 100,
    "de" => "C",
    "para" => "F"
];

$ch = curl_init($url);
curl_setopt($ch, CURLOPT_POST, true);
curl_setopt($ch, CURLOPT_POSTFIELDS, json_encode($dados));
curl_setopt($ch, CURLOPT_HTTPHEADER, ['Content-Type: application/json']);
curl_setopt($ch, CURLOPT_RETURNTRANSFER, true);

$resposta = curl_exec($ch);
curl_close($ch);

echo "Resposta: " . $resposta;
?>
```

## 4. Comparação entre `SOAP` e `REST`

| Tipo de Serviço      | **`SOAP`**                        | **`REST`**                        |
|---------------------|-----------------------------|-----------------------------|
| **Formato de Dados** | `XML`                         | `JSON`, `XML`                   |
| **Protocolo**        | Pode usar `HTTP`, `SMTP`, etc.   | Usualmente `HTTP`             |
| **Complexidade**     | Alta                        | Baixa                       |
| **Suporte a Estado** | Estado (usando `WS-*` *specs*)   | *Stateless*                   |
| **Interoperabilidade**| Muito alta com `WSDL`         | Alta, mas depende do formato |
| **Performance**      | Mais lento devido ao `XML`    | Mais rápido, por usar `JSON`   |
| **Segurança**        | `WS-Security` (avançada)      | Depende do protocolo (`SSL`/`TLS`)|

---

## Conclusão

Ambas as tecnologias de *Web Services*, `SOAP` e `REST`, possuem casos de uso distintos. `SOAP` oferece uma comunicação formal e extensível, ideal para ambientes empresariais, onde a segurança e a confiabilidade são críticas. Já `REST`, por ser mais simples e leve, é amplamente utilizado em `API` Web modernas e sistemas que exigem alto desempenho e flexibilidade.

