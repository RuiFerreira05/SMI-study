# coding: utf-8

from __future__ import absolute_import

from flask import json
from six import BytesIO

from swagger_server.models.erro import Erro  # noqa: E501
from swagger_server.models.inline_response200 import InlineResponse200  # noqa: E501
from swagger_server.models.inline_response2001 import InlineResponse2001  # noqa: E501
from swagger_server.test import BaseTestCase


class TestDefaultController(BaseTestCase):
    """DefaultController integration test stubs"""

    def test_celsius_para_fahrenheit_get(self):
        """Test case for celsius_para_fahrenheit_get

        Converte temperatura de Celsius para Fahrenheit
        """
        query_string = [('celsius', 1.2)]
        response = self.client.open(
            '/api/celsiusParaFahrenheit',
            method='GET',
            query_string=query_string)
        self.assert200(response,
                       'Response body is : ' + response.data.decode('utf-8'))

    def test_fahrenheit_para_celsius_get(self):
        """Test case for fahrenheit_para_celsius_get

        Converte temperatura de Fahrenheit para Celsius
        """
        query_string = [('fahrenheit', 1.2)]
        response = self.client.open(
            '/api/fahrenheitParaCelsius',
            method='GET',
            query_string=query_string)
        self.assert200(response,
                       'Response body is : ' + response.data.decode('utf-8'))


if __name__ == '__main__':
    import unittest
    unittest.main()
