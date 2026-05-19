# **Exemplos `SOAP` - Versão Python**

Os exemplos dos Servidor e do Cliente estão disponíveis num ambiente **Python** configurado com a versão `3.11`. Para facilitar a execução dos exemplos estão disponíveis os seguintes *scripts* para ambiente Windows (`*.bat`):

- `go-01-SetupEnv.bat` → Criar o ambiente **Python**
- `go-02-Server.bat` → Executar o Serviço
- `go-03-Client.bat` → Executar o Cliente com valores por omissão (assume que o serviço está disponivel no endereço `http://localhost:8080/temperatura?wsdl`)

A definição da localização do **Python** (necessária para criar o ambiente) é efetuada no ficheiro `environment.bat`. Assim, antes de executar qualquer dos *scripts* acima indicados edite este ficheiro e modifique-o de forma a refletir as configurações do seu ambiente.
