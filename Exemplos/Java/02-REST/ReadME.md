# **Exemplos `REST`**

Exemplos de um serviço `REST`, e do respetivo cliente, que disponibiliza operações para converter temperaturas de/para graus Celsius/Fahrenheit. Estão disponíveis 5 exemplos:

- `01-Java` → Implementação do Serviço e do Cliente utilizando a linguagem **Java**
- `02-.NET` → Possível exemplo do serviço `REST` em .NET na linguagem **C#**
- `03-Python` → Implementação do Serviço e do Cliente utilizando a linguagem **Python**
- `04-PHP-V1-Bare` → Implementação do Serviço e do Cliente utilizando a linguagem **PHP** sem recurso a *frameworks*
- `04-PHP-V2-Slim` → Implementação do Serviço e do Cliente utilizando a linguagem **PHP** utilizando a *framework* `Slim`

Dentro de cada diretoria apresentam-se as instruções para executar cada um dos exemplos.

A definição da interface foi efetuada utilizando **Swagger** (OpenAPI). A diretoria `00-Swagger-OpenAPI` contem os ficheiros necessários para instanciar um contentor **Docker**, disponível no endereço [http://localhost:8090/](http://localhost:8090/) que permite editar a interface do serviço. A interface base que foi utilizada nos exemplos está disponível em formato **`YAML`** no ficheiro [`api.yaml`](./00-Swagger-OpenAPI/api/api.yaml). 

Os diferentes serviços ficam disponíveis nos seguintes endereços:

- `01-Java` → [http://localhost:9091/api](http://localhost:9091/api)
- `03-Python` → [http://localhost:9093/api](http://localhost:9093/api)
- `04-PHP-V1-Bare` → [http://localhost:9094/api](http://localhost:9094/api)
- `04-PHP-V2-Slim` → [http://localhost:9095/api](http://localhost:9095/api)
