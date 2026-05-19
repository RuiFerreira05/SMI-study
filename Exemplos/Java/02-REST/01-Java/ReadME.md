# **Exemplos `REST` - Versão Java**

Os exemplos dos Servidores e do Cliente estão disponíveis num projeto **Maven** e assumem que a versão do **Java** utilizada é a `17`. Para facilitar a execução dos exemplos estão disponíveis os seguintes *scripts* para ambiente Windows (`*.bat`):

- `go-01-Server-Spring.bat` → Executar o Serviço desenvolvido com `Spring boot`
- `go-02-Server-JAX-RS` → Executar o Serviço desenvolvido com `Anotações JAX-RS`
- `go-03-Client-Args` → Executar o Cliente com possibilidade de definir argumentos relativos à localização do serviço (`hostname`, `port`, `path`, `operação` e `valor` ). Este *script* é util para testar os diferentes serviços, independente da tecnologia em que foram implementados

A definição da localização da máquina virtual **Java** é efetuada no ficheiro `environment.bat` localizado na raiz dos projetos. Assim, antes de executar qualquer dos *scripts* acima indicados edite este ficheiro e defina o valor da variável **`JAVA_HOME`** com um valor que indique a localização do ambiente **Java** com a versão `17`.

O serviço que corresponde à versão **Server-Spring** foi desenvolvida com base o esqueleto que pode ser obtida no editor **Swagger-OpenAPI** através do menu `Generate Server → spring`.
