# **Exemplos `SOAP` - Versão Java**

Os exemplos dos Servidor e do Cliente estão disponíveis num projeto **Maven** e assumem que a versão do **Java** utilizada é a `17`. Para facilitar a execução dos exemplos estão disponíveis os seguintes *scripts* para ambiente Windows (`*.bat`):

- `go-01-Server.bat` → Executar o Serviço
- `go-01-Server-Args.bat` → Executar o Serviço com possibilidade de definir argumentos relativos à localização do serviço (`port`).
- `go-02-Client.bat` → Executar o Cliente com valores por omissão (assume que o serviço está disponivel no endereço `http://localhost:8080/temperatura?wsdl`)
- `go-02-Client-Args` → Executar o Cliente com possibilidade de definir argumentos relativos à localização do serviço (`hostname`, `port` ou `path` ). Este *script* é util para testar o serviço desenvolvido em **PHP**

A definição da localização da máquina virtual **Java** é efetuada no ficheiro `environment.bat` localizado na raiz dos projetos. Assim, antes de executar qualquer dos *scripts* acima indicados edite este ficheiro e defina o valor da variável **`JAVA_HOME`** com um valor que indique a localização do ambiente **Java** com a versão `17`.
