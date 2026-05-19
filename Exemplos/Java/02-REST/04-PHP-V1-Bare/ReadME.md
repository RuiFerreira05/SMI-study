# **Exemplos `REST` - Versão PHP - Bare**

Os exemplos dos Servidor e do Cliente estão disponíveis num ambiente **PHP** (Servidor Apache + versão `8.2` do **PHP**) disponíbeis num contentor **Docker**. Para facilitar a execução dos exemplos está disponível o seguinte *script* para ambiente Windows (`*.bat`):

- `go-01-BuildContainer.bat` → Criar o contentor utilizando as definições do ficheiro [*compose* `compose-php-rest-bare.yaml`](compose-php-rest-bare.yaml). A imagem indicada no ficheiro *compose* é a mesma que foi utilizada para o [exemplo `SOAP`](../../01-SOAP/04-PHP).

A págna principal do sítio Web disponibilizada no contentor [http://localhost:9094/](http://localhost:9094/) disponiliza um cliente que permite testar o serviço.

As páginas utilizadas para implementar o serviço e o cliente estão disponíveis num volume que está mapeado na diretoria `web`.

 - A implementação do serviço está disponível na diretoria `web\api`
 - A implementação do cliente está disponível na diretoria `web`
