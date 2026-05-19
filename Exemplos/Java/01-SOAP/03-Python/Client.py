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
