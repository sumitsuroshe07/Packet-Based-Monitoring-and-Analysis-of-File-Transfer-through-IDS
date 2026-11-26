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
$status= $_GET['status'];


 

$query = "UPDATE LED SET Status='$status' WHERE id=26";



$result1=mysql_query($query);

if(!$result1){

echo mysql_error();

}else{

$status=1;
}
echo $status;


?>
