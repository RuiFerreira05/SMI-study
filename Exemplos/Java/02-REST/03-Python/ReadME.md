# **Exemplos `REST` - Versão Python**

Os exemplos dos Servidor e do Cliente estão disponíveis num ambiente **Python** configurado com a versão `3.13`. Para facilitar a execução dos exemplos estão disponíveis os seguintes *scripts* para ambiente Windows (`*.bat`):

- `go-01-SetupEnv.bat` → Criar o ambiente **Python**
- `go-02-Server.bat` → Executar o Serviço

A definição da localização do **Python** (necessária para criar o ambiente) é efetuada no ficheiro `environment.bat`. Assim, antes de executar qualquer dos *scripts* acima indicados edite este ficheiro e modifique-o de forma a refletir as configurações do seu ambiente.

A implementação do serviço foi desenvolvida com base o esqueleto que pode ser obtida no editor **Swagger-OpenAPI** através do menu `Generate Server → python-flask`. Foi necessário proceder a ajustes no ficheiro de [requirements](requirements.txt), nomeadamente, indicar que a versão do módulo `connexion` deve ser inferior à versão `3.0.0` e adicionar a dependência `flask-cors`.