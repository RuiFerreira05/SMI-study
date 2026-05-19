# **Exemplos `SOAP` - Versão PHP**

Os exemplos dos Servidor e do Cliente estão disponíveis num ambiente **PHP** (Servidor Apache + versão `8.2` do **PHP**) disponíbeis num contentor **Docker**. Para facilitar a execução dos exemplos estão disponíveis os seguintes *scripts* para ambiente Windows (`*.bat`):

- `go-01-BuildImage.bat` → Para criar a imagem **Docker**. A imagem criada também é utilziada nos exemplos `REST`
- `go-02-BuildContainer.bat` → Criar o contentor utilizando as definições do ficheiro [*compose* `compose-php-soap.yaml`](compose-php-soap.yaml)

A págna principal do sítio Web disponibilizada no contentor [http://localhost/](http://localhost/) disponiliza um cliente que permite testar o serviço.

As páginas utilizadas para implementar o serviço e o cliente estão disponíveis num volume que está mapeado na diretoria `web`.
