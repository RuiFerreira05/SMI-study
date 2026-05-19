import connexion
import six

from swagger_server.models.erro import Erro  # noqa: E501
from swagger_server.models.inline_response200 import InlineResponse200  # noqa: E501
from swagger_server.models.inline_response2001 import InlineResponse2001  # noqa: E501
from swagger_server import util
from flask import jsonify


def celsius_para_fahrenheit_get(celsius):  # noqa: E501
    try:
        if celsius is None:
            raise BadRequest("Parâmetro 'celsius' é obrigatório e deve ser numérico.")

        try:
            valor = float(celsius)
        except ValueError:
            raise BadRequest("Parâmetro inválido: 'celsius' deve ser um número.")

        fahrenheit = valor * 9.0 / 5.0 + 32
        return jsonify({"fahrenheit": round(fahrenheit, 2)})
    
    except BadRequest as e:
        return jsonify({"codigo": 400, "mensagem": str(e)}), 400
    
    except Exception as e:
        return jsonify({"codigo": 500, "mensagem": f"Erro interno: {str(e)}"}), 500


def fahrenheit_para_celsius_get(fahrenheit):  # noqa: E501
    try:
        if fahrenheit is None:
            raise BadRequest("Parâmetro 'fahrenheit' é obrigatório e deve ser numérico.")

        try:
            valor = float(fahrenheit)
        except ValueError:
            raise BadRequest("Parâmetro inválido: 'fahrenheit' deve ser um número.")

        celsius = (valor - 32) * 5.0 / 9.0
        return jsonify({"celsius": round(celsius, 2)})

    except BadRequest as e:
        return jsonify({"codigo": 400, "mensagem": str(e)}), 400

    except Exception as e:
        return jsonify({"codigo": 500, "mensagem": f"Erro interno: {str(e)}"}), 500
