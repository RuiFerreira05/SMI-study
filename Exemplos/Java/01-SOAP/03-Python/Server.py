from spyne import Application, rpc, ServiceBase, Double
from spyne.protocol.soap import Soap11
from spyne.server.wsgi import WsgiApplication
from wsgiref.simple_server import make_server

NAMESPACE = 'http://enidh.cd/temperatura'
NAME = 'ConversorTemperaturaPort'

class ConversorTemperaturaService(ServiceBase):

    @rpc(Double, _returns=Double)
    def celsiusParaFahrenheit(ctx, c):
        return c * 9.0 / 5.0 + 32

    @rpc(Double, _returns=Double)
    def fahrenheitParaCelsius(ctx, f):
        return (f - 32) * 5.0 / 9.0

application = Application(
    [ConversorTemperaturaService],
    tns=NAMESPACE,
    name=NAME,
    in_protocol=Soap11( validator='lxml' ),
    out_protocol=Soap11()
)

# Spyne WSGI app
spyne_app = WsgiApplication(application)

# WSGI dispatcher para responder apenas ao path '/temperatura'
def app(environ, start_response):
    if environ['PATH_INFO'] == '/temperatura':
        return spyne_app(environ, start_response)
    elif environ['PATH_INFO'] == '/temperatura?wsdl' or environ['PATH_INFO'] == '/temperatura/':
        environ['PATH_INFO'] = '/temperatura'
        return spyne_app(environ, start_response)
    else:
        start_response('404 Not Found', [('Content-Type', 'text/plain')])
        return [b'Not Found']

if __name__ == '__main__':
    serverPort = 8080
    
    print( f"Servidor SOAP Python disponível em http://localhost:{serverPort}/temperatura?wsdl" )
    
    server = make_server( '0.0.0.0', serverPort, app )
    server.serve_forever()
