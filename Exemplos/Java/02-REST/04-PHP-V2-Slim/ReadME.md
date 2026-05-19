# **Exemplos `REST` - Versão PHP - Slim**

Os exemplos dos Servidor e do Cliente estão disponíveis num ambiente **PHP** (Servidor Apache + versão `8.2` do **PHP**) disponíbeis num contentor **Docker**. Para facilitar a execução dos exemplos está disponível o seguinte *script* para ambiente Windows (`*.bat`):

- `go-01-BuildContainer.bat` → Criar o contentor utilizando as definições do ficheiro [*compose* `compose-php-rest-slim.yaml`](compose-php-rest-slim.yaml). A imagem indicada no ficheiro *compose* é a mesma que foi utilizada para o [exemplo `SOAP`](../../01-SOAP/04-PHP).

A págna principal do sítio Web disponibilizada no contentor [http://localhost:9095/cli/](http://localhost:9095/cli/) disponiliza um cliente que permite testar o serviço.

As páginas utilizadas para implementar o serviço e o cliente estão disponíveis num volume que está mapeado na diretoria `web`.

 - A implementação do serviço está disponível na diretoria `web\public`
 - A implementação do cliente está disponível na diretoria `web\public\cli`

Antes de se poder aceder ao serviço é necessário efetuar os seguintes comandos numa `shell prompt` do contentor:
 - Editar o ficheiro `/etc/apache2/sites-available/000-default.conf` e modificar o valor da configuração `DocumentRoot` de `/var/www/html` para `/var/www/html/public`
 - Na diretoria `/var/www/html` executar o comando `composer install` 
 - Efetuar um `restart` ao servidor web ou reiniciar o contentor
