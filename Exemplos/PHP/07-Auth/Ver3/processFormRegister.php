<?php

require_once("../../Lib/lib.php");
require_once("../../Lib/db.php");
require_once("../../Lib/lib-mail-v2.php");

$flags[] = FILTER_NULL_ON_FAILURE;

$method = filter_input(INPUT_SERVER, 'REQUEST_METHOD', FILTER_UNSAFE_RAW, $flags);

if ($method == 'POST') {
    $_INPUT_METHOD = INPUT_POST;
} elseif ($method == 'GET') {
    $_INPUT_METHOD = INPUT_GET;
} else {
    echo "Invalid HTTP method (" . $method . ")";
    exit();
}
$flags[] = FILTER_NULL_ON_FAILURE;

$username = filter_input($_INPUT_METHOD, 'username', FILTER_UNSAFE_RAW, $flags);
$email = filter_input($_INPUT_METHOD, 'email', FILTER_UNSAFE_RAW, $flags);
$password = filter_input($_INPUT_METHOD, 'password', FILTER_UNSAFE_RAW, $flags);

session_start();

$serverName = filter_input(INPUT_SERVER, 'SERVER_NAME', FILTER_UNSAFE_RAW, $flags);

$serverPort = 80;

$name = webAppName();

$baseUrl = "http://" . $serverName . ":" . $serverPort;

$baseNextUrl = $baseUrl . $name;

$filter_email = "/^((?!\.)[\w-_.]*[^.])(@\w+)(\.\w+(\.\w+)?[^.\W])$/";
$filter_alias = "/^[A-Za-z0-9]+(?:[ _-][A-Za-z0-9]+)*$/";
$filter_password = "/^(?=.*[A-Za-z])(?=.*\d)[A-Za-z\d]{8,}$/";

//if (preg_match($filter_email, $email) !== 1) {
//    exit("Please enter a valid email address.");
//}
//if (preg_match($filter_alias, $username) !== 1) {
//    exit("Please enter a valid username.");
//}
//if (preg_match($filter_password, $password) !== 1) {
//    exit("Please enter a valid password.");
//}

if (isValid($username, $password, "basic") > 0) {
    $_SESSION['error'] = 'username already exists, please choose another one';
    header("Location: formRegister.php");
    exit();
}

dbConnect(ConfigFile);
$dataBaseName = $GLOBALS['configDataBase']->db;
mysqli_select_db($GLOBALS['ligacao'], $dataBaseName);
$queryString =
    "INSERT INTO `$dataBaseName`.`auth-basic` (`name`, `email`, `password`, `active`) " .
    "VALUES ('$username', '$email', '$password', 0)";
$queryResult = mysqli_query($GLOBALS['ligacao'], $queryString);

if (!$queryResult) {
    die("query failed: " . mysqli_error($GLOBALS['ligacao']));
}

$idUser = mysqli_insert_id($GLOBALS['ligacao']);
if ($idUser) {
    session_start();
    $_SESSION['username'] = $username;
    $_SESSION['email'] = $email;
    $_SESSION['id'] = $idUser;

    sendActivationMail();

    if (isset($_SESSION['locationAfterAuth'])) {
        $baseNextUrl = $baseUrl;
        $nextUrl = $_SESSION['locationAfterAuth'];
    } else {
        $nextUrl = "activateAccount.php";
    }
} else {
    die("Error creating user: $idUser");
}

header("Location: $nextUrl");

function sendActivationMail(): void
{

    $challenge = generateChallenge();

    $to = $GLOBALS['email'];
    $subject = "Activate your account";
    $message = "Please click the link below to activate your account:\n\n" .
        "http://" . $GLOBALS['serverName'] . ":" . $GLOBALS['serverPort'] . webAppName() .
        "processActivateAccount.php?idUser=". $_SESSION['id'] ."&challenge=" . $challenge;

    dbConnect(ConfigFile);

    $dataBaseName = $GLOBALS['configDataBase']->db;

    mysqli_select_db($GLOBALS['ligacao'], $dataBaseName);

    $queryString = "SELECT * FROM `$dataBaseName`.`email-accounts` WHERE `id` = 2";
    $queryResult = mysqli_query($GLOBALS['ligacao'], $queryString);
    $record = mysqli_fetch_array($queryResult);

    $smtpServer = $record['smtpServer'];
    $port = intval($record['port']);
    $useSSL = boolval($record['useSSL']);
    $timeout = intval($record['timeout']);
    $loginName = $record['loginName'];
    $password = $record['password'];
    $fromEmail = $record['email'];
    $fromName = $record['displayName'];

    mysqli_free_result($queryResult);

    dbDisconnect();

    $result = sendAuthEmail(
        $smtpServer,
        $useSSL,
        $port,
        $timeout,
        $loginName,
        $password,
        $fromEmail,
        $fromName,
        $to,
        NULL,
        NULL,
        $subject,
        $message,
        false,
        NULL
    );

    if (!$result) {
        die("query failed: " . mysqli_error($GLOBALS['ligacao']));
    }
}

function generateChallenge()
{
    // VARCHAR(32) utf8_unicode_ci
    $challenge = bin2hex(openssl_random_pseudo_bytes(16));

    dbConnect(ConfigFile);
    $dataBaseName = $GLOBALS['configDataBase']->db;
    mysqli_select_db($GLOBALS['ligacao'], $dataBaseName);

    $queryString = "INSERT INTO `$dataBaseName`.`auth-challenge` (`challenge`, `idUser`) " .
        "VALUES ('$challenge', '" . $_SESSION['id'] . "')";
    $queryResult = mysqli_query($GLOBALS['ligacao'], $queryString);

    if (!$queryResult) {
        die("query failed: " . mysqli_error($GLOBALS['ligacao']));
    }

    return $challenge;
}