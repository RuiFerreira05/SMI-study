# **Exemplos `SOAP`**

Exemplos de um serviço `SOAP`, e do respetivo cliente, que disponibiliza operações para converter temperaturas de/para graus Celsius/Fahrenheit. Estão disponíveis 4 exemplos:

- `01-Java` → Implementação do Serviço e do Cliente utilizando a linguagem **Java**
- `02-.NET` → Possível exemplo do serviço `SOAP` em .NET na linguagem **C#**
- `03-Python` → Implementação do Serviço e do Cliente utilizando a linguagem **Python**
- `04-PHP` → Implementação do Serviço e do Cliente utilizando a linguagem **PHP**

Dentro de cada diretoria apresentam-se as instruções para executar cada um dos exemplos.

Em todos os exesmplos assume-se que o servidor fica disponível no endereço `http://localhost:8080/temperatura` sendo que o ficheiro `WSDL` do serviço está disponível em [http://localhost:8080/temperatura?wsdl](http://localhost:8080/temperatura?wsdl).

Assim, por omissão só é possivel ter um servidor ativo em cada momento. Fica como exercício modificar os portos utilizados pelos diferentes serviços de modo a se poderem executar todos os serviços em simultâneo.