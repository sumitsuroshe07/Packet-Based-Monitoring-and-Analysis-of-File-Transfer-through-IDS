<?php
// Credentials are supplied through server environment variables; see .env.example.
require_once __DIR__ . '/config.php';
$dbConfig = ids_database_config('legacy');
$servername = $dbConfig['host'];
$username = $dbConfig['user'];
$password = $dbConfig['password'];
$dbname = $dbConfig['name'];

 mysql_connect("localhost",$username,$password);
 @mysql_select_db($dbname);

if(isset($_GET['on'])){
 

$query = "UPDATE LED SET Status='ON' WHERE id=1";


$result1=mysql_query($query);

if(!$result1){

echo mysql_error();

}else{

$status=1;
}
echo $status;

}

if(isset($_GET['off'])){



$query = "UPDATE LED SET Status='OFF' WHERE id=1";


$result1=mysql_query($query);

if(!$result1){

echo mysql_error();

}else{

$status=1;
}
echo $status;

}











?>

<html>
<body>
<form>

<input type="submit" Value="ON" name="on">
<br/>
<br/>
<input type="submit" Value="OFF" name="off">

</form>

</body>
</html>
