<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv='Content-Type' content='text/html; charset=utf-8'>
        <title>Accessing Web Services using PHP</title>

        <meta name="viewport" content="width=device-width, initial-scale=1.0"/>
    </head>

    <body>
        <p>Available locations for service <i>temperatura</i></p>

        <form action="process.php" method="POST">
            <table>
                <tr>
                    <td>
					<?php
						require_once( 'services.php' );
						loadServiceData( "services.xml", "serviceURI" );
					?>
                    </td>
                </tr>
            </table>

            <label for="inputValueID">Input value</label>
            <input type="text" id="inputValueID" required pattern="^\d*\.?\d*$" name="inputValue"> <br>

            <label for="operationID">Celsius para Fahrenheit</label>
            <input type="radio" id="operation_c2f_ID" checked required name="operation" value="c2f" > <br>

            <label for="operationID">Fahrenheit para Celsius</label>
            <input type="radio" id="operation_f2c_ID" required name="operation" value="f2c" > <br>

            <input type="submit" value="Convert using proxy">
        </form>
    </body>
</html>
