<?php
header('Content-Type: text/html; charset=utf-8');
require_once( "../Lib/db.php" );

$method = $_SERVER['REQUEST_METHOD'];

if ($method == 'POST') {
    $_args = $_POST;
} elseif ($method == 'GET') {
    $_args = $_GET;
} else {
    exit(-1);
}

$county = $_args["county"];
$district = $_args["district"];

dbConnect(ConfigFile);
$dataBaseName = $GLOBALS['configDataBase']->db;
mysqli_select_db($GLOBALS['ligacao'], $dataBaseName);
$queryString =
    "SELECT `idLocation`, `postalCode`, `postalCodeExtension`, `postalCodeName` FROM `$dataBaseName`.`forms-zips` " .
    "WHERE `idDistrict`=$district AND `idCounty`=$county";
$queryResult = mysqli_query($GLOBALS['ligacao'], $queryString);

if ($queryResult) {
    $result[] = array('idLocation' => 0, 'nameZip' => "");

    while ($registo = mysqli_fetch_array($queryResult)) {
        $nameZip = $registo['postalCode'] . "-" . $registo['postalCodeExtension'] . " | " . $registo['postalCodeName'];
        $result[] = array(
            'idLocation' => $registo['idLocation'],
            'nameZip' => $nameZip);
    }
} else {
    $errDesc = mysqli_error($GLOBALS['ligacao']);
    $errNumber = mysqli_errno($GLOBALS['ligacao']);

    $result[] = array(
        'idLocation' => -1,
        'nameZip' => "No Counties Available");
    $result[] = array(
        'idLocation' => -$errNumber,
        'nameZip' => $errDesc);
}
dbDisconnect();
echo json_encode($result);
?>