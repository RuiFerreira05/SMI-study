<?php
// Verificar o header Accept
if (!isset($_SERVER['HTTP_ACCEPT']) || stripos($_SERVER['HTTP_ACCEPT'], 'application/json') === false) {
    http_response_code(406); // Not Acceptable
    echo json_encode([
        'erro' => 'O cliente deve indicar Accept: application/json'
    ]);
    exit;
}

header('Content-Type: application/json');

// Verificar se o parâmetro 'celsius' está presente
if (!isset($_GET['celsius'])) {
    http_response_code(400);
    echo json_encode([
        'erro' => "Parâmetro 'celsius' é obrigatório."
    ]);
    exit;
}

$celsius = floatval($_GET['celsius']);
$fahrenheit = ($celsius * 9 / 5) + 32;

$response = [
    'fahrenheit' => round($fahrenheit, 2)
];

echo json_encode($response);
?>
