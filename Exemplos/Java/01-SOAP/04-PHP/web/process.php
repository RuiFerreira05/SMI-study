<?php
    $flagsInput[] = FILTER_NULL_ON_FAILURE;

    $wsdl = filter_input( INPUT_POST, 'wsdl', FILTER_SANITIZE_URL, $flagsInput );
    $value = filter_input( INPUT_POST, 'inputValue', FILTER_VALIDATE_FLOAT, $flagsInput );
    $operation = filter_input( INPUT_POST, 'operation', FILTER_UNSAFE_RAW, $flagsInput );

    if ( ($wsdl === null) or ($value === null) or ( $operation === null ) ) {
        echo "Invalid arguments.";
        echo "<br><hr><a href=\"javascript: history.go(-1)\">Back</a>";
        exit();
    }

    $options = array( 'cache_wsdl' => WSDL_CACHE_NONE );

    try {
        echo "Service location: $wsdl\n<br>";

        $proxy = new SoapClient( $wsdl, $options );

        $functions = $proxy->__getFunctions();
        echo "Available functions:\n<br>";
        foreach ($functions as $func => $funcName) {
            echo "$func: $funcName<br>\n";
        }

        echo "\n<br>";

        $types = $proxy->__getTypes();
        echo "Available types:\n<br>";
        foreach ($types as $type => $typeName) {
            echo "$type: $typeName<br>\n";
        }

        switch ( $operation ) {
            case "c2f":
                $args = array( "celsius"=> $value );
                $operationName = "celsiusParaFahrenheit";

                $inUnits = "C";
                $outUnits = "F";
                break;

            case "f2c":
                $args = array( "fahrenheit"=> $value );
                $operationName = "fahrenheitParaCelsius";

                $inUnits = "F";
                $outUnits = "C";
                break;
        }

        $result = $proxy->$operationName( $args );

        echo "\n<br>$value &deg $inUnits = $result->return &deg $outUnits\n<br>";

        echo "<br><hr><a href=\"javascript: history.go(-1)\">Back</a>";
    }

    catch (SoapFault $e) {
        echo "Could not execute WS. Cause:<br>\n";
        echo $e->faultstring . "<br>\n";
        echo $e->getTraceAsString() . "<br>\n";
    }
?>