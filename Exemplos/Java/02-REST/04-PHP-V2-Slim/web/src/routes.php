<?php

use Psr\Http\Message\ResponseInterface as Response;
use Psr\Http\Message\ServerRequestInterface as Request;

$app->get('/test', function (Request $request, Response $response) {
    $response->getBody()->write("Slim está a funcionar!");
    return $response;
});

$app->get('/api/celsiusParaFahrenheit', function (Request $request, Response $response, $args) {
    $params = $request->getQueryParams();

    if (!isset($params['celsius'])) {
        $payload = json_encode(['erro' => "Parâmetro 'celsius' é obrigatório."]);
        return $response->withStatus(400)
                        ->withHeader('Content-Type', 'application/json')
                        ->write($payload);
    }

    $celsius = floatval($params['celsius']);
    $fahrenheit = ($celsius * 9 / 5) + 32;

    $payload = json_encode([
        'fahrenheit' => round($fahrenheit, 2)
    ]);

    $response->getBody()->write($payload);
    return $response->withHeader('Content-Type', 'application/json');
});

$app->get('/api/fahrenheitParaCelsius', function (Request $request, Response $response, $args) {
    $params = $request->getQueryParams();

    if (!isset($params['fahrenheit'])) {
        $payload = json_encode(['erro' => "Parâmetro 'fahrenheit' é obrigatório."]);
        return $response->withStatus(400)
                        ->withHeader('Content-Type', 'application/json')
                        ->write($payload);
    }

    $fahrenheit = floatval($params['fahrenheit']);
    $celsius = ($fahrenheit - 32) * 5 / 9;

    $payload = json_encode([
        'celsius' => round($celsius, 2)
    ]);

    $response->getBody()->write($payload);
    return $response->withHeader('Content-Type', 'application/json');
});
