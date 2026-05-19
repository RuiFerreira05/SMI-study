<?php
function loadServiceData($fileName="services.xml", $selectName="wsdl") {
	
	$services = simplexml_load_file( $fileName );
	
	$locations = $services->Locations[0];
	
	echo "<select size='1' name='$selectName' id='$selectName'>";
	
	$first = true;
	
	foreach ($locations->Location as $currentLocation) {
		$serviceEndpoint	= $currentLocation->ServiceEndPoint;
		$serviceDescription	= $currentLocation->Description;
		
		if ( $first == true ) {
			echo "<option selected value='$serviceEndpoint'>$serviceDescription</option>\n";
			$first = false;
		}
		else {
			echo "<option value='$serviceEndpoint'>$serviceDescription</option>\n";
		}
	}
}
