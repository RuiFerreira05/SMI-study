<?php
    require_once( 'CurlHelper.php' );

    $flagsInput[] = FILTER_NULL_ON_FAILURE;

    $baseURI = filter_input( INPUT_POST, 'serviceURI', FILTER_SANITIZE_URL, $flagsInput );
    $value = filter_input( INPUT_POST, 'inputValue', FILTER_VALIDATE_FLOAT, $flagsInput );
    $operation = filter_input( INPUT_POST, 'operation', FILTER_UNSAFE_RAW, $flagsInput );

    if ( ($baseURI === null) or ($value === null) or ( $operation === null ) ) {
        echo "Invalid arguments.";
        echo "<br><hr><a href=\"javascript: history.go(-1)\">Back</a>";
        exit();
    }

    try {
        echo "Service location: $baseURI\n<br>";

        switch ( $operation ) {
            case "c2f":
                $uri = $baseURI . "celsiusParaFahrenheit";
                $data = array( "celsius" => $value );

                $inUnits = "C";
                $outUnits = "F";

                $retName = "fahrenheit";
                break;

            case "f2c":
                $uri = $baseURI . "fahrenheitParaCelsius";
                $data = array( "fahrenheit" => $value );

                $inUnits = "F";
                $outUnits = "C";

                $retName = "celsius";
                break;
        }

        $headers = array( "Accept: application/json" );

        echo "Service endpoint: $uri\n<br>";

        $result = CurlHelper::perform_http_request( "GET", $uri, $data, $headers);
        $res = json_decode( $result, true);

        echo "\n<br>{$value} &deg {$inUnits} = {$res[ $retName ]} &deg {$outUnits}\n<br>";

        echo "<br><hr><a href=\"javascript: history.go(-1)\">Back</a>";
    }

    catch (Exception $e) {
        echo "Could not execute WS. Cause:<br>\n";
        echo $e->faultstring . "<br>\n";
        echo $e->getTraceAsString() . "<br>\n";
    }
?>