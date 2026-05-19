<?php
require_once("../../Lib/lib.php");

$flags = FILTER_NULL_ON_FAILURE;

$uri = filter_input( INPUT_SERVER, 'REQUEST_URI', FILTER_SANITIZE_URL, $flags);
    
if ( !isset( $_SESSION ) ) {
    session_start();
}

$serverName = filter_input(INPUT_SERVER, 'SERVER_NAME', FILTER_UNSAFE_RAW, $flags);

$serverPort = 80;

$name = webAppName();

$baseUrl = "http://" . $serverName . ":" . $serverPort;

if ( !isset( $_SESSION[ 'username' ] ) ) {
    $_SESSION['locationAfterAuth'] = $uri;

    header( "Location: $baseUrl/examples-smi/07-Auth/Ver3/formLogin.php" );
    exit();
}
?>