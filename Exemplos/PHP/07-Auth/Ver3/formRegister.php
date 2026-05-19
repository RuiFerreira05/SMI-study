<?php
session_start();

$filter_email = "/^((?!\.)[\w-_.]*[^.])(@\w+)(\.\w+(\.\w+)?[^.\W])$/";
$filter_alias = "/^[A-Za-z0-9]+(?:[ _-][A-Za-z0-9]+)*$/";
$filter_password = "/^(?=.*[A-Za-z])(?=.*\d)[A-Za-z\d]{8,}$/";

?>

<!DOCTYPE html>
<html lang="pt">
<head>
    <meta http-equiv='Content-Type' content='text/html; charset=utf-8'>
    <title>Authentication Using PHP</title>

    <meta name="viewport" content="width=device-width, initial-scale=1.0"/>

    <link rel="stylesheet" type="text/css" href="../../Styles/GlobalStyle.css">
</head>

<body>
<form action="processFormRegister.php" method="POST">
    <table>
        <tr>
            <td>User Name</td>
            <td><input type="text" name="username" placeholder="Type your name" pattern="<?php echo $filter_alias ?>"
                       required></td>
        </tr>
        <tr>
            <td>Email</td>
            <td><input type="email" name="email" placeholder="Type your email" pattern="<?php echo $filter_email ?>"
                       required></td>
        </tr>
        <tr>
            <td>Password</td>
            <td><input type="password" name="password" placeholder="Type your password"
                       required></td>
        </tr>
    </table>

    <input type="submit" value="Register"> <input type="reset" value="Clear">
    <?php
        if ($_SESSION['error'] != null) {
            echo "<p style='color: red'> ERROR: " . $_SESSION['error'] . "</p>";
            unset($_SESSION['error']);
        }
    ?>
</form>
</body>
</html>
