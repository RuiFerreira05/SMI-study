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

// Verificar se o parâmetro 'fahrenheit' está presente
if (!isset($_GET['fahrenheit'])) {
    http_response_code(400);
    echo json_encode([
        'erro' => "Parâmetro 'fahrenheit' é obrigatório."
    ]);
    exit;
}

$fahrenheit = floatval($_GET['fahrenheit']);
$celsius = ($fahrenheit - 32) * 5 / 9;

$response = [
    'celsius' => round($celsius, 2)
];

echo json_encode($response);
?>
