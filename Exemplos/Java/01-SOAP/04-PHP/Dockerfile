FROM php:8.2-apache

# Instalar as dependências necessárias para SOAP e REST
RUN apt-get update && apt-get install -y \
	libxml2-dev \
	unzip \
	git \
	vim \
    && docker-php-ext-install soap opcache

# Ativar o módulo mod_rewrite para permitir reescritas de URL
RUN a2enmod rewrite

# Ativar o módulo mod_headers para permitir as configurações relativas ao CORS
RUN a2enmod headers

# Definir a diretoria de trabalho (diretoria onde o Apache vai servir os arquivos)
WORKDIR /var/www/html/

# Instalar Composer (copiado da imagem oficial composer)
COPY --from=composer:2 /usr/bin/composer /usr/bin/composer

# Criar diretorias por omissão e permitir que o servidor Apache seja dono das mesmas
RUN mkdir -p /var/www/html && chown -R www-data:www-data /var/www/html

# Permitir que o servidor Apache consiga ler as configurações do WSDL e o serviço PHP
#RUN chown -R www-data:www-data /var/www/html

RUN curl -sS https://getcomposer.org/installer | php -- --install-dir=/usr/local/bin --filename=composer

# Garantir que o Apache possa aceder ficheiros .htaccess
RUN echo '<Directory /var/www/html/>\n\
    AllowOverride All\n\
	Require all granted\n\
</Directory>' >> /etc/apache2/apache2.conf

RUN echo '<Directory /var/www/html/public/>\n\
    AllowOverride All\n\
	Require all granted\n\
</Directory>' >> /etc/apache2/apache2.conf


# Comando para iniciar o Apache
CMD ["apache2-foreground"]


