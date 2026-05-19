<?php

class ConversorTemperatura {
    function celsiusParaFahrenheit($celsius) {
		$valor = is_object($celsius) ? $celsius->celsius : $celsius;
		
        $resultado = ( $valor * 9.0 / 5.0) + 32;

        return ['return' => $resultado];
    }

    function fahrenheitParaCelsius($fahrenheit) {
		$valor = is_object($fahrenheit) ? $fahrenheit->fahrenheit : $fahrenheit;
		
        $resultado = ( $valor - 32) * 5.0 / 9.0;
        
        return ['return' => $resultado];
    }
}

$server = new SoapServer( "ConversorTemperaturaService.wsdl" );
$server->setClass( "ConversorTemperatura" );
$server->handle();
?>