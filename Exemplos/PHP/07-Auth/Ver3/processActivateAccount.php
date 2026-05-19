<?php
require_once("../../Lib/lib.php");
require_once("../../Lib/db.php");

ini_set('display_errors', '1');
ini_set('display_startup_errors', '1');
error_reporting(E_ALL);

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

$idUser = filter_input($_INPUT_METHOD, 'idUser', FILTER_UNSAFE_RAW, $flags);
$challenge = filter_input($_INPUT_METHOD, 'challenge', FILTER_UNSAFE_RAW, $flags);

$queryResult = getMysqli_result($idUser);

if (mysqli_num_rows($queryResult) == 0) {
    echo "Invalid username";
    exit();
}

$data = mysqli_fetch_array($queryResult);

if (hash_equals($data['challenge'], $challenge)) {
    mysqli_free_result($queryResult);
    removeChallenge($idUser);
    activateAccount($idUser);
    header("Location: formLogin.php");
}

function activateAccount($idUser)
{
    $dataBaseName = $GLOBALS['configDataBase']->db;
    $queryString = "UPDATE `$dataBaseName`.`auth-basic` SET active = 1 WHERE idUser = '$idUser'";
    $queryResult = mysqli_query($GLOBALS['ligacao'], $queryString);

    if (!$queryResult) {
        echo "Error activating account";
        exit();
    }
}

function removeChallenge($idUser): void
{
    $dataBaseName = $GLOBALS['configDataBase']->db;
    $queryString = "DELETE FROM `$dataBaseName`.`auth-challenge` WHERE idUser = '$idUser'";
    mysqli_query($GLOBALS['ligacao'], $queryString);
}

function getMysqli_result($idUser): bool|mysqli_result
{
    dbConnect(ConfigFile);
    $dataBaseName = $GLOBALS['configDataBase']->db;
    mysqli_select_db($GLOBALS['ligacao'], $dataBaseName);
    $queryString = "SELECT * FROM `$dataBaseName`.`auth-challenge` WHERE idUser = '$idUser'";
    return mysqli_query($GLOBALS['ligacao'], $queryString);
}